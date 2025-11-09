package jinwoong.colog.problem.presentation.dto.request;

import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProblemUpdateRequest {
    private String title;
    private String sourceUrl;
    private Source source;
    private Difficulty difficulty;
    private String algorithmType;
    private String category;
    private String problemClass;
}
