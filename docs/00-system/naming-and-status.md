# 命名与状态规则

## 编号规则

| 类型 | 前缀 | 示例 |
|---|---:|---|
| Theme | T | T001 |
| Epic | E | E001 |
| Feature | F | F001 |
| Story | S | S001 |
| 决策记录 | ADR | ADR-0001 |
| 原始需求 | R | R001 |

## 文件命名

编号后使用小写短横线命名：

```text
T001-tabletop-session.md
E001-turn-management.md
F001-advance-turn.md
S001-advance-to-next-player.md
ADR-0001-shared-domain-first.md
R001-add-player-seating.md
```

Story 必须放在所属 Feature 目录下：

```text
02-stories/F001/S001-advance-to-next-player.md
```

## 状态值

- `Draft`：正在塑形，尚不适合拆解或开发。
- `Ready`：信息足够，可以进入下一步。
- `In Progress`：正在处理。
- `Blocked`：被依赖、决策或信息缺口阻塞。
- `Accepted`：已经按验收标准完成并验证。
- `Deferred`：明确延后。
- `Rejected`：明确不做。

## 状态字段

每个 Request、Theme、Epic、Feature、Story 都必须包含：

```md
## Status
Draft / Ready / In Progress / Blocked / Accepted / Deferred / Rejected
```

## 中文内容规则

- 正文使用中文。
- 编号、状态值、技术名词、测试工具名保持英文。
- Gherkin 可以使用英文关键字 `Given / When / Then`，步骤描述可用中文。
- 文件名使用英文短横线，便于工具处理。

