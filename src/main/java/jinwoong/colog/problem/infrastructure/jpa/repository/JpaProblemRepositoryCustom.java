package jinwoong.colog.problem.infrastructure.jpa.repository;

import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.problem.presentation.dto.request.ProblemSearchRequest;

import java.util.List;

public interface JpaProblemRepositoryCustom {
    List<ProblemEntity> searchProblems(ProblemSearchRequest request);

    long countProblems(ProblemSearchRequest request);
}