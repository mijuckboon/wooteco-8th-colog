package jinwoong.colog.problem.presentation.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemListResponse {
    List<ProblemDTO> problems;
}
