package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.AlgorithmType;

import java.util.List;

public interface AlgorithmTypeRepository extends EnumRepository<AlgorithmType> {
    @Override
    List<AlgorithmType> findAll();
}