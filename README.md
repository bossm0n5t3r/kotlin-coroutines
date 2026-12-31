# Kotlin Coroutines

Marcin Moskała의 _Kotlin Coroutines: Deep Dive_ 를 학습하며 정리한 Kotlin Coroutines 예제 저장소입니다.

챕터별 예제 코드와 일부 챕터의 테스트 코드를 포함하고 있습니다.

## Tech Stack

- Kotlin 2.5.0
- JVM toolchain 25 (foojay resolver)
- Gradle 9.9.4 (Wrapper)
- kotlinx.coroutines 1.11.0
- Reactor 3.9.1, AssertJ 3.27.7, MockK 1.14.13, Turbine 1.2.1
- ktfmt 0.29.0

## 프로젝트 구조

```text
src/
├── main/kotlin/me/bossm0n5t3r/coroutines/
│   ├── chapter01 ~ chapter25/   # 챕터별 예제 및 학습 노트(README.md)
│   └── common/                  # 공용 유틸리티와 모델
└── test/kotlin/me/bossm0n5t3r/coroutines/
    ├── chapter12/               # Dispatchers 테스트
    ├── chapter15/               # 코루틴 테스트 기법
    └── chapter25/               # Flow 활용 사례 테스트
```

## 챕터

책의 챕터 번호를 기준으로 정리되어 있으며, 일부 챕터(05, 13 등)는 코드가 포함되어 있지 않습니다.

| 챕터 | 주제                                                                                               |
| ---- | -------------------------------------------------------------------------------------------------- |
| 01   | 코루틴이 필요한 이유 (스레드와 OOM)                                                                |
| 02   | 시퀀스 (Sequence)                                                                                  |
| 03   | 중단 함수와 Continuation ([노트](src/main/kotlin/me/bossm0n5t3r/coroutines/chapter03/README.md))   |
| 04   | 중단의 동작 원리 (Continuation Passing Style 상태 머신 구현)                                       |
| 06   | 코루틴 빌더 (`launch`, `async`, `runBlocking`)                                                     |
| 07   | CoroutineContext ([노트](src/main/kotlin/me/bossm0n5t3r/coroutines/chapter07/README.md))           |
| 08   | Job과 자식 코루틴 기다리기 ([노트](src/main/kotlin/me/bossm0n5t3r/coroutines/chapter08/README.md)) |
| 09   | 취소 (Cancellation)                                                                                |
| 10   | 예외 처리 (`SupervisorJob`, `CoroutineExceptionHandler`)                                           |
| 11   | CoroutineScope, `withContext`, `withTimeout`                                                       |
| 12   | Dispatchers (`Default`, `IO`, `limitedParallelism`, Loom 등)                                       |
| 14   | 공유 상태와 동시성 (`Mutex`, `Semaphore`, `Atomic*`)                                               |
| 15   | 코루틴 테스트 (`runTest`, `TestDispatcher`, `TestScope`)                                           |
| 16   | Channel                                                                                            |
| 17   | Select                                                                                             |
| 18   | Channel vs Flow (Hot/Cold 데이터 스트림)                                                           |
| 19   | Flow 기초와 특성                                                                                   |
| 20   | Flow의 동작 원리 이해                                                                              |
| 21   | Flow 빌더 (`flowOf`, `asFlow`, `channelFlow`, Reactive Streams)                                    |
| 22   | Flow 생명주기 연산자 (`onStart`, `onEach`, `catch`, `flowOn` 등)                                   |
| 23   | Flow 변환 및 터미널 연산자                                                                         |
| 24   | `SharedFlow`, `StateFlow`, `shareIn`, `stateIn`                                                    |
| 25   | Flow 활용 사례 (Appointment, MessagesService)                                                      |

## 실행 방법

JDK 25가 필요하며, Gradle toolchain이 foojay resolver를 통해 자동으로 맞춰 줍니다.

```bash
# 전체 검증 (컴파일, 테스트, 포맷 검사)
./gradlew clean check

# 테스트만 실행
./gradlew test

# 포맷 검사 / 적용
./gradlew ktfmtCheck
./gradlew ktfmtFormat
```

각 예제는 `main` 함수가 있는 파일을 IDE에서 실행하거나 `kotlin` 명령으로 실행할 수 있습니다.

일부 예제는 의도적으로 오래 실행되거나 많은 부하를 발생시키므로 주의해서 실행하세요.

## CI

`.github/workflows/test.yaml` 에서 `push` 및 수동 실행(`workflow_dispatch`) 시
`./gradlew clean check` 로 테스트와 포맷 검사를 수행합니다.

## References

- [Kotlin Coroutines: Deep Dive source code](https://github.com/MarcinMoskala/coroutines_sources)
- [Kotlin Coroutines 공식 문서](https://kotlinlang.org/docs/coroutines-overview.html)
