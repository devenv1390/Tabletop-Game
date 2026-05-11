---
name: feature-to-stories
description: 将 Feature 文档拆解为本项目 KMP AI Native 流程中的垂直 Story Markdown 文档。用于用户提供 Feature 后要求拆 Story、需求切片或继续推进开发准备。
---

# Feature 拆 Story

## 目标

根据一个 Feature 文档，生成可实现、可测试、可验收的 Story 文档。

## 先读文件

- `docs/00-system/agent-handoff.md`
- `docs/02-stories/OUTPUT_CONTRACT.md`
- `docs/05-testing/story-decomposition.md`
- `docs/00-system/naming-and-status.md`
- 目标 Feature 文档。
- 如果存在，父级 Theme 或 Epic 文档。

## 工作流

1. 提取 Theme、Epic、Feature id、目标、用户价值、用户流程、范围、状态、业务规则、验收标准、BDD 场景、约束和 UI 栈。
2. 按顺序拆分垂直 Story：主流程、校验、空状态、加载态、错误态、边界、可访问性、增强项。
3. 使用 `docs/02-stories/STORY_TEMPLATE.md` 为每个切片创建 Story 文档。
4. Story 放在 `docs/02-stories/<FeatureId>/` 下，编号在 Feature 内递增。
5. 每个 Story 至少包含 BDD 场景、验收标准、KMP / Compose 设计说明、TDD 计划、测试矩阵和追踪关系。
6. 更新 Story 索引和行为索引；如果无法直接编辑，输出精确的索引更新内容。
7. 汇报 Feature 验收标准覆盖情况。

## 拆分规则

需要拆分：

- 一个 Story 有多个用户结果。
- 一个 Story 需要多个主要 BDD 场景。
- 一个 Story 混合无关状态。
- 一个 Story 无法在 1-3 天完成。

可以保持一个 Story：

- UI、Domain、测试都服务同一个用户可观察结果。
- 拆开后 BDD 场景不完整。

