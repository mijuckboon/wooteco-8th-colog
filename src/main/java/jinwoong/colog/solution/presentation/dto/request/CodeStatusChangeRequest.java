package jinwoong.colog.solution.presentation.dto.request;

import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeStatusChangeRequest {
    private List<Long> ids;
    private Status status;
}
