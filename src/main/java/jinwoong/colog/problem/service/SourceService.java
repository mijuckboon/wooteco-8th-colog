package jinwoong.colog.problem.service;

import java.util.List;
import jinwoong.colog.problem.domain.aggregate.Source;
import jinwoong.colog.problem.domain.repository.SourceRepository;
import jinwoong.colog.problem.presentation.dto.response.SourceListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SourceService {

    private final SourceRepository sourceRepository;

    public SourceListResponse getAllSources() {
        List<Source> sources = sourceRepository.findAll();

        return SourceListResponse.builder()
                .sources(sources)
                .build();
    }
}
