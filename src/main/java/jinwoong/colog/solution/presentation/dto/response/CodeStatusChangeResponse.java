package jinwoong.colog.solution.presentation.dto.response;

import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeStatusChangeResponse {
    @Getter(AccessLevel.NONE)
    private final List<Long> ids;
    private final Status status;

    public List<Long> getIds() {
        return List.copyOf(ids);
    }
}
