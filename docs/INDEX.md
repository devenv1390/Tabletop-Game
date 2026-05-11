# 文档总索引

这是 Tabletop Game 的 AI Native 文档地图。新 AI agent 接手项目时先读这里，再进入当前任务相关文档。

## 系统规则

- `00-system/README.md`：文档系统目标、运行原则和阅读顺序。
- `00-system/ai-native-workflow.md`：从需求入口到实现、验证和交付的默认流程。
- `00-system/agent-handoff.md`：Agent 接力、需求归档和交付汇报规则。
- `00-system/naming-and-status.md`：编号、文件命名、状态和中文内容规则。
- `00-system/index-maintenance.md`：索引维护规则。

## 产品与需求

- `00-product/_index/PRODUCT_INDEX.md`：Theme / Epic 导航。
- `00-product/themes/`：产品主题。
- `00-product/epics/`：Epic 文档。
- `00-product/glossary/README.md`：桌游领域术语表。
- `01-features/`：Feature 级需求文档。
- `01-features/_index/FEATURE_INDEX.md`：Feature 状态索引。
- `01-features/FEATURE_TEMPLATE.md`：Feature 文档模板。
- `02-stories/`：Story 级垂直交付切片。
- `02-stories/_index/STORY_INDEX.md`：Story 状态索引。
- `02-stories/STORY_TEMPLATE.md`：Story 文档模板。
- `02-stories/OUTPUT_CONTRACT.md`：Story 输出契约。

## 行为、设计与测试

- `03-behavior/`：BDD 行为规格和 Gherkin 文件。
- `03-behavior/_index/BEHAVIOR_INDEX.md`：行为场景索引。
- `04-design/architecture.md`：Kotlin Multiplatform 和 Compose Desktop 架构约定。
- `04-design/compose-ui-guidelines.md`：Compose UI 开发约定。
- `04-design/state-model.md`：状态建模规则。
- `05-testing/testing-strategy.md`：测试策略。
- `05-testing/story-decomposition.md`：Story 拆分规则。
- `05-testing/tdd-cycle-template.md`：TDD 循环模板。

## 治理与交付

- `06-decisions/`：架构决策记录。
- `06-decisions/_index/DECISION_INDEX.md`：ADR 索引。
- `06-decisions/ADR-0000-template.md`：ADR 模板。
- `07-release/`：发布检查和发布说明。
- `08-operations/`：Runbook 和长期知识库。

## AI Native 资产

- `09-ai-native/README.md`：AI Native 资产说明。
- `09-ai-native/context-packs/README.md`：常见任务的最小上下文清单。
- `09-ai-native/workflows/`：可复用工作流。
- `09-ai-native/prompts/`：可复用提示词。
- `09-ai-native/skills/README.md`：项目内 skill 说明。
- `.codex/skills/`：可被 Codex 触发的项目内 skills。
- `AGENTS.md`：所有 Agent 的仓库入口索引。
