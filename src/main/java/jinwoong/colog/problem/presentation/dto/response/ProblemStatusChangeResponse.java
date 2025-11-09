package jinwoong.colog.problem.presentation.dto.response;

import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProblemStatusChangeResponse {
    private List<Long> ids;
    private Status status;
}
