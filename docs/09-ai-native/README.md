# AI Native 资产

这里保存让 AI agent 稳定执行本项目流程的辅助资产。

## 子目录

- `skills/`：项目 skill 目录说明。
- `prompts/`：可复用提示词。
- `workflows/`：多步骤 AI 工作流。
- `context-packs/`：常见任务需要读取的最小上下文集合。

真正可触发的项目内 skill 定义在 `.codex/skills`。根目录 `skills/` 保存同一批 skills 的普通副本，便于查看、迁移和归档。

## Agent 规则

在修改需求、Story、行为规格、设计文档或测试前，AI agent 应先识别并遵循相关 workflow 或 skill。

