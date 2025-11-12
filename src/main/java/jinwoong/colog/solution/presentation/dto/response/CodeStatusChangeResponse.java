package jinwoong.colog.solution.presentation.dto.response;

import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeStatusChangeResponse {
    private List<Long> ids;
    private Status status;
}
