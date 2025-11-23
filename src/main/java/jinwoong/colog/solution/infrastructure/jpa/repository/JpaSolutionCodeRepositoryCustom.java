package jinwoong.colog.solution.infrastructure.jpa.repository;

import jinwoong.colog.solution.infrastructure.jpa.entity.SolutionCodeEntity;
import jinwoong.colog.solution.presentation.dto.request.CodeSearchRequest;

import java.util.List;

public interface JpaSolutionCodeRepositoryCustom {
    List<SolutionCodeEntity> searchCodes(CodeSearchRequest request);

    long countCodes(CodeSearchRequest request);
}