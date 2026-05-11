# 索引维护规则

索引用来保证项目在需求数量增多后仍然可导航。

## 必须维护的索引

- 产品索引：`00-product/_index/PRODUCT_INDEX.md`
- Feature 索引：`01-features/_index/FEATURE_INDEX.md`
- Story 索引：`02-stories/_index/STORY_INDEX.md`
- 行为索引：`03-behavior/_index/BEHAVIOR_INDEX.md`
- 决策索引：`06-decisions/_index/DECISION_INDEX.md`

## 何时更新索引

发生以下变化时必须更新：

- Request 被接受、拒绝或升级为 Feature。
- Theme / Epic / Feature 被新增、改名、拆分、延期、接受或拒绝。
- Story 被生成、进入开发、阻塞或验收完成。
- BDD 场景被新增、改名、自动化或移除。
- ADR 被新增、接受或废弃。

## 索引职责

索引只记录导航信息和状态，不复制完整需求。

推荐索引字段：

- 稳定编号。
- 标题。
- 父级。
- 状态。
- 相关链接。
- 简短备注。

如果索引内容和源文档冲突，以源文档为准，并立即修正索引。

