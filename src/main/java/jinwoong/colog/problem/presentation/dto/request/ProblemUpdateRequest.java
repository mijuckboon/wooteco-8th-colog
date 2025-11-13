package jinwoong.colog.problem.presentation.dto.request;

import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProblemUpdateRequest {
    private final String title;
    private final String sourceUrl;
    private final Source source;
    private final Difficulty difficulty;
    private final String algorithmType;
    private final String category;
    private final String problemClass;
}
