package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.problem.domain.aggregate.AlgorithmType;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AlgorithmTypeRepositoryImpl implements AlgorithmTypeRepository {
    @Override
    public List<AlgorithmType> findAll() {
        return List.of(AlgorithmType.values());
    }
}
