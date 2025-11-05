package jinwoong.colog.problem.domain.aggregate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Source {
    NONE("없음", "None", null),

    BOJ("백준", "BOJ (Baekjoon Online Judge)", "https://www.acmicpc.net"),
    PROGRAMMERS("프로그래머스", "Programmers", "https://programmers.co.kr");

    private final String name;
    private final String engName;
    private final String description;
}
