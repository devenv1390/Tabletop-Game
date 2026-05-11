# Tabletop Game

Kotlin Multiplatform starter project for a tabletop game app. The repository is set up with shared game-domain code and a Compose Multiplatform desktop client.

## Project Structure

- `shared`: common Kotlin models and game-session logic, compiled for JVM and JavaScript.
- `composeApp`: Compose Desktop application that consumes the shared module.
- `docs`: AI Native development guidance, feature/story templates, design notes, testing strategy, and indexes for agents.
- `.codex/skills`: project-level Codex skills for document maintenance, story planning, and BDD/TDD development.
- `.github/workflows/build.yml`: CI build that runs the Gradle verification task.

## AI Native Development Docs

Start from `docs/INDEX.md` or `AGENTS.md` before changing requirements, stories, behavior specs, design docs, tests, or release notes. The docs define the workflow for Feature -> Story -> BDD/TDD implementation and the indexes agents must keep updated.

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
