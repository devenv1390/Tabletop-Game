---
name: story-to-implementation-plan
description: 将 Story 文档转成具体 KMP / Compose 实现计划，包含模块、BDD 验收、TDD 循环和验证步骤。用于实现 Story 前生成开发计划。
---

# Story 到实现计划

## 目标

把一个 Story 转成决策完整的 KMP / Compose 开发计划。

## 先读文件

- 目标 Story 文档。
- 父级 Feature 文档。
- `docs/00-system/agent-handoff.md`
- `docs/04-design/architecture.md`
- `docs/04-design/compose-ui-guidelines.md`
- `docs/05-testing/testing-strategy.md`
- `docs/05-testing/tdd-cycle-template.md`

## 工作流

1. 识别用户可观察行为和验收标准。
2. 确认 UI 栈：shared domain / Compose Desktop / mixed。
3. 映射实现层级：UI、Domain、状态、测试。
4. 定义 BDD 验收测试目标。
5. 定义 TDD Red / Green / Refactor 循环。
6. 列出验证命令。
7. 说明需要更新的文档：Story 状态、行为索引、ADR、知识库、发布说明。

## 约束

- 能做垂直切片时，不规划横向技术任务。
- UI 技术不能泄漏到 shared 领域模型。
- BDD 不替代 unit test。
- 测试通过公开接口验证行为。

