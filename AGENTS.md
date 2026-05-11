# Tabletop Game Agent Index

本文件是 AI agent 接手 Tabletop Game 仓库时的入口索引。先读这里，再读 `docs/INDEX.md`。

## Project Overview

Tabletop Game 是 Kotlin Multiplatform 桌游应用。当前包含 shared 领域模块和 Compose Desktop 客户端。

## Required Reading

1. `docs/INDEX.md`
2. `docs/00-system/ai-native-workflow.md`
3. `docs/00-system/agent-handoff.md`
4. `docs/09-ai-native/context-packs/README.md`
5. 当前任务相关的 Feature、Story、设计和测试文档。

## Where To Look

| 任务 | 位置 | 说明 |
|---|---|---|
| 项目文档索引 | `docs/INDEX.md` | AI Native 文档总入口。 |
| 需求和 Feature | `docs/01-features/` | Feature 文档、模板和索引。 |
| Story 切片 | `docs/02-stories/` | 垂直交付切片和 Story 索引。 |
| BDD 行为 | `docs/03-behavior/` | 用户可观察行为规格。 |
| 架构和 UI 约定 | `docs/04-design/` | KMP、Compose 和状态建模规则。 |
| 测试策略 | `docs/05-testing/` | BDD/TDD 和验证规则。 |
| 项目内 skills | `.codex/skills/` | Codex 可触发的项目技能。 |
| shared 领域代码 | `shared/` | 平台无关模型、规则和 commonTest。 |
| 桌面 UI | `composeApp/` | Compose Desktop 入口和界面。 |

## Development Rules

- 优先把桌游业务规则放在 shared。
- composeApp 只负责桌面 UI、事件绑定和展示状态。
- Story 必须是垂直用户切片，不能是单独的技术层任务。
- 修改需求、Story、行为规格、设计、测试或发布文档时，同步更新相关索引。
- 没有验证证据时，不把 Feature 或 Story 标记为 `Accepted`。

## Commands

```bash
./gradlew build
./gradlew :shared:allTests
./gradlew :composeApp:run
```

