---
name: doc-system-maintainer
description: 维护本仓库的 AI Native 中文文档系统。用于在需求、Story、BDD、设计决策、测试或发布状态变化后，更新索引、ADR、发布文档和长期知识库。
---

# 文档系统维护者

## 目标

随着项目需求增长，保持文档系统一致、可追踪、可继续交给 AI 接手。

## 先读文件

- `docs/00-system/index-maintenance.md`
- `docs/00-system/naming-and-status.md`
- `docs/00-system/agent-handoff.md`
- `docs/INDEX.md`

## 工作流

1. 识别发生变化的对象：Request、Theme、Epic、Feature、Story、BDD 场景、测试、ADR、发布说明或知识库。
2. 先更新源文档。
3. 再更新相关索引。
4. 行为、测试或验收状态变化时，更新行为索引和测试记录。
5. 只有会影响未来工作的长期决策才创建 ADR。
6. 只有可复用事实、坑点、约定才进入知识库。
7. 汇报更新了哪些源文档和索引。

## 约束

- 索引不复制完整需求。
- 没有验证证据时，不把工作标记为 `Accepted`。
- 能做垂直用户切片时，不创建横向技术 Story。
- BDD 语言保持用户可见、UI 技术无关。
- 正文使用中文，技术名词和状态值可保留英文。

