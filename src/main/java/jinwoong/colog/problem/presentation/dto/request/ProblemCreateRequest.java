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
    private String title;
    private String sourceUrl;
    private Source source;
    private Difficulty difficulty;
    private String algorithmType;
    private String category;
    private String problemClass;
    private Status status;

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
                .status(status)
                .build();
    }
}
