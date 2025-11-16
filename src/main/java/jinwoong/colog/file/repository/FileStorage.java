package jinwoong.colog.file.repository;

import jinwoong.colog.file.domain.FileInfo;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorage {
    FileInfo save(MultipartFile file, String directory);
    Resource load(String filePath);
    void delete(String filePath);
}
