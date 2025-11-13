package jinwoong.colog.problem.service;

import jinwoong.colog.problem.domain.aggregate.Difficulty;
import jinwoong.colog.problem.domain.repository.DifficultyRepository;
import jinwoong.colog.problem.presentation.dto.response.DifficultyListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DifficultyService {

    private final DifficultyRepository difficultyRepository;

    public DifficultyListResponse getAllDifficulties() {
        List<Difficulty> difficulties = difficultyRepository.findAll();

        return DifficultyListResponse.builder()
                .difficulties(List.copyOf(difficulties))
                .build();
    }
}
