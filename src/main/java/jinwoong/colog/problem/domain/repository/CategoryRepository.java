package jinwoong.colog.problem.domain.repository;

import java.util.List;
import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Category;

public interface CategoryRepository extends EnumRepository<Category> {
    @Override
    List<Category> findAll();
}