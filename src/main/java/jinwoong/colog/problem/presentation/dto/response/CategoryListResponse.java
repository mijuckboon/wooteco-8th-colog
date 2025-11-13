package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.problem.domain.aggregate.Category;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class CategoryListResponse {
    @Getter(AccessLevel.NONE)
    private final List<Category> categories;

    public List<Category> getCategories() {
        return List.copyOf(categories);
    }
}
