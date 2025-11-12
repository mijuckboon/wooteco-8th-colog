package jinwoong.colog.solution.presentation.controller;

import jinwoong.colog.api.ApiResponse;
import jinwoong.colog.solution.presentation.dto.request.CodeCreateRequest;
import jinwoong.colog.solution.presentation.dto.request.CodeSearchRequest;
import jinwoong.colog.solution.presentation.dto.request.CodeStatusChangeRequest;
import jinwoong.colog.solution.presentation.dto.request.CodeUpdateRequest;
import jinwoong.colog.solution.presentation.dto.response.CodeCommandResponse;
import jinwoong.colog.solution.presentation.dto.response.CodeDeleteResponse;
import jinwoong.colog.solution.presentation.dto.response.CodeListResponse;
import jinwoong.colog.solution.presentation.dto.response.CodeStatusChangeResponse;
import jinwoong.colog.solution.service.SolutionCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/solution-codes")
public class SolutionCodeController {
    private final SolutionCodeService solutionCodeService;

    @PostMapping
    public ResponseEntity<ApiResponse<CodeCommandResponse>> createCode(
            @RequestPart("request") CodeCreateRequest request,
            @RequestPart(value = "codeFile", required = false) MultipartFile codeFile,
            @RequestPart(value = "memoFile", required = false) MultipartFile memoFile
    ) {
        CodeCommandResponse response = solutionCodeService.createCode(request, codeFile, memoFile);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.success(response)
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<CodeListResponse>> getCodes(
            @ModelAttribute CodeSearchRequest request
    ) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        solutionCodeService.searchCodes(request)
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CodeCommandResponse>> updateCode(
            @PathVariable Long id,
            @RequestPart("request") CodeUpdateRequest request,
            @RequestPart(value = "codeFile", required = false) MultipartFile codeFile,
            @RequestPart(value = "memoFile", required = false) MultipartFile memoFile
    ) {
        CodeCommandResponse response = solutionCodeService.updateCode(id, request, codeFile, memoFile);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @PatchMapping("/hide")
    public ResponseEntity<ApiResponse<CodeStatusChangeResponse>> hideProblems(
            @RequestBody CodeStatusChangeRequest request
    ) {
        CodeStatusChangeResponse response = solutionCodeService.hide(request);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @PatchMapping("/activate")
    public ResponseEntity<ApiResponse<CodeStatusChangeResponse>> activateProblems(
            @RequestBody CodeStatusChangeRequest request
    ) {
        CodeStatusChangeResponse response = solutionCodeService.activate(request);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @PatchMapping("/status")
    public ResponseEntity<ApiResponse<CodeStatusChangeResponse>> changeStatus(
            @RequestBody CodeStatusChangeRequest request
    ) {
        CodeStatusChangeResponse response = solutionCodeService.changeStatus(request);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

    @DeleteMapping("/{ids}")
    public ResponseEntity<ApiResponse<CodeDeleteResponse>> deleteCodes(
            @PathVariable List<Long> ids
    ) {
        CodeDeleteResponse response = solutionCodeService.deleteCodes(ids);

        return ResponseEntity.ok(
                ApiResponse.success(response)
        );
    }

}
