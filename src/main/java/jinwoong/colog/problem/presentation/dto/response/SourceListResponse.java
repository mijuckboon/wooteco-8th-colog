package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.problem.domain.aggregate.Source;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class SourceListResponse {
    @Getter(AccessLevel.NONE)
    private final List<Source> sources;

    public List<Source> getSources() {
        return List.copyOf(sources);
    }
}
