package jinwoong.colog.problem.infrastructure.jpa.repository;

import jinwoong.colog.problem.infrastructure.jpa.entity.ProblemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaProblemRepository extends JpaRepository<ProblemEntity, Long>, JpaProblemRepositoryCustom {
}
