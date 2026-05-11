# 系统说明

本目录定义 Tabletop Game 的 AI Native 文档系统。

这套系统用于支持 Kotlin Multiplatform 桌游应用的持续开发。它让 AI agent 能够稳定接收需求，拆分垂直 Story，推进 BDD/TDD 开发，并在项目增长时维护索引、决策和知识库。

## 运行原则

- 所有需求都必须能追踪到 Feature、Story、行为规格和测试。
- Feature 描述用户价值和业务范围。
- Story 是垂直交付切片，不是 UI、Domain、Data 这种横向技术任务。
- BDD 描述用户可观察行为。
- TDD 通过公开接口驱动实现。
- 共享业务规则优先放在 shared 模块。
- Compose UI 只负责呈现、交互和桌面入口编排。
- 索引是项目导航和状态管理的一部分，必须维护。

## AI 接手时的阅读顺序

1. `docs/INDEX.md`
2. `00-system/ai-native-workflow.md`
3. `00-system/agent-handoff.md`
4. `00-system/naming-and-status.md`
5. `09-ai-native/context-packs/README.md`
6. 当前任务相关的 Feature、Story、设计和测试文档。

