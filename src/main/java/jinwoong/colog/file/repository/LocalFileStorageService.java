package jinwoong.colog.file.repository;

import jinwoong.colog.file.domain.FileInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.Objects;

@Slf4j
@Service
public class LocalFileStorageService implements FileStorage {

    private final Path rootPath;

    public LocalFileStorageService(
            @Value("${storage.local.base-path}") String basePath
    ) {
        this.rootPath = Paths.get(basePath).toAbsolutePath().normalize();
        initializeRootDirectory();
    }

    private void initializeRootDirectory() {
        try {
            Files.createDirectories(rootPath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize storage directory", e);
        }
    }

    @Override
    public FileInfo save(MultipartFile file, String directory) {
        try {
            Path destination = resolveDestinationPath(file, directory);
            copyFileToDestination(file, destination);

            return buildFileInfo(file, destination, directory);
        } catch (IOException e) {
            throw new RuntimeException("File save failed", e);
        }
    }

    @Override
    public Resource load(String relativePath) {
        try {
            Resource resource = new UrlResource(rootPath.resolve(relativePath).toUri());
            validateReadableResource(resource, relativePath);
            return resource;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid path: " + relativePath, e);
        }
    }

    @Override
    public void delete(String relativePath) {
        try {
            if (relativePath == null || relativePath.isBlank()) {
                return;
            }
            Files.deleteIfExists(rootPath.resolve(relativePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file", e);
        }
    }

    private Path resolveDestinationPath(MultipartFile file, String directory) throws IOException {
        Path targetDir = rootPath.resolve(directory);
        Files.createDirectories(targetDir);

        return targetDir.resolve(Objects.requireNonNull(file.getOriginalFilename()));
    }

    private void copyFileToDestination(MultipartFile file, Path destination) throws IOException {
        Files.copy(
                file.getInputStream(),
                destination,
                StandardCopyOption.REPLACE_EXISTING
        );
    }

    private FileInfo buildFileInfo(MultipartFile file, Path destination, String directory) {
        return FileInfo.builder()
                .originalName(file.getOriginalFilename())
                .storedName(destination.getFileName().toString())
                .directory(directory)
                .relativePath(
                        rootPath.relativize(destination).toString()
                )
                .downloadUrl("/files/download?key=%s".formatted(
                        rootPath.relativize(destination).toString()
                ))
                .size(file.getSize())
                .contentType(file.getContentType())
                .createdAt(LocalDateTime.now())
                .modifiedAt(LocalDateTime.now())
                .build();
    }

    /** 리소스 유효성 검사 */
    private void validateReadableResource(Resource resource, String filePath) {
        if (!resource.exists() || !resource.isReadable()) {
            throw new RuntimeException("File not found or unreadable: %s".formatted(filePath));
        }
    }

}
