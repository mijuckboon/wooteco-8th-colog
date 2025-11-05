package jinwoong.colog.solution.domain.aggregate;

import jinwoong.colog.problem.domain.aggregate.Source;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Language {
    NONE("없음", null, null),

    JAVA17("Java 17", "Java", "17"),
    PYTHON3("Python 3", "Python", "3.10"),
    ORACLE("Oracle", "Oracle", null),
    MYSQL("MySQL", "MySQL", null),
    ;

    private final String name;
    private final String languageGroup;
    private final String version;
}
