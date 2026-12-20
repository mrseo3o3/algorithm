import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.function.BooleanSupplier;

public class Main {
    public static void main(String[] args) {

//        String input = "(())";
//        String input = "()[]{((}";
        String input = ")(";

        measure("풀이 1 - isValid", () -> isValid(input));
        measure("풀이 2 - isValid2", () -> isValid2(input));
    }

    // 풀이 1
    static boolean isValid(String s) {

        if (!((s.length() % 2) == 0)) {
            return false;
        }

        // 스택 용도로 사용할 때 ArrayDeque는 Stack보다 빠를 수 있음
        // ArrayDeque는 스레드 안전성이 보장되지 않으므로, 메서드 호출마다 새로 생성해 그 호출 안에서만 사용
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {

            if (
                    s.charAt(i) == '('
                        || s.charAt(i) == '{'
                        || s.charAt(i) == '['
            ) {
                stack.push(s.charAt(i));
                continue;
            }

            char close = s.charAt(i);

            if (stack.isEmpty()) {
                return false;
            }
            char open = stack.pop();

            if (
                    !(open == '(' && close == ')'
                        || open == '{' && close == '}'
                        || open == '[' && close == ']')
            ) {

                return false;
            }
        }

        return stack.isEmpty();
    }

    // 풀이 2
    static boolean isValid2(String s) {

        if (!((s.length() % 2) == 0)) {
            return false;
        }

        // 스택 용도로 사용할 때 ArrayDeque는 Stack보다 빠를 수 있음
        // ArrayDeque는 스레드 안전성이 보장되지 않으므로, 메서드 호출마다 새로 생성해 그 호출 안에서만 사용
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {

            char currentChar = s.charAt(i);

            if (
                    currentChar == '('
                        || currentChar == '{'
                        || currentChar == '['
            ) {
                switch (currentChar) {
                    case '(' -> stack.push(')');
                    case '{' -> stack.push('}');
                    case '[' -> stack.push(']');
                }
                continue;
            }

            if (stack.isEmpty()) {
                return false;
            }

            if (currentChar != stack.pop()) {
                return false;
            }
        }

        return stack.isEmpty();
    }

    static void measure(String name, BooleanSupplier task) {
        LocalDateTime startedAt = LocalDateTime.now();

        long start = System.nanoTime();
        boolean result = task.getAsBoolean();
        long elapsedNanos = System.nanoTime() - start;

        LocalDateTime finishedAt = LocalDateTime.now();

        System.out.printf(
                "[%s] 결과 %b%n시작 %s%n종료 %s%n소요 %.3f ms%n%n",
                name, result, startedAt, finishedAt, elapsedNanos / 1_000_000.0
        );
    }
}
