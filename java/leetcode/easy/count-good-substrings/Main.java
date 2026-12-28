import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.function.Supplier;

public class Main {
    static void main() {
        String s = "aababcabc";

        measure("풀이 1 - HashSet으로 중복 검사", () -> countGoodSubstrings(s));
        measure("풀이 2 - 세 문자 직접 비교", () -> countGoodSubstrings2(s));
    }

    static int countGoodSubstrings(String s) {

        int fixedCount = 3;
        int result = 0;

        for (int i = 0; i <= s.length() - fixedCount; i++) {
            HashSet<Character> hashSet = new HashSet<>();
            hashSet.add(s.charAt(i));
            hashSet.add(s.charAt(i + 1));
            hashSet.add(s.charAt(i + 2));

            if (hashSet.size() == fixedCount) {
                result++;
            }
        }
        return result;
    }

    static int countGoodSubstrings2(String s) {

        int fixedCount = 3;
        int result = 0;

        for (int i = 0; i <= s.length() - fixedCount; i++) {
            char first = s.charAt(i);
            char second = s.charAt(i + 1);
            char third = s.charAt(i + 2);

            if (first != second && first != third && second != third) {
                result++;
            }
        }

        return result;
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
