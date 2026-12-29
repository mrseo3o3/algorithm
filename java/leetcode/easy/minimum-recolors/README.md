# LeetCode 2379. Minimum Recolors to Get K Consecutive Black Blocks

- 난이도: `Easy`
- 풀이 유형: 완전 탐색 (Brute Force), 슬라이딩 윈도우 (Sliding Window)
- 문제 링크: https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/

## 접근 방법

길이가 `k`인 구간을 전부 검은색으로 만들려면 구간에 있는 흰 블록 `W`를 모두 바꿔야 한다.
각 구간의 `W` 개수를 세어 가장 작은 값을 반환한다.

### 풀이 1. 완전 탐색 (`minimumRecolors`)

1. 구간의 시작 인덱스 `i`를 `0`부터 `blocks.length() - k`까지 옮긴다.
2. 구간마다 `tempCount`를 `0`으로 초기화한다. `blocks.charAt(i + j)`로 문자 `k`개를 읽고 `W`가 나올 때마다 `tempCount`를 1 늘린다.
3. 첫 구간(`i == 0`)의 개수를 `minCount`에 저장하고, 이후에는 `Math.min(minCount, tempCount)`로 최솟값을 갱신한다.

### 풀이 2. 슬라이딩 윈도우 (`minimumRecolors2`)

1. 처음 `k`개 문자의 `W` 개수를 `whiteCount`에 세고, 이 값을 `minCount`의 초기값으로 사용한다.
2. 새로 들어오는 블록의 인덱스 `right`를 `k`부터 `blocks.length() - 1`까지 옮긴다.
3. 왼쪽에서 빠지는 `blocks.charAt(right - k)`가 `W`이면 `whiteCount`를 1 줄이고, 오른쪽에서 들어오는 `blocks.charAt(right)`가 `W`이면 1 늘린다.
4. 이동할 때마다 `Math.min(minCount, whiteCount)`로 최솟값을 갱신한다.

## 복잡도

`n`은 문자열의 길이이고, `k`는 구간의 길이이다.

### 풀이 1. 완전 탐색 (`minimumRecolors`)

- 시간: `O((n - k + 1) × k)`. 가능한 구간 `n - k + 1`개마다 문자 `k`개를 읽는다.

### 풀이 2. 슬라이딩 윈도우 (`minimumRecolors2`)

- 시간: `O(n)`. 처음 `k`개 문자를 읽고, 이후 `n - k`번 이동하며 매번 두 문자만 확인한다.

## 로컬 확인 예시

- 입력: `blocks = "WBBWWBBWBW"`, `k = 7`
- 기대 결과: 두 풀이 모두 `3`. 첫 구간 `WBBWWBB`의 `W` 3개를 바꾸면 검은 블록 7개가 연속으로 이어진다.
- 추가 입력: `blocks = "BBW"`, `k = 2`이면 첫 구간이 이미 `BB`이므로 `0`을 반환한다.

슬라이딩 윈도우에서 `blocks = "WBWB"`, `k = 3`이면 첫 구간 `WBW`의 `W` 개수는 `2`다.
`right = 3`에서 다음 구간 `BWB`로 이동하면 인덱스 `0`의 `W`가 빠지고 인덱스 `3`의 `B`가 들어온다. 따라서 `whiteCount`가 `2`에서 `1`로 줄고, `minCount`도 `1`로 갱신된다.
