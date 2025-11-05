package jinwoong.colog.problem.domain.repository;

import java.util.List;
import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Class;

public interface ClassRepository extends EnumRepository<Class> {
    @Override
    List<Class> findAll();
}