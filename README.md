# 오목 게임으로 배우는 Java 프로그래밍

> 이 README는 Java 오목 게임 코드를 **공부하는 사람 입장에서** 작성했습니다.
> 전체 코드와 상세한 설명을 담고 있어, 이 문서만 읽어도 프로젝트 전체를 이해할 수 있습니다.

---

## 목차

1. [프로젝트 소개](#프로젝트-소개)
2. [실행 방법](#실행-방법)
3. [전체 코드 + 라인별 설명](#전체-코드--라인별-설명)
   - [Player.java](#1-playerjava---플레이어-클래스)
   - [Board.java](#2-boardjava---게임판-클래스)
   - [Omok.java](#3-omokjava---메인-게임-클래스)
4. [핵심 알고리즘 분석](#핵심-알고리즘-분석)
5. [실습 과제](#실습-과제)

---

## 프로젝트 소개

### 게임 규칙

- **보드 크기**: 19x19 (바둑판과 동일)
- **승리 조건**: 가로, 세로, 대각선 중 하나의 방향으로 **정확히 5개** 연속
- **장목 규칙**: 6개 이상 연속은 승리가 아님
- **플레이어**: 사용자(O), 컴퓨터(X)

### 프로젝트 구조

```
TeseOhmok/
├── Player.java    # 플레이어 데이터 (이름, 돌 종류)
├── Board.java     # 게임판 로직 (출력, 승리 판정)
└── Omok.java      # 메인 게임 (입력 처리, 게임 루프)
```

### 배울 수 있는 것

- ✅ 2차원 배열 활용
- ✅ 객체지향 프로그래밍 (클래스 분리)
- ✅ 입력 처리 및 예외 처리
- ✅ 알고리즘 (방향 벡터, 양방향 탐색)
- ✅ 게임 루프 구조

---

## 실행 방법

```bash
# 컴파일
javac Omok.java

# 실행
java TestOmack.Omok
```

### 게임 화면 예시

```
 0   .   .   .   .   .   .   ...
 1   .   .   .   .   .   .   ...
 2   .   .   .   .   .   .   ...
...
     A   B   C   D   E   F   ...

[사용자/O] 차례입니다. (열 행) 입력 → A 10
```

**입력 형식**: `열(알파벳) 행(숫자)`

- 열: A ~ S (19개)
- 행: 0 ~ 18 (19개)
- 예: `A 10`, `B 5`, `K 15`

---

## 전체 코드 + 라인별 설명

### 1. Player.java - 플레이어 클래스

**역할**: 플레이어의 이름과 돌 종류를 저장하는 간단한 데이터 클래스

```java
package TestOmack;

public class Player {
    // 필드 (멤버 변수)
    String name;   // 플레이어 이름 (예: "사용자", "컴퓨터")
    String stone;  // 돌 종류 (예: "O", "X")

    // 생성자: 객체를 만들 때 호출됨
    // 사용 예: new Player("사용자", "O")
    Player(String name, String stone) {
        this.name = name;    // this.name: 위의 필드, name: 매개변수
        this.stone = stone;  // this.stone: 위의 필드, stone: 매개변수
    }
}
```

#### 학습 포인트

**1. 클래스란?**

- 데이터와 기능을 묶어서 관리하는 틀
- 붕어빵 틀(클래스) → 붕어빵(객체)

**2. 필드 (멤버 변수)**

```java
String name;   // 클래스 안에 선언된 변수
String stone;
```

- 객체가 가지는 데이터
- 모든 메서드에서 접근 가능

**3. 생성자 (Constructor)**

```java
Player(String name, String stone) {
    this.name = name;
    this.stone = stone;
}
```

- 클래스 이름과 동일한 메서드
- `new Player(...)`로 객체 생성 시 자동 호출
- 초기화 역할

**4. this 키워드**

```java
this.name = name;
// ↑ 필드    ↑ 매개변수
```

- `this`는 "현재 객체 자신"을 가리킴
- 필드와 매개변수 이름이 같을 때 구분하기 위해 사용

**5. 사용 예시**

```java
Player user = new Player("사용자", "O");
System.out.println(user.name);   // "사용자"
System.out.println(user.stone);  // "O"
```

---

### 2. Board.java - 게임판 클래스

**역할**: 오목판 관리, 돌 놓기, 승리 판정 (핵심 로직!)

```java
package TestOmack;

public class Board {
    // ========== 필드 ==========
    int size;          // 보드 크기 (19)
    String[][] map;    // 2차원 배열로 보드 표현

    // ========== 생성자: 보드 초기화 ==========
    Board(int size) {
        this.size = size;

        // 2차원 배열 생성
        // map[행][열] 형태
        map = new String[size][size];

        // 모든 칸을 빈 칸(" . ")으로 초기화
        // 이중 for문으로 모든 칸 순회
        for (int row = 0; row < size; row++)           // 행 반복
            for(int col = 0; col < size; col++) {      // 열 반복
                map[row][col] = " . ";  // 빈 칸 표시
            }
    }

    // ========== 보드 출력 메서드 ==========
    public void print() {
        // 보드 내용 출력 (각 행 앞에 행 번호 표시)
        for (int row = 0; row < size; row++) {
            // %2d: 2자리 정수 (오른쪽 정렬)
            // 예: 0 → " 0", 10 → "10"
            System.out.printf("%2d ", row);  // 행 번호 출력

            // 한 행의 모든 열 출력
            for (int col = 0; col < size; col++) {
                System.out.print(" " + map[row][col]);
                // " . " 또는 " O " 또는 " X " 출력
            }
            System.out.println();  // 줄바꿈
        }

        // 열 레이블 출력 (아래쪽에 A, B, C, ... 표시)
        System.out.print("   ");  // 행 번호 자리만큼 공백
        for (int col = 0; col < size; col++) {
            // (char)('A' + col): 숫자를 알파벳으로 변환
            // col=0 → 'A'+0 = 'A'
            // col=1 → 'A'+1 = 'B'
            // col=2 → 'A'+2 = 'C'
            System.out.printf("  %c ", (char)('A' + col));
        }
        System.out.println();  // 마지막 줄바꿈
    }

    // ========== 돌 놓기 메서드 ==========
    void placeStone(int r, int c, String stone) {
        // 공백을 양쪽에 추가
        // "O" → " O ", "X" → " X "
        map[r][c] = " " + stone + " ";
    }

    // ========== 범위 체크 메서드 ==========
    // 주어진 좌표가 보드 안에 있는지 확인
    boolean inBounds(int r, int c) {
        // 행과 열 모두 0 이상, size 미만이어야 함
        // 예: size=19이면 0~18만 유효
        return r >= 0 && r < size && c >= 0 && c < size;
    }

    // ========== 빈 칸 체크 메서드 ==========
    // 주어진 위치가 비어있는지 확인
    boolean isEmpty(int r, int c) {
        // 문자열 비교는 반드시 equals() 사용!
        // == 사용하면 안 됨 (주소 비교됨)
        return map[r][c].equals(" . ");
    }

    // ========== 승리 조건 체크 메서드 (핵심 알고리즘!) ==========
    boolean checkWin(int r, int c, String stone) {
        // stone을 배열 형식에 맞게 변환
        // "O" → " O ", "X" → " X "
        String formattedStone = " " + stone + " ";

        // 4가지 방향 정의 (방향 벡터)
        // {행 변화량, 열 변화량}
        int[][] dirs = {
            {0, 1},   // 가로 (→): 행 고정, 열만 증가
            {1, 0},   // 세로 (↓): 행만 증가, 열 고정
            {1, 1},   // 대각선 (↘): 행, 열 모두 증가
            {-1, 1}   // 역대각선 (↗): 행 감소, 열 증가
        };

        // 각 방향마다 연속된 돌 개수 세기
        for (int [] d: dirs) {
            int dr = d[0];  // 행 변화량
            int dc = d[1];  // 열 변화량

            int count = 1;  // 현재 놓은 돌부터 시작 (1개)

            // ========== + 방향으로 돌 세기 ==========
            int nr = r + dr;  // next row (다음 행)
            int nc = c + dc;  // next column (다음 열)

            // 범위 안에 있고, 같은 돌이면 계속 진행
            while (inBounds(nr, nc) && map[nr][nc].equals(formattedStone)) {
                count++;      // 돌 개수 증가
                nr += dr;     // 다음 칸으로 이동 (행)
                nc += dc;     // 다음 칸으로 이동 (열)
            }

            // ========== - 방향으로 돌 세기 (반대 방향) ==========
            nr = r - dr;  // 이전 행
            nc = c - dc;  // 이전 열

            // 범위 안에 있고, 같은 돌이면 계속 진행
            while (inBounds(nr, nc) && map[nr][nc].equals(formattedStone)) {
                count++;      // 돌 개수 증가
                nr -= dr;     // 이전 칸으로 이동 (행)
                nc -= dc;     // 이전 칸으로 이동 (열)
            }

            // ========== 승리 조건 체크 ==========
            // 정확히 5개일 때만 승리
            // 6개 이상은 장목으로 승리 아님!
            if(count == 5) {
                return true;  // 승리!
            }
        }

        // 모든 방향 체크했는데 5개가 안 되면
        return false;  // 승리 아님
    }
}
```

#### 학습 포인트

**1. 2차원 배열**

```java
String[][] map = new String[19][19];
```

- 표 형태의 데이터 구조
- `map[행][열]` 형태로 접근
- 19x19 = 361칸

**2. 이중 for문**

```java
for (int row = 0; row < size; row++)
    for (int col = 0; col < size; col++)
        map[row][col] = " . ";
```

- 2차원 배열의 모든 원소 순회
- 바깥 for: 행 반복
- 안쪽 for: 열 반복

**3. printf 포맷팅**

```java
System.out.printf("%2d ", row);   // 2자리 정수
System.out.printf("  %c ", ch);   // 문자
```

- `%d`: 정수
- `%c`: 문자
- `%s`: 문자열
- `%2d`: 2자리로 정렬

**4. ASCII 코드 연산**

```java
(char)('A' + col)
// col=0 → 'A'+0 = 65+0 = 65 = 'A'
// col=1 → 'A'+1 = 65+1 = 66 = 'B'
// col=2 → 'A'+2 = 65+2 = 67 = 'C'
```

- Java는 문자를 숫자(ASCII)로 처리
- 'A' = 65, 'B' = 66, ...
- 숫자 연산 후 (char)로 변환

**5. 문자열 비교**

```java
// 잘못된 방법
if (map[r][c] == " . ") { ... }  // ❌

// 올바른 방법
if (map[r][c].equals(" . ")) { ... }  // ✅
```

- `==`: 주소 비교 (같은 객체인지)
- `equals()`: 내용 비교 (같은 문자열인지)

---

### 3. Omok.java - 메인 게임 클래스

**역할**: 게임 실행, 사용자 입력 처리, 게임 루프 제어

```java
package TestOmack;

import java.util.Scanner;

// 게임 플로우 (주석 메모)
// p1 -> 입력( , ) -> 빈칸여부 -> 넣고 -> 출력 -> 승리x -> p2
// p2 -> 입력( , ) -> 빈칸여부 -> 넣고 -> 출력 -> 승리x -> p1
// 승리체크(승리) -> 출력 후 ->종료

public class Omok {

    // ========== 메인 메서드: 프로그램 시작점 ==========
    public static void main(String[] args) {
        // 플레이어 2명 생성
        Player user = new Player("사용자", "O");      // 사용자는 "O"
        Player computer = new Player("컴퓨터", "X");   // 컴퓨터는 "X"

        // 19x19 크기의 보드 생성
        Board board = new Board(19);

        // 게임 시작
        play(board, user, computer);
    }

    // ========== 게임 진행 메서드 ==========
    private static void play(Board board, Player user, Player computer) {
        // 사용자 입력을 받기 위한 Scanner 객체
        Scanner sc = new Scanner(System.in);

        // 현재 차례인 플레이어 (처음엔 사용자)
        Player current = user;

        // 초기 보드 출력
        board.print();

        // ========== 게임 메인 루프 ==========
        while(true) {
            // 현재 플레이어 정보 출력
            // printf의 %s: 문자열 출력
            System.out.printf("[%s/%s] 차례입니다. (열 행) 입력 → ", current.name, current.stone);

            // 한 줄 입력받고 앞뒤 공백 제거
            // trim(): "  A 10  " → "A 10"
            String line = sc.nextLine().trim();

            // ========== 입력 유효성 검사 1: 빈 입력 체크 ==========
            if (line.isEmpty()) {
                System.out.println("빈 입력입니다. 예) A 10");
                continue;  // 다시 while 처음으로
            }

            // ========== 입력 파싱: 문자열을 공백으로 분리 ==========
            // split("\\s+"): 1개 이상의 공백으로 분리
            // "A 10" → ["A", "10"]
            // "A    10" → ["A", "10"] (여러 공백도 OK)
            String[] parts = line.split("\\s+");

            // ========== 입력 유효성 검사 2: 입력 개수 체크 ==========
            if(parts.length != 2) {
                System.out.println("열과 행을 공백 하나로 구분. 예) A 10");
                continue;  // 다시 입력 받기
            }

            int r, c;  // 행(row), 열(column) 변수 선언

            // ========== 입력 파싱 및 예외 처리 ==========
            try {
                // ===== 열(알파벳) 처리 =====
                String colInput = parts[0].toUpperCase();
                // toUpperCase(): 소문자 → 대문자 ("a" → "A")

                // 알파벳 검증
                // 조건 1: 길이가 1
                // 조건 2: 'A' 이상
                // 조건 3: 'Z' 이하
                if (colInput.length() != 1 || colInput.charAt(0) < 'A' || colInput.charAt(0) > 'Z') {
                    System.out.println("열은 알파벳(A-Z)으로 입력하세요. 예) A 10");
                    continue;
                }

                // 알파벳을 숫자로 변환
                // 'A' - 'A' = 0
                // 'B' - 'A' = 1
                // 'C' - 'A' = 2
                c = colInput.charAt(0) - 'A';

                // ===== 행(숫자) 처리 =====
                // parseInt(): 문자열을 정수로 변환
                // "10" → 10
                r = Integer.parseInt(parts[1]);

            } catch (NumberFormatException e) {
                // parseInt()에서 숫자 변환 실패 시 예외 발생
                // 예: "ten" → 숫자가 아니므로 예외
                System.out.println("올바른 형식으로 입력하세요. 예) A 10");
                continue;  // 다시 입력 받기
            }

            // ========== 유효성 검사 3: 범위 체크 ==========
            if (!board.inBounds(r, c)) {
                System.out.println("바둑판 벗어남!!!!");
                continue;
            }

            // ========== 유효성 검사 4: 빈 칸 체크 ==========
            if (!board.isEmpty(r, c)) {
                System.out.println("이미 자리 있음!!!");
                continue;
            }

            // ========== 돌 놓기 ==========
            board.placeStone(r, c, current.stone);

            // ========== 보드 출력 ==========
            board.print();

            // ========== 승리 체크 ==========
            if (board.checkWin(r, c, current.stone)) {
                // 승리한 플레이어 정보 출력
                System.out.printf("[%s/%s] 승리!\n", current.name, current.stone);
                break;  // while 루프 탈출 (게임 종료)
            }

            // ========== 플레이어 교체 ==========
            // 삼항 연산자: (조건) ? (참일 때) : (거짓일 때)
            // current가 user이면 computer로
            // current가 computer이면 user로
            current = (current == user) ? computer : user;
        }

        // Scanner 리소스 해제 (메모리 정리)
        sc.close();
    }
}
```

#### 학습 포인트

**1. Scanner 클래스**

```java
Scanner sc = new Scanner(System.in);
String line = sc.nextLine();  // 한 줄 입력
sc.close();  // 리소스 해제
```

- 콘솔 입력을 받는 클래스
- `nextLine()`: 한 줄 전체 읽기
- 사용 후 `close()` 호출 (메모리 누수 방지)

**2. while 무한 루프**

```java
while(true) {
    // ...
    if (승리) {
        break;  // 루프 탈출
    }
}
```

- `while(true)`: 무한 반복
- `break`: 루프 탈출
- `continue`: 현재 반복 건너뛰고 다음 반복으로

**3. 문자열 메서드**

```java
line.trim()              // 앞뒤 공백 제거
line.split("\\s+")       // 공백으로 분리
line.isEmpty()           // 빈 문자열 체크
line.toUpperCase()       // 대문자 변환
line.charAt(0)           // 첫 문자 추출
```

**4. 예외 처리 (try-catch)**

```java
try {
    int num = Integer.parseInt("abc");  // 예외 발생!
} catch (NumberFormatException e) {
    System.out.println("숫자가 아닙니다!");
}
```

- `try`: 예외가 발생할 수 있는 코드
- `catch`: 예외 발생 시 실행할 코드
- 프로그램이 중단되지 않고 계속 실행됨

**5. 삼항 연산자**

```java
current = (current == user) ? computer : user;

// 위 코드는 아래와 동일
if (current == user) {
    current = computer;
} else {
    current = user;
}
```

- 형식: `(조건) ? (참) : (거짓)`
- if-else를 한 줄로 표현

**6. 정규표현식 (Regex)**

```java
line.split("\\s+")
```

- `\\s`: 공백 문자 (space, tab, newline 등)
- `+`: 1개 이상
- `\\s+`: 1개 이상의 연속된 공백

---

## 핵심 알고리즘 분석

### 승리 조건 체크: 왜 이렇게 구현했을까?

#### 문제: 5개가 연속인지 어떻게 확인할까?

**비효율적인 방법: 모든 칸 검사**

```java
// 돌을 놓을 때마다 19x19 = 361칸 전부 검사
for (int r = 0; r < 19; r++)
    for (int c = 0; c < 19; c++)
        // 각 칸에서 4방향 체크...
```

→ 너무 느림!

**효율적인 방법: 방금 놓은 칸만 검사**

```java
// 방금 놓은 (r, c) 위치만 검사
checkWin(r, c, stone)
```

→ 현재 코드가 이 방식!

---

### 방향 벡터란?

```java
int[][] dirs = {
    {0, 1},   // 가로
    {1, 0},   // 세로
    {1, 1},   // 대각선
    {-1, 1}   // 역대각선
};
```

**시각화**:

```
현재 위치: (r, c)

{0, 1} 가로:
    (r, c-2) (r, c-1) (r, c) (r, c+1) (r, c+2)
       ←        ←       현재     →        →

{1, 0} 세로:
         (r-2, c)
            ↑
         (r-1, c)
            ↑
         (r, c)  현재
            ↓
         (r+1, c)
            ↓
         (r+2, c)

{1, 1} 대각선:
    (r-2,c-2)
         ↖
      (r-1,c-1)
           ↖
         (r,c)  현재
           ↘
        (r+1,c+1)
             ↘
          (r+2,c+2)

{-1, 1} 역대각선:
          (r-2,c+2)
             ↗
        (r-1,c+1)
           ↗
         (r,c)  현재
           ↙
      (r+1,c-1)
         ↙
    (r+2,c-2)
```

---

### 양방향 탐색의 원리

**왜 + 방향과 - 방향을 따로 세나요?**

```
예: O O O [O] ? ?
    ← ← ←  현재

+ 방향만 탐색하면?
    O O O [O] . .
            현재 →  count = 1 (현재만)

- 방향만 탐색하면?
    O O O [O]
    ← ← ← 현재  count = 4 (현재 + 왼쪽 3개)

양방향 탐색하면?
    . O O [O] O .
      ← ← 현재 →  count = 5 (왼쪽 2 + 현재 1 + 오른쪽 2)
```

**코드 흐름**:

```java
int count = 1;  // 현재 돌

// + 방향
nr = r + dr;
nc = c + dc;
while (범위 안 && 같은 돌) {
    count++;
    nr += dr;
    nc += dc;
}

// - 방향
nr = r - dr;
nc = c - dc;
while (범위 안 && 같은 돌) {
    count++;
    nr -= dr;
    nc -= dc;
}

if (count == 5) return true;
```

---

### 장목 규칙: 왜 count == 5일까?

```java
if (count == 5) {  // 정확히 5개
    return true;
}
```

**왜 `count >= 5`가 아닐까?**

오목의 **장목 규칙**:

```
O O O O O O → 6목 (장목): 승리 아님 ✗
O O O O O . → 5목: 승리 ✓
. O O O O O . → 5목: 승리 ✓
```

- 정확히 5개만 승리
- 6개 이상은 "장목"으로 금지

---

### 전체 알고리즘 정리

```
1. 돌을 (r, c)에 놓음

2. 4가지 방향 검사:
   - 가로 (→, ←)
   - 세로 (↓, ↑)
   - 대각선 (↘, ↖)
   - 역대각선 (↗, ↙)

3. 각 방향마다:
   a) count = 1 (현재 돌)
   b) + 방향으로 같은 돌 세기
   c) - 방향으로 같은 돌 세기
   d) count == 5이면 승리!

4. 모든 방향 체크해도 5개 없으면 승리 아님
```

---

## 자주하는 실수

### 1. 배열 인덱스 오류

```java
// ❌ 잘못된 코드
map[19][19] = " O ";  // size=19면 인덱스는 0~18!

// ✅ 올바른 코드
if (inBounds(r, c)) {
    map[r][c] = " O ";
}
```

### 2. 문자열 비교

```java
// ❌ 잘못된 코드
if (map[r][c] == " . ") { ... }

// ✅ 올바른 코드
if (map[r][c].equals(" . ")) { ... }
```

### 3. 좌표 순서 혼동

```java
// 입력: "A 10"
// A: 열(column) = 0
// 10: 행(row) = 10

// 배열 접근: map[행][열]
map[10][0] = " O ";  // ✅

map[0][10] = " O ";  // ❌ 순서 반대!
```

### 4. 무한 루프

```java
while (true) {
    // break나 return이 없으면 무한 반복!
    if (승리) {
        break;  // 반드시 필요!
    }
}
```

---

## 실습 과제

### 개선

**1. 무승부 처리**

````java
int moves = 0;
// 돌을 놓을 때마다 moves++
// if (moves == 19 * 19) { 무승부! }
``

**3. 돌 개수 표시**
```java
// 각 턴마다 출력
// "사용자(O): 5개, 컴퓨터(X): 4개"
````

---
