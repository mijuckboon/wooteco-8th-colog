package jinwoong.colog.problem.service;

import jinwoong.colog.problem.domain.aggregate.AlgorithmType;
import jinwoong.colog.problem.domain.repository.AlgorithmTypeRepository;
import jinwoong.colog.problem.presentation.dto.response.AlgorithmTypeListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlgorithmTypeService {
    private final AlgorithmTypeRepository algorithmTypeRepository;

    public AlgorithmTypeListResponse getAllAlgorithmTypes() {
        List<AlgorithmType> algorithmTypes = algorithmTypeRepository.findAll();

        return AlgorithmTypeListResponse.builder()
                .algorithmTypes(List.copyOf(algorithmTypes))
                .build();
    }
}
