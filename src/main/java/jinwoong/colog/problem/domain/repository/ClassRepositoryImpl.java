package jinwoong.colog.problem.domain.repository;

import java.util.Arrays;
import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Class;
import org.springframework.stereotype.Repository;

@Repository
public class ClassRepositoryImpl implements ClassRepository {
    @Override
    public List<Class> findAll() {
        return Arrays.asList(Class.values());
    }
}