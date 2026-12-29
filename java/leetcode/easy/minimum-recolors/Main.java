import java.time.LocalDateTime;
import java.util.function.Supplier;

public class Main {
    static void main() {
        String blocks = "WBBWWBBWBW";
        int k = 7;
        measure("풀이 1 - 완전 탐색", () -> minimumRecolors(blocks, k));
        measure("풀이 2 - 슬라이딩 윈도우", () -> minimumRecolors2(blocks, k));
    }

    static int minimumRecolors(String blocks, int k) {

        if (k <= 0 || blocks.length() < k) {
            throw new IllegalStateException("잘못된 파라미터 값입니다.");
        }

        int minCount = 0;
        for (int i = 0; i <= blocks.length() - k; i++) {

            int tempCount = 0;
            for (int j = 0; j < k; j++) {

                if ('W' == blocks.charAt(i + j)) {
                    tempCount++;
                }
            }

            if (i == 0) {
                minCount = tempCount;
                continue;
            }
            minCount = Math.min(minCount, tempCount);
        }
        return minCount;
    }

    // 풀이 2 - 슬라이딩 윈도우
    static int minimumRecolors2(String blocks, int k) {
        if (k <= 0 || blocks.length() < k) {
            throw new IllegalStateException("잘못된 파라미터 값입니다.");
        }

        // 첫 구간은 인덱스 0부터 k - 1까지다.
        int whiteCount = 0;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                whiteCount++;
            }
        }
        int minCount = whiteCount;

        // right는 새로 들어오는 블록의 인덱스다.
        for (int right = k; right < blocks.length(); right++) {
            // 이전 구간의 맨 왼쪽 블록이 W라면 개수에서 뺀다.
            if (blocks.charAt(right - k) == 'W') {
                whiteCount--;
            }
            // 새로 들어오는 블록이 W라면 개수에 더한다.
            if (blocks.charAt(right) == 'W') {
                whiteCount++;
            }
            minCount = Math.min(minCount, whiteCount);
        }
        return minCount;
    }

    static <T> void measure(String name, Supplier<T> task) {
        LocalDateTime startedAt = LocalDateTime.now();

        long start = System.nanoTime();
        T result = task.get();
        long elapsedNanos = System.nanoTime() - start;

        LocalDateTime finishedAt = LocalDateTime.now();

        System.out.printf(
                "[%s] 결과 %s%n시작 %s%n종료 %s%n소요 %.3f ms%n%n",
                name, result, startedAt, finishedAt, elapsedNanos / 1_000_000.0
        );
    }
}
