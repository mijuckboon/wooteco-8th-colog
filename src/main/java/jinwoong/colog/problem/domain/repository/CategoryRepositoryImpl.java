package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.problem.domain.aggregate.Category;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class CategoryRepositoryImpl implements CategoryRepository {
    @Override
    public List<Category> findAll() {
        return Arrays.asList(Category.values());
    }
}