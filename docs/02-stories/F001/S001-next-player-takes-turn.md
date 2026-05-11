# S001-next-player-takes-turn

## Status
Accepted

## User Story

作为桌游会话参与者，我希望点击下一回合后看到下一位玩家成为当前行动玩家，以便会话能按座位顺序推进。

## Scope

- 从有效会话读取当前行动玩家。
- 推进到下一位座位上的玩家。
- 在最后一位玩家后回到第一位玩家。
- 桌面 UI 通过按钮触发领域动作并展示结果。

## Non-scope

- 玩家管理。
- 回合历史。
- 自定义行动顺序。
- 规则插件。
- 持久化。

## BDD Scenarios

```gherkin
Scenario: 下一回合激活下一位玩家
  Given 一局包含多位玩家的桌游会话
  And 当前行动玩家是第一位玩家
  When 用户推进到下一回合
  Then 当前行动玩家变为第二位玩家

Scenario: 最后一位玩家后回到第一位玩家
  Given 一局包含多位玩家的桌游会话
  And 当前行动玩家是最后一位玩家
  When 用户推进到下一回合
  Then 当前行动玩家变为第一位玩家
```

## Acceptance Criteria

- [x] 从第一位玩家推进后，当前行动玩家变为第二位玩家。
- [x] 从最后一位玩家推进后，当前行动玩家变为第一位玩家。
- [x] 空玩家列表被领域模型拒绝。
- [x] 桌面 UI 绑定同一个领域动作，不单独实现回合规则。

## KMP / Compose Design Notes

- shared 负责会话、玩家、座位和回合流转规则。
- composeApp 负责展示当前会话，并把下一回合按钮绑定到 shared 的领域动作。
- UI 中显示的当前行动玩家来自会话状态，不复制额外业务状态。

## TDD Plan

1. Red：为按座位顺序推进回合写失败测试。
2. Green：实现下一回合状态转换。
3. Red：为最后一位玩家后回绕写失败测试。
4. Green：实现回绕逻辑。
5. Red：为空玩家列表写失败测试。
6. Green：加入领域校验。
7. Refactor：保持模型命名清晰，并让 UI 只消费公开状态。

## Test Matrix

| 层级 | 测试类型 | 覆盖内容 | 状态 |
|---|---|---|---|
| shared | commonTest | 下一回合切换到下一位玩家。 | Covered |
| shared | commonTest | 最后一位玩家后回到第一位玩家。 | Covered |
| shared | commonTest | 空玩家列表被拒绝。 | Covered |
| composeApp | build/manual | 桌面 UI 编译并绑定下一回合动作。 | Covered by build |

## Traceability

- Feature：F001 基础回合流转。
- BDD：B001、B002。
- Tests：`BoardGameSessionTest`。

