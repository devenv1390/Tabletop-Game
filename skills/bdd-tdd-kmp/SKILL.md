---
name: bdd-tdd-kmp
description: 使用可执行 BDD 作为验收层、TDD Red-Green-Refactor 作为实现循环来推进 Kotlin Multiplatform / Compose Story 开发。
---

# KMP BDD + TDD 开发

## 目标

通过 BDD 验收和 TDD 实现循环完成 KMP / Compose Story。

## 先读文件

- 目标 Story 文档。
- `docs/00-system/agent-handoff.md`
- `docs/05-testing/testing-strategy.md`
- `docs/05-testing/tdd-cycle-template.md`
- `docs/04-design/architecture.md`
- Compose UI Story 读取 `docs/04-design/compose-ui-guidelines.md`。

## 工作流

1. 确认 Story 的 BDD 场景和验收标准。
2. 高价值用户流程补充或更新 Gherkin。
3. 通过公开接口写最小失败测试。
4. 写最少代码让测试通过。
5. 在测试绿色时重构。
6. 重复直到 Story 测试矩阵覆盖完毕。
7. 按需运行 shared tests、Gradle build 和手动桌面验证。
8. 只有当前验证通过后，才更新 Story 状态和追踪关系。

## 测试映射

- 业务规则：shared commonTest。
- 状态转换：shared commonTest。
- Compose 渲染或交互：引入 UI 测试后使用 Compose UI Test。
- 桌面体验：没有自动化前记录手动验证步骤。

## 约束

- BDD 不替代底层 TDD 测试。
- 不 mock 内部 helper。
- 测试为红时不重构。
- Gherkin 保持用户视角，不写 Compose 实现细节。

