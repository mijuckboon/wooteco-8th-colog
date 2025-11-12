package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.api.core.domain.Status;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemStatusChangeResponse {
    private List<Long> ids;
    private Status status;
}
