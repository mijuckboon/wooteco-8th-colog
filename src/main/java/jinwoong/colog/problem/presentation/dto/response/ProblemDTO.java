package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProblemDTO {
    private final Long id;
    private final String title;
    private final String contentFileUrl;
    private final String sourceUrl;
    private final Source source;
    private final Difficulty difficulty;
    private final String algorithmType;
    private final String category;
    private final String problemClass;
    private final String memoFileUrl;
    private final Status status;

    public static ProblemDTO from(ProblemEntity entity) {
        return ProblemDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .contentFileUrl(entity.getContentFileUrl())
                .sourceUrl(entity.getSourceUrl())
                .source(entity.getSource())
                .difficulty(entity.getDifficulty())
                .algorithmType(entity.getAlgorithmType())
                .category(entity.getCategory())
                .problemClass(entity.getProblemClass())
                .memoFileUrl(entity.getMemoFileUrl())
                .status(entity.getStatus())
                .build();
    }
}
