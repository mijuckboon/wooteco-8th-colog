package jinwoong.colog.problem.presentation.controller;

import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.problem.presentation.dto.response.ClassListResponse;
import jinwoong.colog.problem.presentation.dto.response.DifficultyListResponse;
import jinwoong.colog.problem.service.DifficultyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/difficulties")
public class DifficultyController {

    private final DifficultyService difficultyService;

    @GetMapping
    public ResponseEntity<ApiResponse<DifficultyListResponse>> getAllDifficulties() {
        DifficultyListResponse response = difficultyService.getAllDifficulties();

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

}
