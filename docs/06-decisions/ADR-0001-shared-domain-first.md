# ADR-0001-shared-domain-first

## Status
Accepted

## Context

Tabletop Game 是 Kotlin Multiplatform 项目。当前已有 shared 领域模块和 Compose Desktop 客户端。桌游规则需要在未来平台扩展时保持一致，不能只写在桌面 UI 中。

## Decision

将平台无关的桌游领域模型和业务规则优先放入 shared。Compose Desktop 客户端只负责展示、事件绑定和桌面入口编排。

## Consequences

- shared 的行为可以通过 commonTest 在多个目标下验证。
- composeApp 可以更薄，减少 UI 与业务规则耦合。
- 新增平台目标时可以复用已有领域模型。
- UI-only 状态仍然可以留在 composeApp，但不能承载核心规则。

