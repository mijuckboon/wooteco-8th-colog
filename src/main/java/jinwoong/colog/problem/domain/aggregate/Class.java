package jinwoong.colog.problem.domain.aggregate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Class {
    NONE(null, "없음", Source.NONE),

    CLASS1(1, "[solved.ac] 클래스 01", Source.BOJ),
    CLASS2(2, "[solved.ac] 클래스 02", Source.BOJ),
    CLASS3(3, "[solved.ac] 클래스 03", Source.BOJ),
    CLASS4(4, "[solved.ac] 클래스 04", Source.BOJ),
    CLASS5(5, "[solved.ac] 클래스 05", Source.BOJ),
    CLASS6(6, "[solved.ac] 클래스 06", Source.BOJ),
    CLASS7(7, "[solved.ac] 클래스 07", Source.BOJ),
    CLASS8(8, "[solved.ac] 클래스 08", Source.BOJ),
    CLASS9(9, "[solved.ac] 클래스 09", Source.BOJ),
    CLASS10(10, "[solved.ac] 클래스 10", Source.BOJ)
    ;

    private final Integer number;
    private final String description;
    private final Source source;
}
