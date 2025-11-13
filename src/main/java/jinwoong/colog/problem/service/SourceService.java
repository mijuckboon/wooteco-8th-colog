package jinwoong.colog.problem.service;

import jinwoong.colog.problem.domain.aggregate.Source;
import jinwoong.colog.problem.domain.repository.SourceRepository;
import jinwoong.colog.problem.presentation.dto.response.SourceListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SourceService {

    private final SourceRepository sourceRepository;

    public SourceListResponse getAllSources() {
        List<Source> sources = sourceRepository.findAll();

        return SourceListResponse.builder()
                .sources(List.copyOf(sources))
                .build();
    }
}
