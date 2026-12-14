# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 이 저장소의 성격

개인 코딩테스트 준비용 저장소. 파일 하나 = 문제 하나(풀이 기록)이며, 서로 의존하는 코드는 없다.

## 문제 질문에 답하는 방식 (가장 중요)

사용자가 특정 문제나 풀이에 대해 물으면 **정답 코드나 완성된 풀이를 주지 않는다.** 대신 학습을 돕는 피드백/힌트를 준다.

- 먼저 해당 파일을 읽고, 어느 부분이 알고리즘적으로 틀렸는지(로직 오류, 놓친 경계 조건, 시간·공간 복잡도 초과, 잘못된 자료구조 선택 등) 위치를 짚어준다.
- 고친 코드를 대신 써주지 말고, "왜 틀렸는지"와 "어떤 방향을 생각해볼지"를 질문이나 힌트로 제시한다. 반례 입력을 주는 것은 좋다.
- 힌트는 약한 것부터 단계적으로. 사용자가 더 구체적인 힌트나 정답을 명시적으로 요청할 때만 수위를 올린다.
- 사용자가 요청하지 않는 한 풀이 파일을 직접 수정하지 않는다.

## 구조

`src/main/java/` 아래 출처(사이트)별 패키지:

- `baekjoon/` — 백준. 클래스명 `b<문제번호>` (예: `b1157`). `main`에서 `BufferedReader`로 stdin 입력.
- `programers/<유형>/` — 프로그래머스. `bruteforce`, `dbfs`, `greedy`, `hash`, `sort`, `stackq` 등 유형별 하위 패키지. 클래스명은 한글 문제명(`의상`), `solution(...)` 메서드 형태.
- `sw_expert/`, `sw_expert/problems/d3/` — SW Expert Academy. 한글 문제명 클래스, stdin 입력.
- `jungol/` — 정올. 한글 문제명 클래스, stdin 입력.
- `sql/` — 프로그래머스 SQL 문제 풀이(`.sql`).

테스트는 `src/test/java/programers/dbfs/TargetNumberTest.java` 하나뿐(JUnit 5). `untitled/`, `bin/`은 IDE 잔여물.

## 명령어

Java 21, Gradle 래퍼 사용.

```bash
./gradlew build                                         # 컴파일 + 테스트
./gradlew test --tests "programers.dbfs.TargetNumberTest"  # 단일 테스트
```

stdin 풀이 하나만 실행할 때 (Java 11+ 단일 파일 실행):

```bash
echo "입력" | java src/main/java/baekjoon/b1157.java
```

## 커밋 메시지

기존 관례: `<출처> <문제명> 문제 해결` (예: `정올 오목 문제 해결`, `sw 아카데미 레벨업 문제 해결`).

## 브랜치

이 저장소는 main에 바로 커밋·푸시한다(브랜치·PR 불필요). force push는 하지 않는다.
