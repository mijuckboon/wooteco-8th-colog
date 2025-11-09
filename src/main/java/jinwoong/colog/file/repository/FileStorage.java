package jinwoong.colog.file.repository;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;
import jinwoong.colog.file.domain.FileInfo;

public interface FileStorage {
    FileInfo save(MultipartFile file, String subDir);
    Resource load(String filePath);
    void delete(String filePath);
}
