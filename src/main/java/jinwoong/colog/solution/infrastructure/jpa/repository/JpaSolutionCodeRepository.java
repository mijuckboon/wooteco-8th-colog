package jinwoong.colog.solution.infrastructure.jpa.repository;

import jinwoong.colog.solution.infrastructure.jpa.entity.SolutionCodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaSolutionCodeRepository extends JpaRepository<SolutionCodeEntity, Long>, JpaSolutionCodeRepositoryCustom {
}
