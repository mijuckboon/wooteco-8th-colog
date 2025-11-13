package jinwoong.colog.solution.presentation.dto.response;

import java.util.List;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Builder
public class CodeDeleteResponse {
    @Getter(AccessLevel.NONE)
    private final List<Long> ids;

    public List<Long> getIds() {
        return List.copyOf(ids);
    }
}
