package jinwoong.colog.file.service;

import jinwoong.colog.file.domain.FileInfo;
import jinwoong.colog.file.repository.FileStorage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Service
@RequiredArgsConstructor
public class FileService {

    private final FileStorage fileStorage;

    public FileInfo upload(MultipartFile file, String category) {
        return fileStorage.save(file, category);
    }

    public Resource download(String path) {
        return fileStorage.load(path);
    }

    public void delete(String path) {
        fileStorage.delete(path);
    }

    public String saveOrReplaceFile(MultipartFile file, String title, String oldUrl, String pathFormat) {
        if (oldUrl != null && !oldUrl.isBlank()) {
            try {
                fileStorage.delete(oldUrl);
            } catch (RuntimeException e) {
                log.error("기존 파일 삭제 실패: {}", oldUrl, e);
            }
        }

        if (file == null || file.isEmpty()) {
            return null;
        }

        FileInfo newFile = fileStorage.save(file, pathFormat.formatted(title));
        return newFile.getRelativePath();
    }

    public String saveOrReplaceFile(MultipartFile file, String title, String oldUrl, boolean isUpdated, String pathFormat) {
        if (!isUpdated) {
            return oldUrl;
        }

        return saveOrReplaceFile(file, title, oldUrl, pathFormat);
    }
}
