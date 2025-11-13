package jinwoong.colog.problem.service;

import jinwoong.colog.problem.domain.aggregate.Category;
import jinwoong.colog.problem.domain.repository.CategoryRepository;
import jinwoong.colog.problem.presentation.dto.response.CategoryListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryListResponse getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        return CategoryListResponse.builder()
                .categories(List.copyOf(categories))
                .build();
    }
}
