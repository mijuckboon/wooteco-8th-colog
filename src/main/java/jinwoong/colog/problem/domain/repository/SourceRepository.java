package jinwoong.colog.problem.domain.repository;

import java.util.List;
import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Source;

public interface SourceRepository extends EnumRepository<Source> {
    @Override
    List<Source> findAll();
}