# Skill 目录

项目内 Codex skills 存放在 `.codex/skills`。

项目根目录下的 `skills/` 保存同一批 skills 的普通副本，便于查看、迁移和归档。实际触发时优先使用 `.codex/skills`。

## 可用 Skills

| Skill | 用途 |
|---|---|
| doc-system-maintainer | 维护索引、追踪矩阵、ADR、发布文档和长期知识。 |
| feature-to-stories | 把 Feature 文档拆成垂直 Story 文档。 |
| story-to-implementation-plan | 把 Story 转成具体 KMP / Compose 实现计划。 |
| bdd-tdd-kmp | 用 BDD 和 TDD 循环推进 KMP / Compose Story 实现。 |

## 使用方式

当你要求 AI 维护文档系统或推进开发流程时，直接点名这些 skill。如果 skill 没有自动加载，就让 AI 读取对应的 `SKILL.md`。

