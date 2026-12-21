import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

//        String s = "abbaca";
        String s = "azxxzy";

        measure("풀이 1 - removeDuplicates", () -> removeDuplicates(s));
        measure("풀이 2 - removeDuplicates2", () -> removeDuplicates2(s));
    }

    // 풀이 1
    static String removeDuplicates(String s) {

        if (s.isBlank()) {
            return s;
        }

        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            if (!stack.isEmpty() && currentChar == stack.peek()) {
                stack.pop();
            } else {
                stack.push(currentChar);
            }
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.removeLast());
        }
        return result.toString();
    }

    // 풀이 2
    static String removeDuplicates2(String s) {

        if (s.isBlank()) {
            return s;
        }

        StringBuilder response = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            if (!response.isEmpty() && currentChar == response.charAt(response.length() - 1)) {
                response.setLength(response.length() - 1);
            } else {
                response.append(currentChar);
            }
        }
        return response.toString();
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
