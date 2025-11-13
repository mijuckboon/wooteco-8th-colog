package jinwoong.colog.problem.presentation.dto.request;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.domain.aggregate.*;
import jinwoong.colog.problem.domain.aggregate.Class;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemSearchRequest {
    private final String titleContains;
    @Getter(AccessLevel.NONE)
    private final List<Source> targetSources;
    @Getter(AccessLevel.NONE)
    private final List<Difficulty> targetDifficultys;
    @Getter(AccessLevel.NONE)
    private final List<AlgorithmType> targetAlgorithmTypes;
    @Getter(AccessLevel.NONE)
    private final List<Category> targetCategories;
    @Getter(AccessLevel.NONE)
    private final List<Class> targetClasses;
    private final Status status;

    public List<Source> getTargetSources() {
        return List.copyOf(targetSources);
    }

    public List<Difficulty> getTargetDifficultys() {
        return List.copyOf(targetDifficultys);
    }

    public List<AlgorithmType> getTargetAlgorithmTypes() {
        return List.copyOf(targetAlgorithmTypes);
    }

    public List<Category> getTargetCategories() {
        return List.copyOf(targetCategories);
    }

    public List<Class> getTargetClasses() {
        return List.copyOf(targetClasses);
    }
}
