# 架构约定

Tabletop Game 是 Kotlin Multiplatform 项目，当前包含 shared 和 composeApp 两个模块。

## 模块职责

| 模块 | 职责 |
|---|---|
| shared | 平台无关的桌游领域模型、规则、会话状态和业务测试。 |
| composeApp | Compose Desktop 应用入口、桌面 UI、用户交互和展示状态。 |

## 依赖方向

composeApp 可以依赖 shared。shared 不依赖 composeApp，不引用 Compose UI 类型，不持有桌面窗口或平台 API。

## 领域优先

桌游规则优先进入 shared，并通过 commonTest 覆盖。UI 只绑定状态和事件，避免把回合、座位、玩家校验等规则写进 Composable。

## 平台扩展

新增 Android、iOS、Web 或后端目标时，先确认 shared 的公开模型是否足够稳定。平台特定代码只处理平台入口、存储、系统能力和 UI 适配。

