package jinwoong.colog.file.presentation;

import jinwoong.colog.file.domain.FileInfo;
import jinwoong.colog.file.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/files")
public class FileController {

    private final FileService fileService;

    /**
     * 파일 업로드
     */
    @PostMapping("/upload")
    public ResponseEntity<FileInfo> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("category") String category
    ) {
        FileInfo info = fileService.upload(file, category);
        return ResponseEntity.ok(info);
    }

    /**
     * 파일 다운로드
     */
    @GetMapping("/download")
    public ResponseEntity<Resource> downloadFile(@RequestParam("path") String path) throws IOException {
        Resource resource = fileService.download(path);
        String fileName = resource.getFilename();
        String downloadFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);

        String contentDisposition = "attachment; filename=\"%s\"".formatted(downloadFileName);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        contentDisposition
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

    /**
     * 파일 삭제
     */
    @DeleteMapping
    public ResponseEntity<Void> deleteFile(@RequestParam("path") String path) {
        fileService.delete(path);
        return ResponseEntity.noContent().build();
    }
}
