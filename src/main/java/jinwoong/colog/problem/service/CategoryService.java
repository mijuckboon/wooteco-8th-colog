package jinwoong.colog.problem.service;

import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Category;
import jinwoong.colog.problem.domain.repository.CategoryRepository;
import jinwoong.colog.problem.presentation.dto.response.CategoryListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryListResponse getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        return CategoryListResponse.builder()
                .categories(categories)
                .build();
    }
}
