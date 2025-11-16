package jinwoong.colog.problem.presentation.dto.request;

import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemUpdateRequest {
    private final String title;
    private final String sourceUrl;
    private final Source source;
    private final Difficulty difficulty;
    @Getter(AccessLevel.NONE)
    private final List<String> algorithmTypes;
    @Getter(AccessLevel.NONE)
    private final List<String> categories;
    @Getter(AccessLevel.NONE)
    private final List<String> classes;
    @Getter(AccessLevel.NONE)
    @Builder.Default
    private final boolean contentIsUpdated = false;
    @Getter(AccessLevel.NONE)
    @Builder.Default
    private final boolean memoIsUpdated = false;


    public List<String> getAlgorithmTypes() {
        return List.copyOf(algorithmTypes);
    }

    public List<String> getCategories() {
        return List.copyOf(categories);
    }

    public List<String> getClasses() {
        return List.copyOf(classes);
    }

    public boolean contentIsUpdated() {
        return contentIsUpdated;
    }

    public boolean memoIsUpdated() {
        return memoIsUpdated;
    }
}
