package jinwoong.colog.solution.presentation.dto.response;

import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.solution.domain.aggregate.Language;
import jinwoong.colog.solution.infrastructure.jpa.entity.SolutionCodeEntity;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SolutionCodeDTO {
    private final Long id;
    private final Long problemId;
    private final String title;
    private final String codeFileUrl;
    private final Language language;
    private final String sourceUrl;
    private final String memoFileUrl;
    private final Status status;

    public static SolutionCodeDTO from(SolutionCodeEntity entity) {
        return SolutionCodeDTO.builder()
                .id(entity.getId())
                .problemId(entity.getProblem().getId())
                .title(entity.getTitle())
                .codeFileUrl(entity.getCodeFileUrl())
                .language(entity.getLanguage())
                .memoFileUrl(entity.getMemoFileUrl())
                .status(entity.getStatus())
                .build();
    }
}
