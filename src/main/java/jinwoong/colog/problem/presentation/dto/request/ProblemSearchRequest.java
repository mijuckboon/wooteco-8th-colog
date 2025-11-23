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
    private final List<Difficulty> targetDifficulties;
    @Getter(AccessLevel.NONE)
    private final List<AlgorithmType> targetAlgorithmTypes;
    @Getter(AccessLevel.NONE)
    private final List<Category> targetCategories;
    @Getter(AccessLevel.NONE)
    private final List<Class> targetClasses;
    private final Status status;
    private final Integer page;
    private final Integer size;

    public List<Source> getTargetSources() {
        if (targetSources == null) {
            return List.of();
        }
        return List.copyOf(targetSources);
    }

    public List<Difficulty> getTargetDifficulties() {
        if (targetDifficulties == null) {
            return List.of();
        }
        return List.copyOf(targetDifficulties);
    }

    public List<AlgorithmType> getTargetAlgorithmTypes() {
        if (targetAlgorithmTypes == null) {
            return List.of();
        }
        return List.copyOf(targetAlgorithmTypes);
    }

    public List<Category> getTargetCategories() {
        if (targetCategories == null) {
            return List.of();
        }
        return List.copyOf(targetCategories);
    }

    public List<Class> getTargetClasses() {
        if (targetClasses == null) {
            return List.of();
        }
        return List.copyOf(targetClasses);
    }
}
