# 새벽까지 검을 돌려줘

세로형 안드로이드 선택형 스토리 게임. 첫 장면에서 견습 대장장이 민우는
경비대장 형서의 검을 수리한다. 정지 만화 컷으로 진행하고, 가죽끈을 묶은 위치에 따라 확대 컷의
검 모습이 달라진다. 대사와 선택지 영역은 장면 영역과 높이를 따로 사용한다.

## 빌드

Android SDK 35와 JDK 17 이상이 있는 환경에서 실행한다.

```sh
./gradlew :app:assembleDebug
```

APK는 `app/build/outputs/apk/debug/app-debug.apk`에서 찾을 수 있다.
