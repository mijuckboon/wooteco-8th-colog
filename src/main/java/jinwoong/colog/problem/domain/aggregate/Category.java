package jinwoong.colog.problem.domain.aggregate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Category {
    NONE(null, "없음", null, Source.NONE),

    STEP1(1, "[BOJ] step01", "백준 단계별로 풀어보기 1", Source.BOJ),
    STEP2(2, "[BOJ] step02", "백준 단계별로 풀어보기 2", Source.BOJ),
    STEP3(3, "[BOJ] step03", "백준 단계별로 풀어보기 3", Source.BOJ),
    STEP4(4, "[BOJ] step04","백준 단계별로 풀어보기 4", Source.BOJ),
    STEP5(5, "[BOJ] step05", "백준 단계별로 풀어보기 5", Source.BOJ),
    STEP6(6, "[BOJ] step06", "백준 단계별로 풀어보기 6", Source.BOJ)
    ;

    private final Integer number;
    private final String name;
    private final String description;
    private final Source source;
}
