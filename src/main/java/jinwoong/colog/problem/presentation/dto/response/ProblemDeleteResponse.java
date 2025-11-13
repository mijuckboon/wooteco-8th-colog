package jinwoong.colog.problem.presentation.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class ProblemDeleteResponse {
    @Getter(AccessLevel.NONE)
    private final List<Long> ids;

    public List<Long> getIds() {
        return List.copyOf(ids);
    }
}
