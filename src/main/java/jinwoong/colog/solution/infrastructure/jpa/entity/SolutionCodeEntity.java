package jinwoong.colog.solution.infrastructure.jpa.entity;

import jakarta.persistence.*;
import jinwoong.colog.api.core.domain.BaseEntity;
import jinwoong.colog.api.core.domain.Status;
import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import jinwoong.colog.solution.domain.aggregate.Language;
import lombok.*;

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
}
