package jinwoong.colog.api.core.domain.repository;

import java.util.List;

public interface EnumRepository<T extends Enum<T>> {
    List<T> findAll();
}
