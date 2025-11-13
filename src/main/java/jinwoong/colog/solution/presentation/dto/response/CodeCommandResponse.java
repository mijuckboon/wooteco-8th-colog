package jinwoong.colog.solution.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeCommandResponse {
    private final Long problemId;
    private final Long codeId;
}
