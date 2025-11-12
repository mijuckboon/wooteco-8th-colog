package jinwoong.colog.problem.presentation.dto.request;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.domain.aggregate.*;
import jinwoong.colog.problem.domain.aggregate.Class;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemSearchRequest {
    private String titleContains;
    private List<Source> targetSources;
    private List<Difficulty> targetDifficultys;
    private List<AlgorithmType> targetAlgorithmTypes;
    private List<Category> targetCategories;
    private List<Class> targetClasses;
    private Status status;
}
