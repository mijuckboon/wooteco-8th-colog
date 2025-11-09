package jinwoong.colog.file.service;

import jinwoong.colog.file.domain.FileInfo;
import jinwoong.colog.file.repository.FileStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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
}
