package jinwoong.colog.problem.domain.repository;

import java.util.List;
import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.AlgorithmType;

public interface AlgorithmTypeRepository extends EnumRepository<AlgorithmType> {
    @Override
    List<AlgorithmType> findAll();
}