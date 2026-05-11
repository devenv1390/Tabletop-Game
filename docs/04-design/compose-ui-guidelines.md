# Compose UI 约定

## UI 职责

- 展示 shared 提供的状态。
- 将用户事件转换为领域动作。
- 保持 Composable 小而可读。
- 避免在 Composable 中实现复杂业务规则。

## 状态

- UI 状态应可从领域模型推导时，不重复存储。
- 跨多个 Composable 共享的状态应提升到共同父级。
- 长期业务状态优先建模在 shared。

## 交互

- 按钮、列表和状态标签应表达当前用户可以做什么。
- 用户动作失败时应有可见反馈。
- 后续增加复杂流程时，为 Loading、Empty、Error 状态保留明确 UI 分支。

## 测试

纯业务规则使用 shared commonTest。Compose 交互可在引入 UI 测试依赖后补充桌面或 multiplatform UI 测试。

