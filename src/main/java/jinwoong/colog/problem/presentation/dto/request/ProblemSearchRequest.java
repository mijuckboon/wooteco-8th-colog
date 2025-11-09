package jinwoong.colog.problem.presentation.dto.request;

import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.domain.aggregate.AlgorithmType;
import jinwoong.colog.problem.domain.aggregate.Category;
import jinwoong.colog.problem.domain.aggregate.Class;
import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import lombok.Builder;
import lombok.Getter;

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
