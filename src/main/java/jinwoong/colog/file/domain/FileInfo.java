package jinwoong.colog.file.domain;

import java.time.LocalDateTime;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FileInfo {
    private final String originalName;
    private final String storedName;
    private final String directory;
    private final String absolutePath;
    private final String downloadUrl;
    private final long size;
    private final String contentType;
    private final LocalDateTime createdAt;
    private final LocalDateTime modifiedAt;

    public String getFileNameWithDir() {
        return "%s/%s".formatted(directory, storedName);
    }
}
