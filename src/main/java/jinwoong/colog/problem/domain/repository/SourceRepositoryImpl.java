package jinwoong.colog.problem.domain.repository;

import java.util.Arrays;
import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Source;
import org.springframework.stereotype.Repository;

@Repository
public class SourceRepositoryImpl implements SourceRepository {
    @Override
    public List<Source> findAll() {
        return Arrays.asList(Source.values());
    }
}