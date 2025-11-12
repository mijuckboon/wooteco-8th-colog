package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Source;

import java.util.List;

public interface SourceRepository extends EnumRepository<Source> {
    @Override
    List<Source> findAll();
}