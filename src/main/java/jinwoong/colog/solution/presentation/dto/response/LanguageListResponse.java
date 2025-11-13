package jinwoong.colog.solution.presentation.dto.response;

import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
public class LanguageListResponse {
    @Getter(AccessLevel.NONE)
    private final List<Language> languages;

    public List<Language> getLanguages() {
        return List.copyOf(languages);
    }
}
