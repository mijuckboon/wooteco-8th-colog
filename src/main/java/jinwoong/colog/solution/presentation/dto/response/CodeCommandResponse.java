package jinwoong.colog.solution.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeCommandResponse {
    private Long problemId;
    private Long codeId;
}
