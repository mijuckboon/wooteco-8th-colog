package jinwoong.colog.problem.domain.repository;

import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.problem.domain.aggregate.Category;

import java.util.List;

public interface CategoryRepository extends EnumRepository<Category> {
    @Override
    List<Category> findAll();
}