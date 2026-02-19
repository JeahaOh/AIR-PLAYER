# AIR-PLAYER

## 1. 프로젝트 개요 (Project Overview)

`AIR-PLAYER`는 **망분리/에어갭 등 네트워크 제한 환경**에서도 사용자가 **설치 없이 즉시 영상(MP4)을 재생**할 수 있도록 만든 **JavaFX 기반 단일 JAR 비디오 플레이어**

- **프로젝트명:** AIR-PLAYER
- **버전:** 1.1.0 (Multi-Platform Support)
- **지원 환경:**
  - Windows 10/11 (x64)
  - Apple Silicon MacOS
  - Java JDK21
- **주요 특징:**
  - 단일 JAR 파일로 배포 및 실행 가능
  - 외부 코덱 설치 없이 OS 네이티브 가속 활용
  - 4K/1080p MP4 재생 최적화

#### 목적
- 코덱 설치, 플레이어 설치, 패키지 배포 같은 번거로운 절차 없이 **단일 JAR로 즉시 실행**
- OS가 제공하는 **네이티브 코덱/가속**을 활용하여 **4K/1080p 재생을 안정적으로 처리**

#### 기획 목표(핵심 요구)
- **배포 단순화:** `java -jar`만으로 실행(설치/추가 구성 최소화)
- **멀티 플랫폼 지원:** Windows x64 + macOS Apple Silicon 동시 지원
- **외부 코덱 의존성 제거:** JavaFX Media 기반으로 OS 네이티브 기능 활용
- **고해상도 재생 안정성:** 종료 시 `MediaPlayer.dispose()`로 네이티브 리소스를 즉시 해제하여 메모리 누수/잔존 리소스 문제를 방지

#### 사용자 경험(UX) 원칙
- 실행 즉시 **전체 화면 재생**
- 마우스 UI 최소화, **키보드 단축키 중심 조작**
  - `SPACE` 재생/일시정지
  - `ESC` 종료
  - `← / →` 5초 뒤/앞 이동
- 리사이징 시 **영상 비율 유지** 및 검은 배경으로 시청 몰입도 확보

#### 빌드/패키징 전략(운영 관점)
- Gradle ShadowJar로 **Fat JAR(올인원 JAR)** 생성
- 대상 OS별 JavaFX 네이티브 라이브러리를 `runtimeOnly`로 포함하여
  **단일 결과물로 멀티 플랫폼 실행을 커버**하는 것을 목표로 함

---

## 빌드
```bash
./gradlew clean shadowJar
```

결과물:
- `build/libs/air-player-1.1.0-all.jar`

## 실행
```bash
java -jar build/libs/air-player-1.1.0-all.jar "영상파일경로"
```

예시:
```bash
java -jar build/libs/air-player-1.1.0-all.jar "/Users/name/Movies/movie.mp4"
```

Windows 예시:
```powershell
java -jar build/libs/air-player-1.1.0-all.jar "C:\Videos\movie.mp4"
```

## 단축키
- `SPACE` : 재생 / 일시정지
- `ESC` : 플레이어 종료
- `← / →` : 5초 뒤로/앞으로 이동

## 동작 방식
- JavaFX `MediaPlayer`를 사용하며, 종료 시 `dispose()`로 네이티브 리소스를 해제합니다.
- 전체 화면으로 시작하며, 화면 크기에 맞게 비율을 유지합니다.

## 문제 해결
네트워크 제한 환경에서 Gradle 다운로드가 실패하면, 로컬 Gradle zip을 지정해 사용하세요.

```bash
GRADLE_USER_HOME=.gradle ./gradlew clean
```
