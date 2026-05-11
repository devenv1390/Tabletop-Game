# Tabletop Game

Kotlin Multiplatform starter project for a tabletop game app. The repository is set up with shared game-domain code and a Compose Multiplatform desktop client.

## Project Structure

- `shared`: common Kotlin models and game-session logic, compiled for JVM and JavaScript.
- `composeApp`: Compose Desktop application that consumes the shared module.
- `.github/workflows/build.yml`: CI build that runs the Gradle verification task.

## Requirements

- JDK 17 or newer

## Local Build

```bash
./gradlew build
```

## Run Desktop App

```bash
./gradlew :composeApp:run
```
