package jinwoong.colog.problem.domain.repository;

import java.util.Arrays;
import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Difficulty;
import org.springframework.stereotype.Repository;

@Repository
public class DifficultyRepositoryImpl implements DifficultyRepository {
    @Override
    public List<Difficulty> findAll() {
        return Arrays.asList(Difficulty.values());
    }
}