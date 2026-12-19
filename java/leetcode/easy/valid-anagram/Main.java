
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.function.BooleanSupplier;

public class Main {
    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaram";

        measure("풀이 1 - HashSet + HashMap", () -> isAnagramWithSetsAndMaps(s, t));
        measure("풀이 2 - HashMap", () -> isAnagram(s, t));
    }

    // 풀이 1
    static boolean isAnagramWithSetsAndMaps(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashSet<Character> tHashSet = new HashSet<>();
        HashMap<Character, Integer> tHashMap = new HashMap<>();

        int count = 1;
        for (int i = 0; i < t.length(); i++) {
            if (tHashSet.add(t.charAt(i))) {
                tHashMap.put(t.charAt(i), count);
            } else {
                Integer getCharCount = tHashMap.getOrDefault(t.charAt(i), 0);
                tHashMap.put(t.charAt(i), getCharCount + 1);
            }
        }

        HashSet<Character> sHashSet = new HashSet<>();
        HashMap<Character, Integer> sHashMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            if (sHashSet.add(s.charAt(i))) {
                sHashMap.put(s.charAt(i), count);
            } else {
                Integer getCharCount = sHashMap.getOrDefault(s.charAt(i), 0);
                sHashMap.put(s.charAt(i), getCharCount + 1);
            }
        }

        return sHashMap.equals(tHashMap);
    }

    // 풀이 2
    static boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> sHashMap = new HashMap<>();
        HashMap<Character, Integer> tHashMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);

            sHashMap.put(sChar, sHashMap.getOrDefault(sChar, 0) + 1);
            tHashMap.put(tChar, tHashMap.getOrDefault(tChar, 0) + 1);
        }

        return sHashMap.equals(tHashMap);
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
