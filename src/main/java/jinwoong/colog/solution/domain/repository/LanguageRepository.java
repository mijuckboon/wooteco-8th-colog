package jinwoong.colog.solution.domain.repository;

import jinwoong.colog.api.core.domain.repository.EnumRepository;
import jinwoong.colog.solution.domain.aggregate.Language;

import java.util.List;

public interface LanguageRepository extends EnumRepository<Language> {
    @Override
    List<Language> findAll();
}