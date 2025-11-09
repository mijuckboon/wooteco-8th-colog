package jinwoong.colog.problem.infrastructure.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jinwoong.colog.api.core.domain.BaseEntity;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.aggregate.Source;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "problem")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProblemEntity extends BaseEntity {
    private String title;
    private String contentFileUrl;
    private String sourceUrl;

    @Enumerated(EnumType.STRING)
    private Source source;

    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;

    @Column(columnDefinition = "json")
    private String algorithmType;

    @Column(columnDefinition = "json")
    private String category;

    @Column(name = "class", columnDefinition = "json")
    private String problemClass;

    private String memoFileUrl;

    @Enumerated(EnumType.STRING)
    private Status status;

    public void update(String title, String sourceUrl, Source source, Difficulty difficulty, String algorithmType, String category, String problemClass) {
        this.title = title;
        this.sourceUrl = sourceUrl;
        this.source = source;
        this.difficulty = difficulty;
        this.algorithmType = algorithmType;
        this.category = category;
        this.problemClass = problemClass;
    }

    public void updateContentFileUrl(String contentFileUrl) {
        this.contentFileUrl = contentFileUrl;
    }

    public void updateMemoFileUrl(String memoFileUrl) {
        this.memoFileUrl = memoFileUrl;
    }

    public void changeStatus(Status status) {
        this.status = status;
    }
}
