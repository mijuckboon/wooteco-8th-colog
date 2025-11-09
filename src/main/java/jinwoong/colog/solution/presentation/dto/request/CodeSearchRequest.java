package jinwoong.colog.solution.presentation.dto.request;

import java.util.List;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeSearchRequest {
    private Long problemId;
    private List<Language> targetLanguages;
    private Status status;
}
