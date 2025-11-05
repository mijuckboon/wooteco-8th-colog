package jinwoong.colog.problem.presentation.dto.response;

import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Class;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ClassListResponse {
    List<Class> classes;
}
