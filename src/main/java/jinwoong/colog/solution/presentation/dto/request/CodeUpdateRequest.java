package jinwoong.colog.solution.presentation.dto.request;

import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeUpdateRequest {
    private final Long problemId;
    private final String title;
    private final Language language;
}
