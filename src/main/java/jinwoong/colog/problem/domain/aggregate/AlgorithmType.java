package jinwoong.colog.problem.domain.aggregate;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AlgorithmType {
    NONE("없음", "None", null, Source.NONE),

    BFS("너비 우선 탐색", "BFS", "Breadth First Search", Source.NONE),
    DFS("깊이 우선 탐색", "DFS", "Depth First Search", Source.NONE),
    DP("동적 계획법", "DP", "Dynamic Programming", Source.NONE),
    GREEDY("탐욕 알고리즘", "Greedy", "Greedy", Source.NONE),
    GRAPH("그래프", "Graph", "Graph", Source.NONE),
    IMPLEMENTATION("구현", "Implementation", "Implementation", Source.NONE),
    SORT("정렬", "Sort", "Sort", Source.NONE),
    BINARY_SEARCH("이분 탐색", "Binary Search", null, Source.NONE),
    BACKTRACKING("백트래킹", "Backtracking", null, Source.NONE),
    ;

    private final String name;
    private final String engName;
    private final String description;
    private final Source source;
}
