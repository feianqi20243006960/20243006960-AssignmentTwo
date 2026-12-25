# Whack-A-Mole — COMPX202/Y05853 Assignment Two

An Android (Java) implementation of the Whack-A-Mole game specified in
*Assignment Two: Android, UML, and Design Patterns*.

- **Student:** 费安琪 — 20243006960
- **Repository name required by the brief:** `20243006960-AssignmentTwo`
- **Language:** Java
- **Minimum SDK:** 24 (Android 7.0)
- **Compile / target SDK:** 34
- **Gradle / Android Gradle Plugin:** 8.7 / 8.5.2

The four screens follow the XML layout diagrams in Appendix A, navigation
follows the state diagram in Appendix C, and the Java classes follow the class
diagram in Appendix D.

## Screens

| Screen | Purpose |
| --- | --- |
| `MainActivity` | Shows the supplied banner and the **Play Game** / **Leaderboard** buttons. |
| `GameActivity` | Shows the 3 × 3 board, a 30-second countdown and the live score. |
| `PlayerActivity` | Displays the final score, accepts a name, and offers six avatar colours. |
| `LeaderboardActivity` | Displays the five best scores, highest first, with avatar, name and score. |

### Navigation

```text
MainActivity ── Play Game ──▶ GameActivity ── 30 s timer finishes ──▶ PlayerActivity
     ▲                              │                                      │
     │                         Back │                                 Submit │
     └──────────────────────────────┘                                      ▼
     ▲                                                              LeaderboardActivity
     │                                                                     │
     └──────────────────────────── Back ───────────────────────────────────┘
```

`PlayerActivity` is declared with `android:noHistory="true"` (Appendix E, item
3), and `GameLogic` finishes `GameActivity` when the round ends. The Back
button therefore returns to `MainActivity` rather than re-entering a finished
round or a submitted score.

## Game play

- A round lasts `GAME_DURATION = 30000` ms.
- One mole appears at a time, at a random hole other than the previous one.
- A mole stays up for `MOLE_DISPLAY_TIME = 1000` ms.
- Tapping a visible mole adds one point and hides it immediately. Tapping an
  empty hole costs nothing.
- The countdown ticks once per second and ends the round at zero.
- The mole loop is a `Handler.postDelayed` task, not a blocking loop
  (Appendix E, item 1).
- The countdown uses `CountDownTimer` (Appendix E, item 2).
- Purple is `#6750A4` (Appendix E, item 4).

## Classes

| Class | Responsibility |
| --- | --- |
| `GameLogic` | Owns the score, timer, mole loop, random hole selection and transition to `PlayerActivity`. |
| `Mole` | One hole: board index, `ImageView`, visibility, and image/accessibility update. |
| `Player` | Immutable name + avatar + score record. |
| `Leaderboard` | Singleton that keeps at most five players sorted by score. |

`GameLogic` adds two small methods beyond the class diagram for correctness:
`onMoleTapped()` handles a board tap, and `stopGame()` lets `GameActivity`
cancel the handler and timer when the activity is destroyed early. All methods
and fields named in Appendix D are present with their specified types and
signatures.

`PlayerActivity` validates that a name and an avatar colour were chosen before
submitting, then passes a `Player` to the shared `Leaderboard` singleton and
opens `LeaderboardActivity`.

## Project structure

```
20243006960-AssignmentTwo/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/assignmenttwo/
│       │   ├── MainActivity.java
│       │   ├── GameActivity.java
│       │   ├── PlayerActivity.java
│       │   ├── LeaderboardActivity.java
│       │   ├── GameLogic.java
│       │   ├── Mole.java
│       │   ├── Player.java
│       │   └── Leaderboard.java
│       └── res/
│           ├── drawable/                  # supplied banners, holes and avatars
│           ├── layout/activity_*.xml      # four Appendix A layouts
│           ├── mipmap-*/ic_launcher*.png  # launcher icon from the banner
│           └── values/                    # colours, strings, Material 3 theme
├── gradle/wrapper/
├── gradlew / gradlew.bat
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## Build and run

Requirements: JDK 17 and the Android SDK with API 34 installed.

1. Open the project folder in Android Studio.
2. Let Gradle sync (the wrapper downloads Gradle 8.7).
3. Run the `app` configuration on an API 24+ emulator or device.

From a terminal:

```bash
./gradlew assembleDebug
# debug APK: app/build/outputs/apk/debug/app-debug.apk
```

The project was built locally with JDK 17, Android SDK 34, Gradle 8.7 and
Android Gradle Plugin 8.5.2; `assembleDebug` completed successfully and
`lintDebug` reports no errors.

If `services.gradle.org` is slow or blocked on your network, change
`distributionUrl` in `gradle/wrapper/gradle-wrapper.properties` to
`https\://mirrors.cloud.tencent.com/gradle/gradle-8.7-bin.zip`. The
`distributionSha256Sum` already in that file still verifies the download.

## Submission checklist

1. Create an empty public GitHub or GitLab repository named
   `20243006960-AssignmentTwo`.
2. Add the remote to this local repository and push the `main` branch:

   ```bash
   git remote add origin https://github.com/<your-username>/20243006960-AssignmentTwo.git
   git push -u origin main
   ```

   Use the GitLab URL instead if you are submitting through GitLab. Do not add a
   README or `.gitignore` on the website when creating the empty repository,
   because those files already exist here.
3. Open the repository in a browser and confirm that the source files and the
   commit history are visible.
4. Submit the repository URL on Canvas.
