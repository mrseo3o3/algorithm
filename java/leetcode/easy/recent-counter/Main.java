import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) {

        RecentCounter counter = new RecentCounter();
        System.out.println("counter.ping(1) = " + counter.ping(1));
        System.out.println("counter.ping(100) = " + counter.ping(100));
        System.out.println("counter.ping(3000) = " + counter.ping(3000));
        System.out.println("counter.ping(3001) = " + counter.ping(3001));
    }

    static class RecentCounter {

        private final ArrayDeque<Integer> queue;

        public RecentCounter() {
            this.queue = new ArrayDeque<>();
        }

        public int ping(int t) {
            while (!this.queue.isEmpty() && t - 3000 > this.queue.peek()) {
                this.queue.poll();
            }

            this.queue.offer(t);
            return this.queue.size();
        }
    }
}