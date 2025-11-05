package jinwoong.colog.problem.domain.repository;

import java.util.Arrays;
import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Category;
import org.springframework.stereotype.Repository;

@Repository
public class CategoryRepositoryImpl implements CategoryRepository {
    @Override
    public List<Category> findAll() {
        return Arrays.asList(Category.values());
    }
}