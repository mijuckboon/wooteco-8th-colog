package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.problem.domain.aggregate.Difficulty;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class DifficultyListResponse {
    @Getter(AccessLevel.NONE)
    private final List<Difficulty> difficulties;

    public List<Difficulty> getDifficulties() {
        return List.copyOf(difficulties);
    }
}
