package jinwoong.colog.solution.presentation.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class CodeListResponse {
    @Getter(AccessLevel.NONE)
    private final List<SolutionCodeDTO> codes;

    public List<SolutionCodeDTO> getCodes() {
        return List.copyOf(codes);
    }
}
