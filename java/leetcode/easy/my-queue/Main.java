import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        int valueCount = 2_000;
        MyQueue queue = new MyQueue();
        MyQueue2 queue2 = new MyQueue2();

        // 두 풀이를 예열한 뒤 비어 있는 큐에서 측정을 시작한다.
        for (int round = 0; round < 3; round++) {
            runQueueOperations(valueCount, queue::push, queue::pop);
            runQueueOperations(valueCount, queue2::push, queue2::pop);
        }

        System.out.printf("1부터 %,d까지 넣고 모두 꺼낸 값의 합계를 출력합니다.%n%n", valueCount);
        measure("풀이 1 - MyQueue", () -> runQueueOperations(valueCount, queue::push, queue::pop));
        measure("풀이 2 - MyQueue2", () -> runQueueOperations(valueCount, queue2::push, queue2::pop));
    }

    static long runQueueOperations(int valueCount, IntConsumer push, IntSupplier pop) {
        for (int value = 1; value <= valueCount; value++) {
            push.accept(value);
        }

        long sum = 0;
        for (int i = 0; i < valueCount; i++) {
            sum += pop.getAsInt();
        }
        return sum;
    }

    static class MyQueue {

        private final ArrayDeque<Integer> input;
        private final ArrayDeque<Integer> output;

        public MyQueue() {
            this.input = new ArrayDeque<>();
            this.output = new ArrayDeque<>();
        }

        public void push(int x) {
            this.input.push(x);
        }

        public int pop() {
            if (this.empty()) {
                throw new IllegalStateException("no elements");
            }

            if (output.isEmpty()) {
                while (!input.isEmpty()) {
                    output.push(input.pop());
                }
            }

            return output.pop();
        }

        public int peek() {
            if (this.empty()) {
                throw new IllegalStateException("no elements");
            }

            if (output.isEmpty()) {
                while (!input.isEmpty()) {
                    output.push(input.pop());
                }
            }

            return output.peek();
        }

        public boolean empty() {
            return input.isEmpty() && output.isEmpty();
        }
    }

    static class MyQueue2 {

        private final ArrayDeque<Integer> input;
        private final ArrayDeque<Integer> output;

        public MyQueue2() {
            this.input = new ArrayDeque<>();
            this.output = new ArrayDeque<>();
        }

        public void push(int x) {
            if (!output.isEmpty()) {

                // output 에서 input으로 다 옮기기
                while (!output.isEmpty()) {
                    input.push(output.pop());
                }

                // 새로운 값을 output에 저장
                output.push(x);

                // input 에서 output으로 다 옮기기
                while (!input.isEmpty()) {
                    output.push(input.pop());
                }
            } else {
                this.output.push(x);
            }
        }

        public int pop() {
            if (this.empty()) {
                throw new IllegalStateException("no elements");
            }

            return output.pop();
        }

        public int peek() {
            if (this.empty()) {
                throw new IllegalStateException("no elements");
            }

            return output.peek();
        }

        public boolean empty() {
            return input.isEmpty() && output.isEmpty();
        }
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
