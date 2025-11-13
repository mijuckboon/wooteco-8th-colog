package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.problem.domain.aggregate.Difficulty;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DifficultyRepositoryImpl implements DifficultyRepository {
    @Override
    public List<Difficulty> findAll() {
        return List.of(Difficulty.values());
    }
}