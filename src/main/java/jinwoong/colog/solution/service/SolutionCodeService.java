package jinwoong.colog.solution.service;

import com.sun.jdi.request.InvalidRequestStateException;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.file.domain.FileInfo;
import jinwoong.colog.file.repository.FileStorage;
import jinwoong.colog.file.service.FileService;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.problem.infrastructure.jpa.repository.JpaProblemRepository;
import jinwoong.colog.solution.infrastructure.jpa.entity.SolutionCodeEntity;
import jinwoong.colog.solution.infrastructure.jpa.repository.JpaSolutionCodeRepository;
import jinwoong.colog.solution.presentation.dto.request.CodeCreateRequest;
import jinwoong.colog.solution.presentation.dto.request.CodeSearchRequest;
import jinwoong.colog.solution.presentation.dto.request.CodeStatusChangeRequest;
import jinwoong.colog.solution.presentation.dto.request.CodeUpdateRequest;
import jinwoong.colog.solution.presentation.dto.response.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SolutionCodeService {
    private final JpaProblemRepository jpaProblemRepository;
    private final FileStorage fileStorage;
    private final JpaSolutionCodeRepository jpaSolutionCodeRepository;
    private final FileService fileService;
    @Lazy
    private final SolutionCodeService self = this;

    public CodeCommandResponse createCode(CodeCreateRequest codeCreateRequest, MultipartFile codeFile, MultipartFile memoFile) {
        Long problemId = codeCreateRequest.getProblemId();
        final ProblemEntity problem = jpaProblemRepository.findById(problemId)
                .orElseThrow(() -> new IllegalArgumentException("해당 문제를 찾을 수 없습니다. id: %d".formatted(problemId)));

        String codeFileUrl = null;
        String memoUrl = null;

        try {
            String title = codeCreateRequest.getTitle();
            codeFileUrl = fileService.saveOrReplaceFile(
                    codeFile, title, null, "problems/%s"
            );
            memoUrl = fileService.saveOrReplaceFile(
                    memoFile, title, null, "problems/%s"
            );

            SolutionCodeEntity entity = codeCreateRequest.toEntity(codeFileUrl, memoUrl, problem);
            SolutionCodeEntity savedEntity = jpaSolutionCodeRepository.save(entity);

            return CodeCommandResponse.builder()
                    .problemId(problemId)
                    .codeId(savedEntity.getId())
                    .build();
        } catch (RuntimeException e) {
            rollbackFiles(codeFileUrl, memoUrl);
            throw e;

        }
    }

    private void rollbackFiles(String codeUrl, String memoUrl) {
        if (codeUrl != null) {
            try {
                fileService.delete(codeUrl);
            } catch (Exception ex) {
                log.error("code rollback 실패", ex);
            }
        }
        if (memoUrl != null) {
            try {
                fileService.delete(memoUrl);
            } catch (Exception ex) {
                log.error("memo rollback 실패", ex);
            }
        }
    }

    @Transactional(readOnly = true)
    public CodeListResponse searchCodes(CodeSearchRequest request) {
        List<SolutionCodeEntity> solutionCodeEntities = jpaSolutionCodeRepository.searchCodes(request);

        List<SolutionCodeDTO> codes = solutionCodeEntities.stream()
                .map(SolutionCodeDTO::from)
                .toList();

        long totalCount = jpaSolutionCodeRepository.countCodes(request);

        return CodeListResponse.builder()
                .codes(codes)
                .page(request.getPage())
                .size(request.getSize())
                .totalCount(totalCount)
                .build();
    }

    @Transactional
    public CodeCommandResponse updateCode(
            Long id,
            CodeUpdateRequest codeUpdateRequest,
            MultipartFile codeFile,
            MultipartFile memoFile
    ) {
        SolutionCodeEntity foundEntity = jpaSolutionCodeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 코드를 찾을 수 없습니다. id: %d".formatted(id)));

        String newCodeFileUrl = null;
        String newMemoFileUrl = null;

        try {
            String oldCodeFileUrl = foundEntity.getCodeFileUrl();
            newCodeFileUrl = saveOrReplaceFile(codeFile, foundEntity.getProblemTitle(), oldCodeFileUrl);
            foundEntity.updateCodeFileUrl(newCodeFileUrl);

            String oldMemoFileUrl = foundEntity.getMemoFileUrl();
            newMemoFileUrl = saveOrReplaceFile(memoFile, foundEntity.getProblemTitle(), oldMemoFileUrl);
            foundEntity.updateMemoFileUrl(newMemoFileUrl);

            foundEntity.update(
                    codeUpdateRequest.getTitle(),
                    codeUpdateRequest.getLanguage()
            );

            return CodeCommandResponse.builder()
                    .problemId(foundEntity.getProblemId())
                    .codeId(foundEntity.getId())
                    .build();
        } catch (RuntimeException e) {
            rollbackFiles(newCodeFileUrl, newMemoFileUrl);
            throw e;
        }
    }

    private String saveOrReplaceFile(MultipartFile file, String title, String oldUrl) {
        if (oldUrl != null) { // oldUrl == null이면 save
            fileStorage.delete(oldUrl);
        }
        if (file == null || file.isEmpty()) {
            return null;
        }
        FileInfo info = fileStorage.save(
                file,
                "problems/%s".formatted(title)
        );
        return info.getRelativePath();
    }

    @Transactional
    public CodeStatusChangeResponse changeStatus(CodeStatusChangeRequest request) {
        Status targetStatus = request.getStatus();

        return switch (targetStatus) {
            case ACTIVE -> activate(request);
            case DELETED -> hide(request);
            default -> throw new InvalidRequestStateException("지원하지 않는 상태 변경 요청입니다: " + targetStatus);
        };
    }

    @Transactional
    public CodeStatusChangeResponse hide(CodeStatusChangeRequest request) {
        validateTargetStatus(request.getStatus(), Status.DELETED);

        List<Long> ids = request.getIds();
        for (Long id : ids) {
            SolutionCodeEntity entity = jpaSolutionCodeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("해당 코드를 찾을 수 없습니다. id: %d".formatted(id)));
            if (entity.getStatus() == Status.DELETED) {
                throw new IllegalStateException("이미 삭제된 코드입니다. id: %d".formatted(id));
            }
            entity.changeStatus(Status.DELETED);
        }

        return buildStatusChangeResponse(ids, Status.DELETED);
    }

    @Transactional
    public CodeStatusChangeResponse activate(CodeStatusChangeRequest request) {
        validateTargetStatus(request.getStatus(), Status.ACTIVE);

        List<Long> ids = request.getIds();
        for (Long id : ids) {
            SolutionCodeEntity entity = jpaSolutionCodeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("해당 코드를 찾을 수 없습니다. id: %d".formatted(id)));
            if (entity.getStatus() != Status.DELETED) {
                throw new IllegalStateException("삭제된 코드만 복원할 수 있습니다. id: %d".formatted(id));
            }
            entity.changeStatus(Status.ACTIVE);
        }

        return buildStatusChangeResponse(ids, Status.ACTIVE);
    }

    private void validateTargetStatus(Status actual, Status expected) {
        if (actual != expected) {
            throw new InvalidRequestStateException("잘못된 요청입니다. 기대 상태: %s, 실제 요청 상태: %s".formatted(expected, actual));
        }
    }

    private CodeStatusChangeResponse buildStatusChangeResponse(List<Long> ids, Status status) {
        return CodeStatusChangeResponse.builder()
                .ids(ids)
                .status(status)
                .build();
    }

    public CodeDeleteResponse deleteCodes(List<Long> ids) {
        List<SolutionCodeEntity> codes = self.deleteCodesInDB(ids);
        List<Long> deletedIds = codes.stream()
                .map(SolutionCodeEntity::getId)
                .toList();

        codes.forEach(code -> {
            String codeFileUrl = code.getCodeFileUrl();
            String memoFileUrl = code.getMemoFileUrl();
            try {
                fileService.delete(codeFileUrl);
                fileService.delete(memoFileUrl);
            } catch (RuntimeException e) {
                log.error("파일 삭제 실패: {}", code.getId(), e);
            }
        });

        return CodeDeleteResponse.builder()
                .ids(deletedIds)
                .build();
    }

    @Transactional
    public List<SolutionCodeEntity> deleteCodesInDB(List<Long> ids) {
        List<SolutionCodeEntity> codes = jpaSolutionCodeRepository.findAllById(ids);
        jpaSolutionCodeRepository.deleteAllInBatch(codes);
        return codes;
    }
}
