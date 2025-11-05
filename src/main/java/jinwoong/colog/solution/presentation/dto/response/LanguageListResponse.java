package jinwoong.colog.solution.presentation.dto.response;

import java.util.List;
import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LanguageListResponse {
    List<Language> languages;
}
