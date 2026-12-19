# LeetCode 242. Valid Anagram

- 난이도: `Easy`
- 풀이 유형: `HashSet`과 `HashMap`, `HashMap`만 사용
- 문제 링크: https://leetcode.com/problems/valid-anagram/

## 접근 방법

두 문자열에서 각 문자의 등장 횟수가 모두 같으면 `true`를 반환한다.
두 풀이 모두 문자열의 길이가 다르면 바로 `false`를 반환한다.

### 풀이 1. `HashSet`과 `HashMap`

문자열을 하나씩 순회하면서 `HashSet.add()`로 문자의 첫 등장 여부를 확인한다.
처음 본 문자는 `HashMap`에 `1`로 기록하고, 이미 본 문자는 기존 횟수에 `1`을 더한다.
두 문자열의 집계가 끝나면 `HashMap.equals()`로 문자와 등장 횟수를 비교한다.

### 풀이 2. `HashMap`만 사용

한 반복문에서 같은 인덱스에 있는 두 문자를 읽고 각 문자열의 `HashMap`에 횟수를 기록한다.
`getOrDefault(ch, 0) + 1`로 처음 본 문자와 이미 본 문자를 같은 방식으로 처리한다.
집계가 끝나면 `HashMap.equals()`로 두 맵을 비교한다.

## 복잡도

`n`은 길이가 같은 두 문자열 각각의 길이다.

### 풀이 1. `HashSet`과 `HashMap`

- 시간: 평균 `O(n)`. 각 문자열을 한 번씩 순회하고 두 맵을 비교한다.

### 풀이 2. `HashMap`만 사용

- 시간: 평균 `O(n)`. 한 반복문에서 두 문자열을 집계하고 두 맵을 비교한다.

## 로컬 확인 예시

- 입력: `s = "anagram"`, `t = "nagaram"`
- 기대 결과: 두 풀이 모두 `true` (문자별 등장 횟수가 같다)
- 추가 입력: `"aab"`와 `"abb"`는 등장 횟수가 다르고, `"aab"`와 `"abca"`는 길이가 달라 두 풀이 모두 `false`를 반환한다.

`Main`은 같은 입력으로 두 풀이를 실행하고 `LocalDateTime.now()`로 시작·종료 시각을 기록한다.
소요 시간은 호출 전후의 `System.nanoTime()` 차이로 계산한다.
