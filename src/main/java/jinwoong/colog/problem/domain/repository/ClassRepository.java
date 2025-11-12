package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Class;

import java.util.List;

public interface ClassRepository extends EnumRepository<Class> {
    @Override
    List<Class> findAll();
}