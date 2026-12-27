import java.time.LocalDateTime;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;
//        int[] nums = {5};
//        int k = 1;

        measure("풀이 1 - 완전 탐색", () -> findMaxAverage(nums, k));
        measure("풀이 2 - 슬라이딩 윈도우", () -> findMaxAverage2(nums, k));
    }

    static double findMaxAverage(int[] nums, int k) {

        // 배열이 비었거나, k가 0이거나, 배열에서 k개를 고를 수 없는 경우를 확인한다.
        if (nums.length == 0 || k == 0 || nums.length < k) {
            // 평균을 계산할 수 없는 입력이므로 예외를 던진다.
            throw new IllegalStateException("파라미터 값이 유효하지 않습니다.");
        }

        // 모든 구간의 합이 음수인 경우에도 최대값을 갱신할 수 있게 초기화한다.
        int maxSum = Integer.MIN_VALUE;

        // i는 구간의 시작 인덱스다. 마지막으로 k개를 고를 수 있는 시작점은 nums.length - k다.
        for (int i = 0; i <= nums.length - k; i++) {
            // 구간이 바뀔 때마다 새 구간의 합을 0부터 다시 계산한다.
            int tempSum = 0;

            // j는 구간 안에서의 위치다. 0부터 k - 1까지 움직여 원소를 정확히 k개 읽는다.
            for (int j = 0; j < k; j++) {
                // 시작점 i에서 j만큼 떨어진 원소를 현재 구간의 합에 더한다.
                tempSum += nums[i + j];
            }

            maxSum = Math.max(maxSum, tempSum);
        }

        return (double) maxSum / k;
    }

    // 풀이 2 - 슬라이딩 윈도우
    static double findMaxAverage2(int[] nums, int k) {
        if (k <= 0 || k > nums.length) {
            throw new IllegalStateException("파라미터 값이 유효하지 않습니다.");
        }

        // 첫 구간의 원소 k개를 더한다.
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        // 첫 구간의 합을 최대 합의 초기값으로 사용한다.
        int maxSum = windowSum;

        // right는 오른쪽에서 새로 들어오는 원소의 인덱스다.
        for (int right = k; right < nums.length; right++) {
            // 이전 구간의 맨 왼쪽 원소를 빼고 새 원소를 더한다.
            windowSum -= nums[right - k];
            windowSum += nums[right];
            maxSum = Math.max(maxSum, windowSum);
        }

        return (double) maxSum / k;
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
