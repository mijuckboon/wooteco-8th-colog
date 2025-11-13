package jinwoong.colog.solution.service;

import jinwoong.colog.solution.domain.aggregate.Language;
import jinwoong.colog.solution.domain.repository.LanguageRepository;
import jinwoong.colog.solution.presentation.dto.response.LanguageListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LanguageService {

    private final LanguageRepository languageRepository;

    public LanguageListResponse getAllLanguages() {
        List<Language> languages = languageRepository.findAll();

        return LanguageListResponse.builder()
                .languages(List.copyOf(languages))
                .build();
    }
}
