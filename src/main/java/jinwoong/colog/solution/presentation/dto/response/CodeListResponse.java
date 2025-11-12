package jinwoong.colog.solution.presentation.dto.response;

import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeListResponse {
    List<SolutionCodeDTO> codes;
}
