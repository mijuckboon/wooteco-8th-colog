package jinwoong.colog.problem.domain.repository;

import java.util.List;
import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Difficulty;

public interface DifficultyRepository extends EnumRepository<Difficulty> {
    @Override
    List<Difficulty> findAll();
}