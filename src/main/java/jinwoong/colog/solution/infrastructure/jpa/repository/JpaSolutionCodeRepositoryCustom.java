package jinwoong.colog.solution.infrastructure.jpa.repository;

import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.problem.presentation.dto.request.ProblemSearchRequest;
import jinwoong.colog.solution.infrastructure.jpa.entity.SolutionCodeEntity;
import jinwoong.colog.solution.presentation.dto.request.CodeSearchRequest;

import java.util.List;

public interface JpaSolutionCodeRepositoryCustom {
    List<SolutionCodeEntity> searchCodes(CodeSearchRequest request);
}