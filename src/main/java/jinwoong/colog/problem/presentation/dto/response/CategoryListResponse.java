package jinwoong.colog.problem.presentation.dto.response;

import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Category;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CategoryListResponse {
    List<Category> categories;
}
