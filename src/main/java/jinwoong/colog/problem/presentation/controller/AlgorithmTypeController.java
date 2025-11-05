package jinwoong.colog.problem.presentation.controller;

import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.problem.presentation.dto.response.AlgorithmTypeListResponse;
import jinwoong.colog.problem.service.AlgorithmTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/algorithm-types")
public class AlgorithmTypeController {

    private final AlgorithmTypeService algorithmTypeService;

    @GetMapping
    public ResponseEntity<ApiResponse<AlgorithmTypeListResponse>> getAllAlgorithmTypes() {
        AlgorithmTypeListResponse response = algorithmTypeService.getAllAlgorithmTypes();

        return ResponseEntity.ok(
          ApiResponse.success(response)
        );
    }

}
