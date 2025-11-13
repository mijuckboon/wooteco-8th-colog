package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.problem.domain.aggregate.AlgorithmType;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class AlgorithmTypeListResponse {
    @Getter(AccessLevel.NONE)
    private final List<AlgorithmType> algorithmTypes;

    public List<AlgorithmType> getAlgorithmTypes() {
        return List.copyOf(algorithmTypes);
    }
}
