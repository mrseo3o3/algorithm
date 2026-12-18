
import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashSet;
import java.util.function.BooleanSupplier;

public class Main {
    public static void main(String[] args) {

//        int[] nums = new int[] {1, 2, 3, 1};
//        int[] nums = new int[] {1,2,3,4};
//        int[] nums = new int[] {1,1,1,3,3,4,3,2,4,2};
        int[] nums = new int[] {1,2,3,4,5,6,7,8,9,11,12,10,24,64,56,77,77};
        System.out.println("nums = " + Arrays.toString(nums));
        measure("완전 탐색", () -> containsDuplicate(nums));
        measure("HashSet", () -> containsDuplicate(nums, true));
    }

    // 풀이 1
    static boolean containsDuplicate(int[] nums) {

        for (int i = 0; i < nums.length - 1; i++) {

            int pickedNum = nums[i];
            for (int j = i + 1; j < nums.length; j++) {

                if (pickedNum == nums[j]) {
                    return true;
                }
            }
        }

        return false;
    }

    // 풀이 2
    static boolean containsDuplicate(int[] nums, boolean bool) {

        HashSet<Integer> hsMap = new HashSet<>();

        for (int num : nums) {

            // hashSet에 처음 등록되면 true
            // hashSet에 저장된 값이 존재하면 false 반환
            if (!hsMap.add(num)) {
                return true;
            }
        }
        return false;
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
