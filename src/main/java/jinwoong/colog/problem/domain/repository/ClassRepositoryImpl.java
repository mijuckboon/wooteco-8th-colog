package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.problem.domain.aggregate.Class;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClassRepositoryImpl implements ClassRepository {
    @Override
    public List<Class> findAll() {
        return List.of(Class.values());
    }
}