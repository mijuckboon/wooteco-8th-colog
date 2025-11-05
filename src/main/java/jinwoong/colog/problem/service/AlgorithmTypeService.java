package jinwoong.colog.problem.service;

import jinwoong.colog.problem.domain.repository.AlgorithmTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlgorithmTypeService {

    private final AlgorithmTypeRepository algorithmTypeRepository;

}
