# composeApp Agent Index

**Parent:** `../AGENTS.md`

composeApp 是 Compose Desktop 客户端。修改前先读根目录 Agent 索引和相关 docs。

## Required Reading

- `../docs/INDEX.md`
- `../docs/04-design/architecture.md`
- `../docs/04-design/compose-ui-guidelines.md`
- `../docs/05-testing/testing-strategy.md`

## Responsibilities

- 桌面应用入口。
- Compose UI。
- 用户交互到 shared 领域动作的绑定。
- 展示状态、空状态、错误状态和用户反馈。

## Rules

- 不把复杂桌游规则写进 Composable。
- 可从 shared 状态推导的 UI 状态不要重复存储。
- UI 改动需要说明自动化或手动验证结果。

## Commands

```bash
./gradlew :composeApp:run
./gradlew build
```

