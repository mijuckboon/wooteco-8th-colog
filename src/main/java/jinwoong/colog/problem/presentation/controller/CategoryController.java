package jinwoong.colog.problem.presentation.controller;

import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.problem.presentation.dto.response.AlgorithmTypeListResponse;
import jinwoong.colog.problem.presentation.dto.response.CategoryListResponse;
import jinwoong.colog.problem.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse<CategoryListResponse>> getAllCategories() {
        CategoryListResponse response = categoryService.getAllCategories();

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }
}
