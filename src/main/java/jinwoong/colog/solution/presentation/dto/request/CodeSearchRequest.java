package jinwoong.colog.solution.presentation.dto.request;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CodeSearchRequest {
    private final String titleContains;
    private final Long problemId;
    @Getter(AccessLevel.NONE)
    private final List<Language> targetLanguages;
    private final Status status;
    private final Integer page;
    private final Integer size;

    public List<Language> getTargetLanguages() {
        if (targetLanguages == null) {
            return List.of();
        }
        return List.copyOf(targetLanguages);
    }
}
