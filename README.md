# 새벽까지 검을 돌려줘

세로형 안드로이드 선택형 스토리 게임. 첫 장면에서 견습 대장장이 민우는
경비대장 형서의 검을 수리한다. 가죽끈을 묶은 위치에 따라 수리 동작과
검의 모습이 달라지고, 선택 결과를 다음 장면까지 보관한다.

## 빌드

Android SDK 35와 JDK 17 이상이 있는 환경에서 실행한다.

```sh
./gradlew :app:assembleDebug
```

APK는 `app/build/outputs/apk/debug/app-debug.apk`에서 찾을 수 있다.
