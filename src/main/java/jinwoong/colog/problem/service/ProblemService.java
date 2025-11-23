package jinwoong.colog.problem.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jdi.request.InvalidRequestStateException;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.file.service.FileService;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.problem.infrastructure.jpa.repository.JpaProblemRepository;
import jinwoong.colog.problem.presentation.dto.request.ProblemCreateRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemSearchRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemStatusChangeRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemUpdateRequest;
import jinwoong.colog.problem.presentation.dto.response.*;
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
public class ProblemService {

    private final JpaProblemRepository jpaProblemRepository;
    private final ObjectMapper objectMapper;
    private final FileService fileService;
    @Lazy
    private final ProblemService self = this;

    @Transactional
    public ProblemCommandResponse createProblem(
            ProblemCreateRequest problemCreateRequest,
            MultipartFile contentFile,
            MultipartFile memoFile
    ) {
        String contentUrl = null;
        String memoUrl = null;

        try {
            contentUrl = fileService.saveOrReplaceFile(
                    contentFile, problemCreateRequest.getTitle(), null, "problems/%s"
            );
            memoUrl = fileService.saveOrReplaceFile(
                    memoFile, problemCreateRequest.getTitle(), null, "problems/%s"
            );

            ProblemEntity entity = problemCreateRequest.toEntity(contentUrl, memoUrl, objectMapper);
            ProblemEntity savedEntity = jpaProblemRepository.save(entity);

            return ProblemCommandResponse.builder()
                    .id(savedEntity.getId())
                    .build();

        } catch (RuntimeException e) {
            rollbackFiles(contentUrl, memoUrl);
            throw e;
        }
    }

    private void rollbackFiles(String contentUrl, String memoUrl) {
        if (contentUrl != null) {
            try {
                fileService.delete(contentUrl);
            } catch (Exception ex) {
                log.error("content rollback 실패", ex);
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
    public ProblemListResponse searchProblems(ProblemSearchRequest request) {
        List<ProblemEntity> problemEntities = jpaProblemRepository.searchProblems(request);
        List<ProblemDTO> problems = problemEntities.stream()
                .map(ProblemDTO::from)
                .toList();
        long totalCount = jpaProblemRepository.countProblems(request);

        return ProblemListResponse.builder()
                .problems(problems)
                .page(request.getPage())
                .size(request.getSize())
                .totalCount(totalCount)
                .build();
    }

    @Transactional
    public ProblemCommandResponse updateProblem(
            Long id,
            ProblemUpdateRequest problemUpdateRequest,
            MultipartFile contentFile,
            MultipartFile memoFile
    ) {
        ProblemEntity foundEntity = jpaProblemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 문제를 찾을 수 없습니다. id: %d".formatted(id)));

        String algorithmTypes = serializeList(problemUpdateRequest.getAlgorithmTypes());
        String categories = serializeList(problemUpdateRequest.getCategories());
        String classes = serializeList(problemUpdateRequest.getClasses());
        String problemTitle = problemUpdateRequest.getTitle();

        String newContentUrl = null;
        String newMemoUrl = null;

        try {
            String oldContentUrl = foundEntity.getContentFileUrl();
            newContentUrl = fileService.saveOrReplaceFile(
                    contentFile, problemTitle, oldContentUrl, problemUpdateRequest.contentIsUpdated(), "problems/%s"
            );
            foundEntity.updateContentFileUrl(newContentUrl);

            String oldMemoUrl = foundEntity.getMemoFileUrl();
            newMemoUrl = fileService.saveOrReplaceFile(
                    memoFile, problemTitle, oldMemoUrl, problemUpdateRequest.memoIsUpdated(), "problems/%s"
            );
            foundEntity.updateMemoFileUrl(newMemoUrl);

            foundEntity.update(
                    problemTitle,
                    problemUpdateRequest.getSourceUrl(),
                    problemUpdateRequest.getSource(),
                    problemUpdateRequest.getDifficulty(),
                    algorithmTypes,
                    categories,
                    classes
            );

            return ProblemCommandResponse.builder()
                    .id(foundEntity.getId())
                    .build();
        } catch (RuntimeException e) {
            rollbackFiles(newContentUrl, newMemoUrl);
            throw e;
        }
    }

    private String serializeList(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Json processing error", e);
        }
    }

    @Transactional
    public ProblemStatusChangeResponse changeStatus(ProblemStatusChangeRequest request) {
        Status targetStatus = request.getStatus();

        return switch (targetStatus) {
            case ACTIVE -> activate(request);
            case DELETED -> hide(request);
            default -> throw new InvalidRequestStateException("지원하지 않는 상태 변경 요청입니다: " + targetStatus);
        };
    }

    @Transactional
    public ProblemStatusChangeResponse hide(ProblemStatusChangeRequest request) {
        validateTargetStatus(request.getStatus(), Status.DELETED);

        List<Long> ids = request.getIds();
        for (Long id : ids) {
            ProblemEntity entity = jpaProblemRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("해당 문제를 찾을 수 없습니다. id: %d".formatted(id)));
            if (entity.getStatus() == Status.DELETED) {
                throw new IllegalStateException("이미 삭제된 문제입니다. id: %d".formatted(id));
            }
            entity.changeStatus(Status.DELETED);
        }

        return buildStatusChangeResponse(ids, Status.DELETED);
    }

    @Transactional
    public ProblemStatusChangeResponse activate(ProblemStatusChangeRequest request) {
        validateTargetStatus(request.getStatus(), Status.ACTIVE);

        List<Long> ids = request.getIds();
        for (Long id : ids) {
            ProblemEntity entity = jpaProblemRepository.findById(id)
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

    private ProblemStatusChangeResponse buildStatusChangeResponse(List<Long> ids, Status status) {
        return ProblemStatusChangeResponse.builder()
                .ids(ids)
                .status(status)
                .build();
    }

    public ProblemDeleteResponse deleteProblems(List<Long> ids) {
        List<ProblemEntity> problems = self.deleteProblemsInDB(ids);
        List<Long> deletedIds = problems.stream()
                .map(ProblemEntity::getId)
                .toList();

        problems.forEach(problem -> {
            String contentFileUrl = problem.getContentFileUrl();
            String memoFileUrl = problem.getMemoFileUrl();
            try {
                fileService.delete(contentFileUrl);
                fileService.delete(memoFileUrl);
            } catch (RuntimeException e) {
                log.error("파일 삭제 실패: {}", problem.getId(), e);
            }
        });

        return ProblemDeleteResponse.builder()
                .ids(deletedIds)
                .build();
    }

    @Transactional
    public List<ProblemEntity> deleteProblemsInDB(List<Long> ids) {
        List<ProblemEntity> problems = jpaProblemRepository.findAllById(ids);
        jpaProblemRepository.deleteAllInBatch(problems);

        return problems;
    }
}