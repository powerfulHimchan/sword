# 새벽까지 검을 돌려줘

세로형 안드로이드 선택형 스토리 게임. 첫 장면에서 견습 대장장이 민우는
경비대장 형서의 검을 수리한다. 정지 만화 컷으로 진행하고, 가죽끈을 묶은 위치에 따라 확대 컷의
검 모습이 달라진다. 대사와 선택지 영역은 장면 영역과 높이를 따로 사용한다.

## 장면별 조작

새 장면을 구성할 때는 이야기 속 행동에 맞춰 연타, 타이밍 맞추기, 단서 찾기, 길게 누르기 등의 짧은 조작을 섞는다.
조작에 실패해도 결과에 따라 이야기가 이어진다.

- 밧줄은 한 번 당길 때마다 게이지가 12.5%p씩 차고, 부축하기는 2초간 계속 누르면 가득 찬다.
- 마지막으로 당기거나 부축하던 손을 뗀 뒤 0.1초가 지나면 초당 22%p씩 줄어든다. 첫 입력 전에는 기다릴 수 있고, 채웠던 게이지가 0이 되면 실패 장면으로 이어진다.
- 망치질은 눈금이 금빛 구간에 있을 때 누른다. 발자국은 화면에 보이는 자국과 같은 모양을 고른다.
- 대장간에서는 밀짚모자를 쓴 주민이 등을 돌려 안을 볼 때 이동한다. 다른 때에 누르면 민우가 들키는 장면으로 이어진다.
- 도장은 종이 위로 끌어 놓으면 찍힌다. 시간제한은 없으며 종이 밖에 놓으면 다시 시도할 수 있다.
- 시간제한이 있는 선택지는 5초 동안 표시한다. 일반 선택지에는 시간제한을 두지 않는다.
- 앱을 벗어난 시간은 제한 시간에 포함하지 않는다.

## 빌드

Android SDK 35와 JDK 17 이상이 있는 환경에서 실행한다.

```sh
./gradlew :app:assembleDebug
```

APK는 `app/build/outputs/apk/debug/app-debug.apk`에서 찾을 수 있다.

## 조작과 스토리 분기 테스트

JDK 17 이상에서 다음 명령으로 조작 판정과 모든 경로를 확인한다.

```bash
mkdir -p build/tests
javac -d build/tests app/src/main/java/com/powerfulhimchan/sword/{OpeningStory,RescueTimer,SceneAction}.java tests/*.java
java -ea -cp build/tests com.powerfulhimchan.sword.SceneActionTest
java -ea -cp build/tests com.powerfulhimchan.sword.OpeningRoutesTest
```
