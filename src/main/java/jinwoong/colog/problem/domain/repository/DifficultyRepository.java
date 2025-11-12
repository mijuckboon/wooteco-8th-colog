package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Difficulty;

import java.util.List;

public interface DifficultyRepository extends EnumRepository<Difficulty> {
    @Override
    List<Difficulty> findAll();
}