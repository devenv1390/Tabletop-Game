# shared Agent Index

**Parent:** `../AGENTS.md`

shared 是平台无关领域模块。修改前先读根目录 Agent 索引和相关 docs。

## Required Reading

- `../docs/INDEX.md`
- `../docs/04-design/architecture.md`
- `../docs/04-design/state-model.md`
- `../docs/05-testing/testing-strategy.md`

## Responsibilities

- 玩家、座位、会话、回合等桌游领域模型。
- 平台无关业务规则。
- 可通过 commonTest 验证的状态转换。

## Rules

- 不依赖 composeApp。
- 不引用 Compose UI 类型。
- 公开行为优先通过 commonTest 覆盖。
- 输入校验和领域不变量留在 shared。

## Commands

```bash
./gradlew :shared:allTests
./gradlew build
```

