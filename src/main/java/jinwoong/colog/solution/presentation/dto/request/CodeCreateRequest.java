package jinwoong.colog.solution.presentation.dto.request;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.solution.domain.aggregate.Language;
import jinwoong.colog.solution.infrastructure.jpa.entity.SolutionCodeEntity;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CodeCreateRequest {
    private final Long problemId;
    private final String title;
    private final Language language;

    public SolutionCodeEntity toEntity(String codeFileUrl, String memoUrl, ProblemEntity problem) {
        return SolutionCodeEntity.builder()
                .title(title)
                .problem(problem)
                .language(language)
                .codeFileUrl(codeFileUrl)
                .memoFileUrl(memoUrl)
                .status(Status.ACTIVE)
                .build();
    }
}
