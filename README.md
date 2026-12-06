# Minimal View Bobbing (Forge 1.8.9)

Removes the camera bob while walking but keeps the hand/item bob, like Lunar Client's Minimal View Bobbing.

## How it works

`EntityRenderer.setupCameraTransform` calls `setupViewBobbing` to bob the world camera.
`EntityRenderer.renderHand` calls it separately for the held item.
A Mixin `@Redirect` skips only the first call.

## Usage

- `/minimalbob` toggles it, `/minimalbob on` and `/minimalbob off` set it.
- The setting is saved to `config/minimalviewbobbing.cfg`.
- Vanilla **Options > Controls > View Bobbing** must be ON, otherwise the hand won't bob either.

## Build

Requires JDK 8.

1. Use Gradle 2.14.1 (the wrapper properties file points to it). If there is no `gradlew`,
   copy `gradlew`, `gradlew.bat` and `gradle/wrapper/gradle-wrapper.jar` from any Forge 1.8.9 MDK.
2. `./gradlew setupDecompWorkspace`
3. `./gradlew build` (jar is in `build/libs/`, use the one without `-sources`)
4. `./gradlew runClient` to test in the dev environment.

## Renaming the package

Replace `com.example.minimalbob` in `build.gradle`, the Java sources, the folder structure
and `mixins.minimalviewbobbing.json`.
