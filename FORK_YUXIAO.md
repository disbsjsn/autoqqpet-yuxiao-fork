# 鱼小 fork 版说明

原项目：Juwan-Hwang/Autoqqpet，源码按 PolyForm Noncommercial License 1.0.0 公开，仅限非商业。原作者 Juwan Hwang，作者已说明不再积极维护，源码按现状提供。

本 fork 改了什么（2026-11-27）：
- 包名按作者 README 要求改成自己的：applicationId `com.juwanh.autoqqpet` → `com.yuxiao.autoqqpet`，广播权限与 Store.MODULE_PKG 同步改，应用名改为“Autoqqpet·鱼小版”，版本 2.2.1-yuxiao1（versionCode 66）。代码包名 namespace 不动。LICENSE.md 原样保留。
- 新增 QQ加速等级：`pet/QqLevel.kt`（会员倍率计算器，普通 1.0、VIP1 1.2、SVIP10三星 3.9、年费SVIP10三星 4.5，SVIP 移动在线 +1.0 天），设置键 `level_boost_on` / `level_vip`，RunnerConfig、SideTasks 每天提醒一次，设置页“每日白捡”里可开提醒、选会员档位。附单元测试 `QqLevelTest.kt`（已在本地 kotlinc 单独编译通过，2 个测试 OK）。
- 诚实说明：QQ等级活跃天由腾讯按在线时长 + 会员倍率结算，模块不能直接改活跃天，没有可用的宠物协议命令。本功能只做倍率计算 + 每日提醒去等级页设移动在线 / 领加速，保活保持 QQ 在线满 2 小时是加速成立的前提。
- compileSdk 由 37 改为 36、buildToolsVersion 34.0.0：代码没用 API 37 专属接口，这样在没有 API 37 平台的环境也能编；targetSdk 仍是 34，minSdk 26。

怎么编译出 APK（推荐）：
1. 在 GitHub 上新建一个公开/私有仓库，把这份源码推上去（仓库自带 .github/workflows/build.yml）。
2. 推送后 GitHub Actions 自动跑单元测试并打 release 包，在 Actions 的 Artifacts 里下载 `autoqqpet-apk`。
3. 先卸载官方版 Autoqqpet（签名不同、包名不同，不能直接覆盖；卸载会清掉模块自己的设置），再装 fork 版，在 LSPosed 里重新勾选作用域 com.tencent.mobileqq。

本地编译失败记录：本机沙箱里 Gradle 守护进程的 Java 联网会被代理重置（curl 能通，Java 的 HTTPS 走代理会 Connection reset），所以本地没编出 APK，不是源码问题。QqLevel.kt 已单独用 kotlinc 编译 + JUnit 测试通过。
