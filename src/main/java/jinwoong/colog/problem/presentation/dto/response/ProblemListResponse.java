package jinwoong.colog.problem.presentation.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemListResponse {
    @Getter(AccessLevel.NONE)
    private final List<ProblemDTO> problems;
    private final Integer page;
    private final Integer size;
    private final long totalCount;

    public List<ProblemDTO> getProblems() {
        return List.copyOf(problems);
    }
}
