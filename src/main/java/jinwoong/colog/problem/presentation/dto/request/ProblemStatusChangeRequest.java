package jinwoong.colog.problem.presentation.dto.request;

import jinwoong.colog.api.core.domain.Status;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemStatusChangeRequest {
    @Getter(AccessLevel.NONE)
    private final List<Long> ids;
    private final Status status;

    public List<Long> getIds() {
        return List.copyOf(ids);
    }
}
