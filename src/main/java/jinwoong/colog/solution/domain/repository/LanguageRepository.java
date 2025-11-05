package jinwoong.colog.solution.domain.repository;

import java.util.List;
import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.solution.domain.aggregate.Language;

public interface LanguageRepository extends EnumRepository<Language> {
    @Override
    List<Language> findAll();
}