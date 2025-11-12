package jinwoong.colog.solution.service;

import com.sun.jdi.request.InvalidRequestStateException;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.file.domain.FileInfo;
import jinwoong.colog.file.repository.FileStorage;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SolutionCodeService {
    private final JpaProblemRepository jpaProblemRepository;
    private final FileStorage fileStorage;
    private final JpaSolutionCodeRepository jpaSolutionCodeRepository;

    public CodeCommandResponse createCode(CodeCreateRequest codeCreateRequest, MultipartFile codeFile, MultipartFile memoFile) {
        Long problemId = codeCreateRequest.getProblemId();
        ProblemEntity problem = jpaProblemRepository.findById(problemId)
                .orElseThrow(() -> new IllegalArgumentException("해당 문제를 찾을 수 없습니다. id: %d".formatted(problemId)));

        String codeFileUrl = null;
        String memoUrl = null;

        if (codeFile != null && !codeFile.isEmpty()) {
            FileInfo contentInfo = fileStorage.save(
                    codeFile,
                    "problems/%s/%s".formatted(
                            problem.getTitle(),
                            codeFile.getOriginalFilename()
                    )
            );
            codeFileUrl = contentInfo.getDownloadUrl();
        }

        if (memoFile != null && !memoFile.isEmpty()) {
            FileInfo memoInfo = fileStorage.save(
                    memoFile,
                    "problems/%s/%s".formatted(
                            problem.getTitle(),
                            memoFile.getOriginalFilename()
                    )
            );
            memoUrl = memoInfo.getDownloadUrl();
        }

        SolutionCodeEntity entity = codeCreateRequest.toEntity(codeFileUrl, memoUrl, problem);
        SolutionCodeEntity savedEntity = jpaSolutionCodeRepository.save(entity);

        return CodeCommandResponse.builder()
                .problemId(problemId)
                .codeId(savedEntity.getId())
                .build();

    }

    @Transactional(readOnly = true)
    public CodeListResponse searchCodes(CodeSearchRequest request) {
        List<SolutionCodeEntity> solutionCodeEntities = jpaSolutionCodeRepository.searchCodes(request);

        List<SolutionCodeDTO> codes = solutionCodeEntities.stream()
                .map(SolutionCodeDTO::from)
                .toList();

        return CodeListResponse.builder()
                .codes(codes)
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

        // 파일 교체 처리
        if (codeFile != null && !codeFile.isEmpty()) {
            // 기존 파일 삭제
            if (foundEntity.getCodeFileUrl() != null) {
                fileStorage.delete(foundEntity.getCodeFileUrl());
            }
            FileInfo newContent = fileStorage.save(
                    codeFile,
                    "problems/%s/%s".formatted(foundEntity.getProblem().getTitle(), codeFile.getOriginalFilename())
            );
            foundEntity.updateCodeFileUrl(newContent.getDownloadUrl());
        }

        if (memoFile != null && !memoFile.isEmpty()) {
            if (foundEntity.getMemoFileUrl() != null) {
                fileStorage.delete(foundEntity.getMemoFileUrl());
            }
            FileInfo newMemo = fileStorage.save(
                    memoFile,
                    "problems/%s/%s".formatted(foundEntity.getProblem().getTitle(), memoFile.getOriginalFilename())
            );
            foundEntity.updateMemoFileUrl(newMemo.getDownloadUrl());
        }

        foundEntity.update(
                codeUpdateRequest.getTitle(),
                codeUpdateRequest.getLanguage()
        );

        return CodeCommandResponse.builder()
                .problemId(foundEntity.getProblem().getId())
                .codeId(foundEntity.getId())
                .build();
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
                    .orElseThrow(() -> new IllegalArgumentException("해당 문제를 찾을 수 없습니다. id: %d".formatted(id)));
            if (entity.getStatus() == Status.DELETED) {
                throw new IllegalStateException("이미 삭제된 문제입니다. id: %d".formatted(id));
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
                    .orElseThrow(() -> new IllegalArgumentException("해당 문제를 찾을 수 없습니다. id: %d".formatted(id)));
            if (entity.getStatus() != Status.DELETED) {
                throw new IllegalStateException("삭제된 문제만 복원할 수 있습니다. id: %d".formatted(id));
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

    @Transactional
    public CodeDeleteResponse deleteCodes(List<Long> ids) {
        List<SolutionCodeEntity> codes = jpaSolutionCodeRepository.findAllById(ids);
        codes.forEach(code -> {
            if (code.getCodeFileUrl() != null) {
                fileStorage.delete(code.getCodeFileUrl());
            }
            if (code.getMemoFileUrl() != null) {
                fileStorage.delete(code.getMemoFileUrl());
            }
        });

        jpaSolutionCodeRepository.deleteAllInBatch(codes);

        return CodeDeleteResponse.builder()
                .ids(ids)
                .build();
    }
}
