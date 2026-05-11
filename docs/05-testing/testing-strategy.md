# 测试策略

## 测试金字塔

| 层级 | 默认测试 | 覆盖内容 |
|---|---|---|
| shared | commonTest | 领域模型、业务规则、纯函数和状态转换。 |
| composeApp | 手动验证 / UI 测试 | 桌面入口、点击交互、展示状态。 |
| build | Gradle build | 多模块编译和现有测试。 |

## 默认命令

```bash
./gradlew build
```

在只修改 shared 规则时，可以优先运行：

```bash
./gradlew :shared:allTests
```

## 质量门槛

- 没有验证证据时，不把 Story 标记为 `Accepted`。
- 业务规则必须有自动化测试。
- UI-only 改动如果不能自动化，必须记录手动验证步骤和剩余风险。

