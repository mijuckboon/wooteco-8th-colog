package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.problem.domain.aggregate.Class;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ClassListResponse {
    List<Class> classes;
}
