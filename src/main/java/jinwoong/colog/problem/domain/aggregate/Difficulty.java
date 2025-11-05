package jinwoong.colog.problem.domain.aggregate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Difficulty {
    NONE(null, "없음", Source.NONE),

    BRONZE(1, "[백준] 브론즈", Source.BOJ),
    SILVER(2, "[백준] 실버", Source.BOJ),
    GOLD(3, "[백준] 골드", Source.BOJ),
    PLATINUM(4, "[백준] 플래티넘", Source.BOJ),
    DIAMOND(5, "[백준] 다이아", Source.BOJ),
    RUBY(6, "[백준] 루비", Source.BOJ),

    LEVEL1(1, "[프로그래머스] 레벨 1", Source.PROGRAMMERS),
    LEVEL2(2, "[프로그래머스] 레벨 2", Source.PROGRAMMERS),
    LEVEL3(3, "[프로그래머스] 레벨 3", Source.PROGRAMMERS),
    LEVEL4(4, "[프로그래머스] 레벨 4", Source.PROGRAMMERS),
    LEVEL5(5, "[프로그래머스] 레벨 5", Source.PROGRAMMERS);

    private final Integer number;
    private final String description;
    private final Source source;
}

