package jinwoong.colog.file.service;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class FilePathResolver {

    public String resolveFileName(String originalFilename) {
        String uuid = UUID.randomUUID().toString().substring(0, 8);
        return "%s_%s".formatted(uuid, originalFilename);
    }

    public String resolveSubDir(String category) {
        String date = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
        return "%s/%s".formatted(category, date);
    }
}
