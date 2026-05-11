# E001-turn-management

## Status
Accepted

## Theme

T001 桌游会话基础。

## Goal

为桌游会话提供可预测的回合顺序，让桌面客户端能显示当前行动玩家，并在用户请求时切换到下一位玩家。

## Included Features

- F001 基础回合流转。

## Business Rules

- 回合按座位顺序前进。
- 最后一位玩家行动后，下一回合回到第一位玩家。
- 会话必须至少包含一位玩家。
- 当前行动座位必须存在。

## Completion Evidence

- 当前 shared 业务测试覆盖下一回合前进和末尾回绕。
- 当前桌面客户端可以触发下一回合动作并显示当前行动玩家。

