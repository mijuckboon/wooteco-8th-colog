package jinwoong.colog.solution.presentation.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CodeListResponse {
    @Getter(AccessLevel.NONE)
    private final List<SolutionCodeDTO> codes;
    private final Integer page;
    private final Integer size;
    private final long totalCount;

    public List<SolutionCodeDTO> getCodes() {
        if (codes == null) {
            return List.of();
        }
        return List.copyOf(codes);
    }
}
