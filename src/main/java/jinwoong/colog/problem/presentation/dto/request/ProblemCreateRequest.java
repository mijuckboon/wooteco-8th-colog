package jinwoong.colog.problem.presentation.dto.request;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProblemCreateRequest {
    private final String title;
    private final String sourceUrl;
    private final Source source;
    private final Difficulty difficulty;
    private final String algorithmType;
    private final String category;
    private final String problemClass;

    public ProblemEntity toEntity(String contentUrl, String memoUrl) {
        return ProblemEntity.builder()
                .title(title)
                .contentFileUrl(contentUrl)
                .sourceUrl(sourceUrl)
                .source(source)
                .difficulty(difficulty)
                .algorithmType(algorithmType)
                .category(category)
                .problemClass(problemClass)
                .memoFileUrl(memoUrl)
                .status(Status.ACTIVE)
                .build();
    }
}
