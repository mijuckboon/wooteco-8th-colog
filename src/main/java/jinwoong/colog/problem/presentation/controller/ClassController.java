package jinwoong.colog.problem.presentation.controller;

import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.problem.presentation.dto.response.CategoryListResponse;
import jinwoong.colog.problem.presentation.dto.response.ClassListResponse;
import jinwoong.colog.problem.service.CategoryService;
import jinwoong.colog.problem.service.ClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/classes")
public class ClassController {

    private final ClassService classService;

    @GetMapping
    public ResponseEntity<ApiResponse<ClassListResponse>> getAllClasses() {
        ClassListResponse response = classService.getAllClasses();

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

}
