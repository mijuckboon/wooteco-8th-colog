package jinwoong.colog.problem.presentation.controller;

import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.problem.presentation.dto.response.DifficultyListResponse;
import jinwoong.colog.problem.presentation.dto.response.SourceListResponse;
import jinwoong.colog.problem.service.SourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sources")
public class SourceController {

    private final SourceService sourceService;

    @GetMapping
    public ResponseEntity<ApiResponse<SourceListResponse>> getAllSourCes() {
        SourceListResponse response = sourceService.getAllSources();

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

}
