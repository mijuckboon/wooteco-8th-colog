package jinwoong.colog.solution.presentation.controller;

import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.problem.presentation.dto.response.SourceListResponse;
import jinwoong.colog.solution.presentation.dto.response.LanguageListResponse;
import jinwoong.colog.solution.service.LanguageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/languages")
public class LanguageController {

    private final LanguageService languageService;

    @GetMapping
    public ResponseEntity<ApiResponse<LanguageListResponse>> getAllLanguages() {
        LanguageListResponse response = languageService.getAllLanguages();

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

}
