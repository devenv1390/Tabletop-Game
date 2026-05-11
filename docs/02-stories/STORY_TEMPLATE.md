# S000-story-name

## Status
Draft

## User Story

作为某类用户，我希望完成某个动作，以便获得某个结果。

## Scope

- 本 Story 包含的用户可见行为。

## Non-scope

- 本 Story 不处理的内容。

## BDD Scenarios

```gherkin
Scenario: 用户完成核心动作
  Given 初始状态
  When 用户执行动作
  Then 系统展示结果
```

## Acceptance Criteria

- [ ] 验收点 1。

## KMP / Compose Design Notes

- shared：领域规则、纯函数、平台无关模型。
- composeApp：桌面 UI、事件绑定、展示状态。

## TDD Plan

1. Red：为一个可观察行为写失败测试。
2. Green：写最少实现让测试通过。
3. Refactor：在测试绿色时清理命名、结构或重复。

## Test Matrix

| 层级 | 测试类型 | 覆盖内容 |
|---|---|---|
| shared | commonTest | 平台无关业务规则。 |
| composeApp | 手动或 UI 测试 | 桌面交互和展示状态。 |

## Traceability

- Feature：
- BDD：
- Tests：

