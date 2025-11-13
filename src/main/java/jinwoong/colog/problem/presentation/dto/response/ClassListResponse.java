package jinwoong.colog.problem.presentation.dto.response;

import jinwoong.colog.problem.domain.aggregate.Class;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class ClassListResponse {
    @Getter(AccessLevel.NONE)
    private final List<Class> classes;

    public List<Class> getClasses() {
        return List.copyOf(classes);
    }
}
