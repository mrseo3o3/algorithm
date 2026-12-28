# LeetCode 1876. Substrings of Size Three with Distinct Characters

- 난이도: `Easy`
- 풀이 유형: 길이 3인 구간 순회, `HashSet`으로 중복 검사, 세 문자 직접 비교
- 문제 링크: https://leetcode.com/problems/substrings-of-size-three-with-distinct-characters/

## 접근 방법

길이가 3인 연속 구간 중 세 문자가 모두 서로 다른 구간의 개수를 센다.
두 풀이 모두 시작 인덱스 `i`를 `0`부터 `s.length() - fixedCount`까지 옮기며 `charAt()`으로 `i`, `i + 1`, `i + 2` 위치의 문자를 읽는다. `fixedCount`는 구간 길이인 `3`이다.
같은 문자열이 서로 다른 위치에 나타나면 각 구간을 따로 센다.

### 풀이 1. HashSet으로 중복 검사 (`countGoodSubstrings`)

1. 구간마다 새 `HashSet`을 만들고, 세 문자를 각각 `add()`로 넣는다.
2. `HashSet`에는 같은 문자가 한 번만 저장되므로 `hashSet.size() == fixedCount`이면 `result`를 1 늘린다.

### 풀이 2. 세 문자 직접 비교 (`countGoodSubstrings2`)

1. 세 문자를 `first`, `second`, `third`에 저장한다.
2. `first != second && first != third && second != third`로 가능한 세 쌍을 확인한다. 세 비교가 모두 참이면 `result`를 1 늘린다.

## 복잡도

`n`은 문자열의 길이다.

- 풀이 1 시간: `O(n)`. 각 구간에서 `HashSet`에 문자를 세 번 넣고 크기를 확인한다.
- 풀이 2 시간: `O(n)`. 각 구간에서 두 문자가 같은지 최대 세 번 비교한다.

## 로컬 확인 예시

- 입력: `s = "aababcabc"`
- 기대 결과: 두 풀이 모두 `4`. 조건을 만족하는 구간은 순서대로 `"abc"`, `"bca"`, `"cab"`, `"abc"`다.
- 추가 입력: `"ab"`는 길이 3인 구간이 없어 `0`, `"abc"`는 `1`, `"aaa"`는 `0`을 반환한다.
