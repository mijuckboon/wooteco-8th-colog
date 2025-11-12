package jinwoong.colog.solution.presentation.dto.request;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CodeSearchRequest {
    private String titleContains;
    private Long problemId;
    private List<Language> targetLanguages;
    private Status status;
}
