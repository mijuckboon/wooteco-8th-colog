package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.problem.domain.aggregate.Source;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class SourceRepositoryImpl implements SourceRepository {
    @Override
    public List<Source> findAll() {
        return Arrays.asList(Source.values());
    }
}