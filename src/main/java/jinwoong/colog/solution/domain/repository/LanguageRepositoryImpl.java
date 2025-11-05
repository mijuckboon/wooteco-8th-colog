package jinwoong.colog.solution.domain.repository;

import java.util.Arrays;
import java.util.List;
import jinwoong.colog.solution.domain.aggregate.Language;
import org.springframework.stereotype.Repository;

@Repository
public class LanguageRepositoryImpl implements LanguageRepository {
    @Override
    public List<Language> findAll() {
        return Arrays.asList(Language.values());
    }
}
