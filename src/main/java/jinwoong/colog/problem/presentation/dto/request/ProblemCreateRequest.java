package jinwoong.colog.problem.presentation.dto.request;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProblemCreateRequest {
    private final String title;
    private final String sourceUrl;
    private final Source source;
    private final Difficulty difficulty;
    @Getter(AccessLevel.NONE)
    private final List<String> algorithmTypes;
    @Getter(AccessLevel.NONE)
    private final List<String> categories;
    @Getter(AccessLevel.NONE)
    private final List<String> classes;

    public ProblemEntity toEntity(String contentUrl, String memoUrl, ObjectMapper objectMapper){
        try {
            return ProblemEntity.builder()
                    .title(title)
                    .contentFileUrl(contentUrl)
                    .sourceUrl(sourceUrl)
                    .source(source)
                    .difficulty(difficulty)
                    .algorithmType(objectMapper.writeValueAsString(algorithmTypes))
                    .category(objectMapper.writeValueAsString(categories))
                    .problemClass(objectMapper.writeValueAsString(classes))
                    .memoFileUrl(memoUrl)
                    .status(Status.ACTIVE)
                    .build();
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Json processing error", e);
        }
    }
}
