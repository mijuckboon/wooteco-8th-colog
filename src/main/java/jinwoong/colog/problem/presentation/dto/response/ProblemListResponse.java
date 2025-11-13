package jinwoong.colog.problem.presentation.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class ProblemListResponse {
    @Getter(AccessLevel.NONE)
    private final List<ProblemDTO> problems;

    public List<ProblemDTO> getProblems() {
        return List.copyOf(problems);
    }
}
