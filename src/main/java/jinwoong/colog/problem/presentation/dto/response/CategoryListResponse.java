package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.problem.domain.aggregate.Category;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CategoryListResponse {
    List<Category> categories;
}
