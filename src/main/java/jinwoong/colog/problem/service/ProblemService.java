package jinwoong.colog.problem.service;

import com.sun.jdi.request.InvalidRequestStateException;
import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.file.domain.FileInfo;
import jinwoong.colog.file.repository.FileStorage;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.problem.infrastructure.jpa.repository.JpaProblemRepository;
import jinwoong.colog.problem.presentation.dto.request.ProblemCreateRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemSearchRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemStatusChangeRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemUpdateRequest;
import jinwoong.colog.problem.presentation.dto.response.ProblemCommandResponse;
import jinwoong.colog.problem.presentation.dto.response.ProblemDTO;
import jinwoong.colog.problem.presentation.dto.response.ProblemDeleteResponse;
import jinwoong.colog.problem.presentation.dto.response.ProblemListResponse;
import jinwoong.colog.problem.presentation.dto.response.ProblemStatusChangeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ProblemService {

    private final JpaProblemRepository jpaProblemRepository;
    private final FileStorage fileStorage;

    @Transactional
    public ProblemCommandResponse createProblem(
            ProblemCreateRequest problemCreateRequest,
            MultipartFile contentFile,
            MultipartFile memoFile
    ) {
        String contentUrl = null;
        String memoUrl = null;

        if (contentFile != null && !contentFile.isEmpty()) {
            FileInfo contentInfo = fileStorage.save(
                    contentFile,
                    "problems/%s/%s".formatted(
                            problemCreateRequest.getTitle(),
                            contentFile.getOriginalFilename()
                    )
            );
            contentUrl = contentInfo.getDownloadUrl();
        }

        if (memoFile != null && !memoFile.isEmpty()) {
            FileInfo memoInfo = fileStorage.save(
                    memoFile,
                    "problems/%s/%s".formatted(
                            problemCreateRequest.getTitle(),
                            memoFile.getOriginalFilename()
                    )
            );
            memoUrl = memoInfo.getDownloadUrl();
        }

        ProblemEntity entity = problemCreateRequest.toEntity(contentUrl, memoUrl);
        ProblemEntity savedEntity = jpaProblemRepository.save(entity);
        return ProblemCommandResponse.builder()
                .id(savedEntity.getId())
                .build();
    }

    @Transactional(readOnly = true)
    public ProblemListResponse searchProblems(ProblemSearchRequest request) {
        List<ProblemEntity> problemEntities = jpaProblemRepository.searchProblems(request);
        List<ProblemDTO> problems = problemEntities.stream()
                .map(ProblemDTO::from)
                .toList();

        return ProblemListResponse.builder()
                .problems(problems)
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

        // 파일 교체 처리
        if (contentFile != null && !contentFile.isEmpty()) {
            // 기존 파일 삭제
            if (foundEntity.getContentFileUrl() != null) {
                fileStorage.delete(foundEntity.getContentFileUrl());
            }
            FileInfo newContent = fileStorage.save(
                    contentFile,
                    "problems/%s/%s".formatted(problemUpdateRequest.getTitle(), contentFile.getOriginalFilename())
            );
            foundEntity.updateContentFileUrl(newContent.getDownloadUrl());
        }

        if (memoFile != null && !memoFile.isEmpty()) {
            if (foundEntity.getMemoFileUrl() != null) {
                fileStorage.delete(foundEntity.getMemoFileUrl());
            }
            FileInfo newMemo = fileStorage.save(
                    memoFile,
                    "problems/%s/%s".formatted(problemUpdateRequest.getTitle(), memoFile.getOriginalFilename())
            );
            foundEntity.updateMemoFileUrl(newMemo.getDownloadUrl());
        }

        foundEntity.update(
                problemUpdateRequest.getTitle(),
                problemUpdateRequest.getSourceUrl(),
                problemUpdateRequest.getSource(),
                problemUpdateRequest.getDifficulty(),
                problemUpdateRequest.getAlgorithmType(),
                problemUpdateRequest.getCategory(),
                problemUpdateRequest.getProblemClass()
        );

        return ProblemCommandResponse.builder()
                .id(foundEntity.getId())
                .build();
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

    @Transactional
    public ProblemDeleteResponse deleteProblems(List<Long> ids) {
        List<ProblemEntity> problems = jpaProblemRepository.findAllById(ids);
        problems.forEach(problem -> {
            if (problem.getContentFileUrl() != null) {
                fileStorage.delete(problem.getContentFileUrl());
            }
            if (problem.getMemoFileUrl() != null) {
                fileStorage.delete(problem.getMemoFileUrl());
            }
        });

        jpaProblemRepository.deleteAllInBatch(problems);

        return ProblemDeleteResponse.builder()
                .ids(ids)
                .build();
    }

}