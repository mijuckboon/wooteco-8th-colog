package jinwoong.colog.problem.infrastructure.jpa.repository;

import java.util.List;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.problem.presentation.dto.request.ProblemSearchRequest;

public interface JpaProblemRepositoryCustom {
    List<ProblemEntity> searchProblems(ProblemSearchRequest request);
}