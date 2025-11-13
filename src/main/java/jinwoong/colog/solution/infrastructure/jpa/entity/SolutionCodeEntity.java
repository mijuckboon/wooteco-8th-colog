package jinwoong.colog.solution.infrastructure.jpa.entity;

import jakarta.persistence.*;
import jinwoong.colog.api.core.domain.BaseEntity;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "solution_code")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolutionCodeEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private ProblemEntity problem;

    private String title;

    private String codeFileUrl;

    @Enumerated(EnumType.STRING)
    private Language language;

    private String memoFileUrl;

    @Enumerated(EnumType.STRING)
    private Status status;

    public void update(String title, Language language) {
        this.title = title;
        this.language = language;
    }

    public void updateCodeFileUrl(String codeFileUrl) {
        this.codeFileUrl = codeFileUrl;
    }

    public void updateMemoFileUrl(String memoFileUrl) {
        this.memoFileUrl = memoFileUrl;
    }

    public void changeStatus(Status status) {
        this.status = status;
    }

    public Long getProblemId() {
        return problem.getId();
    }

    public String getProblemTitle() {
        return problem.getTitle();
    }
}
