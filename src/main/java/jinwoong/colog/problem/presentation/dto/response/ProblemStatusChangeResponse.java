package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.api.core.domain.Status;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemStatusChangeResponse {
    @Getter(AccessLevel.NONE)
    private final List<Long> ids;
    private final Status status;

    public List<Long> getIds() {
        return List.copyOf(ids);
    }
}
