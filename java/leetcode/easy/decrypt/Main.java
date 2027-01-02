import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.function.Supplier;

public class Main {
    static void main() {
        int[] code = {5, 7, 1, 4};
        int k = 3;

        measure("풀이 1 - 완전 탐색", () -> decrypt(code, k));
        measure("풀이 2 - 슬라이딩 윈도우", () -> decrypt2(code, k));
    }

    static int[] decrypt(int[] code, int k) {
        int[] result = new int[code.length];
        if (k == 0) {
            return result;
        }

        // 양수면 오른쪽으로, 음수면 왼쪽으로 이동한다.
        int direction = k > 0 ? 1 : -1;
        int distance = Math.abs(k);

        // i는 결과를 저장할 위치다.
        for (int i = 0; i < code.length; i++) {
            int sum = 0;
            for (int step = 1; step <= distance; step++) {
                int nextIndex = i + direction * step;
                // Java의 %는 nextIndex가 음수일 때 음수 나머지를 반환할 수 있다.
                // 길이가 4일 때 -1 % 4는 -1이고, floorMod(-1, 4)는 마지막 인덱스 3을 반환한다.
                int wrappedIndex = Math.floorMod(nextIndex, code.length);
                sum += code[wrappedIndex];
            }
            result[i] = sum;
        }

        return result;
    }

    static int[] decrypt2(int[] code, int k) {
        int length = code.length;
        int[] result = new int[length];
        if (k == 0) {
            return result;
        }

        int windowSize = Math.abs(k);
        // 0번 위치에서 k가 양수면 [1, k], 음수면 [k, -1] 구간을 더한다.
        int windowStart = k > 0 ? 1 : k;
        int sum = 0;
        for (int offset = 0; offset < windowSize; offset++) {
            int index = Math.floorMod(windowStart + offset, length);
            sum += code[index];
        }
        result[0] = sum;

        // 결과를 저장할 위치 i가 오른쪽으로 이동할 때 이웃 구간도 한 칸 이동한다.
        for (int i = 1; i < length; i++) {
            int leavingIndex = Math.floorMod(windowStart, length);
            int enteringIndex = Math.floorMod(windowStart + windowSize, length);
            sum -= code[leavingIndex];
            sum += code[enteringIndex];
            windowStart++;
            result[i] = sum;
        }
        return result;
    }

    static <T> void measure(String name, Supplier<T> task) {
        LocalDateTime startedAt = LocalDateTime.now();

        long start = System.nanoTime();
        T result = task.get();
        long elapsedNanos = System.nanoTime() - start;

        LocalDateTime finishedAt = LocalDateTime.now();
        Object printableResult = result instanceof int[] values ? Arrays.toString(values) : result;

        System.out.printf(
                "[%s] 결과 %s%n시작 %s%n종료 %s%n소요 %.3f ms%n%n",
                name, printableResult, startedAt, finishedAt, elapsedNanos / 1_000_000.0
        );
    }
}
