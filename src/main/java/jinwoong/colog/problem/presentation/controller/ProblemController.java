package jinwoong.colog.problem.presentation.controller;

import java.util.List;
import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.problem.presentation.dto.request.ProblemCreateRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemSearchRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemStatusChangeRequest;
import jinwoong.colog.problem.presentation.dto.request.ProblemUpdateRequest;
import jinwoong.colog.problem.presentation.dto.response.ProblemCommandResponse;
import jinwoong.colog.problem.presentation.dto.response.ProblemDeleteResponse;
import jinwoong.colog.problem.presentation.dto.response.ProblemListResponse;
import jinwoong.colog.problem.presentation.dto.response.ProblemStatusChangeResponse;
import jinwoong.colog.problem.service.ProblemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/problems")
public class ProblemController {

    private final ProblemService problemService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProblemCommandResponse>> createProblem(
            @RequestPart("request") ProblemCreateRequest request,
            @RequestPart(value = "contentFile", required = false) MultipartFile contentFile,
            @RequestPart(value = "memoFile", required = false) MultipartFile memoFile
    ) {
        ProblemCommandResponse response = problemService.createProblem(request, contentFile, memoFile);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(response)
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<ProblemListResponse>> getProblems(
            @ModelAttribute ProblemSearchRequest request
    ) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        problemService.searchProblems(request)
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProblemCommandResponse>> updateProblem(
            @PathVariable Long id,
            @RequestPart("request") ProblemUpdateRequest request,
            @RequestPart(value = "contentFile", required = false) MultipartFile contentFile,
            @RequestPart(value = "memoFile", required = false) MultipartFile memoFile
            ) {
        ProblemCommandResponse response = problemService.updateProblem(id, request, contentFile, memoFile);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @PatchMapping("/hide")
    public ResponseEntity<ApiResponse<ProblemStatusChangeResponse>> hideProblems(
            @RequestBody ProblemStatusChangeRequest request
    ) {
        ProblemStatusChangeResponse response = problemService.hide(request);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @PatchMapping("/activate")
    public ResponseEntity<ApiResponse<ProblemStatusChangeResponse>> activateProblems(
            @RequestBody ProblemStatusChangeRequest request
    ) {
        ProblemStatusChangeResponse response = problemService.activate(request);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @PatchMapping("/status")
    public ResponseEntity<ApiResponse<ProblemStatusChangeResponse>> changeStatus(
            @RequestBody ProblemStatusChangeRequest request
    ) {
        ProblemStatusChangeResponse response = problemService.changeStatus(request);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @DeleteMapping("/{ids}")
    public ResponseEntity<ApiResponse<ProblemDeleteResponse>> deleteProblems(
            @PathVariable List<Long> ids
    ) {
        ProblemDeleteResponse response = problemService.deleteProblems(ids);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

}
