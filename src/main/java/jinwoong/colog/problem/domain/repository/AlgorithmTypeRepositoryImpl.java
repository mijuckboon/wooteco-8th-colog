package jinwoong.colog.problem.domain.repository;

import java.util.Arrays;
import java.util.List;
import jinwoong.colog.problem.domain.aggregate.AlgorithmType;
import org.springframework.stereotype.Repository;

@Repository
public class AlgorithmTypeRepositoryImpl implements AlgorithmTypeRepository {
    @Override
    public List<AlgorithmType> findAll() {
        return Arrays.asList(AlgorithmType.values());
    }
}
