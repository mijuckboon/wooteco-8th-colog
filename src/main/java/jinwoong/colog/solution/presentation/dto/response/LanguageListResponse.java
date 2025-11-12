package jinwoong.colog.solution.presentation.dto.response;

import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class LanguageListResponse {
    List<Language> languages;
}
