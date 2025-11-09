package jinwoong.colog.problem.presentation.dto.request;

import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProblemStatusChangeRequest {
    private List<Long> ids;
    private Status status;
}
