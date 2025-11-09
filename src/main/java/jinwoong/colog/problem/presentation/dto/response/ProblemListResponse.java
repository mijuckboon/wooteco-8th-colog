package jinwoong.colog.problem.presentation.dto.response;

import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProblemListResponse {
    List<ProblemDTO> problems;
}
