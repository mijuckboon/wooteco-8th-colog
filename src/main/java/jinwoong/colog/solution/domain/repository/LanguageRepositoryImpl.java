package jinwoong.colog.solution.domain.repository;

import jinwoong.colog.solution.domain.aggregate.Language;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class LanguageRepositoryImpl implements LanguageRepository {
    @Override
    public List<Language> findAll() {
        return Arrays.asList(Language.values());
    }
}
