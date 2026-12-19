# SkinJoinFix

[English](README.md) · [全部版本](https://github.com/TestLA09/SkinJoinFix/releases) · [更新记录](CHANGELOG.md)

适用于 **Minecraft 26.3 + Fabric + SkinsRestorer 15.12.6** 的非官方服务端补丁。如果玩家进服后显示默认皮肤，执行 `/skin update` 能恢复，但重连后又变回默认皮肤，可以试用这个补丁。

## 选择一个版本

| 下载 | 进服恢复已保存的皮肤 | 管理员进服时的版本更新提示 |
| --- | --- | --- |
| [v1.1.0](https://github.com/TestLA09/SkinJoinFix/releases/download/v1.1.0/SkinJoinFix-1.1.0-26.3-SR15.12.6.jar) | 支持 | 隐藏 |
| [v1.0.0](https://github.com/TestLA09/SkinJoinFix/releases/download/v1.0.0/SkinJoinFix-1.0.0-26.3-SR15.12.6.jar) | 支持 | 保留 |

**v1.1.0 会隐藏所有 SkinsRestorer 进服版本提醒**，包括今后可能发布的兼容更新。后台检查、控制台输出与其他聊天消息照常保留。请留意[上游发布页](https://github.com/SkinsRestorer/SkinsRestorer/releases)。

## 安装与卸载

1. 停服，保留 [SkinsRestorer 15.12.6 Fabric 版](https://modrinth.com/plugin/skinsrestorer/version/15.12.6-fabric) 和它的依赖。
2. 移除旧的 SkinJoinFix，将上表中**一个**补丁 JAR 放到服务端的 `mods/`。客户端无需安装。
3. 开服，在加载列表中确认有 `skinjoinfix`。用已保存皮肤的账号连续重连两次，期间无需执行 `/skin update`，也可以让其他玩家确认外观。

卸载时停服，移除补丁并重启即可。**升级 MC 或 SkinsRestorer 之前请先移除补丁。** [官方 15.12.7](https://github.com/SkinsRestorer/SkinsRestorer/releases/tag/15.12.7) 已在 Fabric 26.4 上修复进服皮肤问题。

## 原理与范围

SkinsRestorer 在登录时生成带皮肤的玩家资料，服务端进入配置阶段时仍可能读取旧资料。补丁只在玩家名和 UUID 都相同且新资料有纹理时保留新资料。它不会代替玩家执行命令，也不会写入玩家存档。

测试环境为离线模式独立服务端、Fabric Loader 0.20.1、Java 25。未测试代理群组服或其他 MC 版本。若皮肤尚未保存、进服应用已关闭、下载失败或客户端覆盖了皮肤，仍需分别排查。

## 自行构建

使用 JDK 25。先运行一次 Fabric 26.3 服务端，确认有 `libraries/` 和 `versions/26.3/server-26.3.jar`，并把原版 `SkinsRestorer-Mod-Fabric-15.12.6.jar` 放在服务端 `mods/` 下。切换到需要的版本标签，在仓库根目录运行

```sh
java Build.java "你的服务端根目录路径"
```

脚本离线读取本地依赖，输出到 `build/libs/`，不会改动服务端。发布包包含补丁源码和许可证，Minecraft、Fabric 和 SkinsRestorer 需另行安装。

## 致谢与许可

感谢 [SkinsRestorer #2162](https://github.com/SkinsRestorer/SkinsRestorer/issues/2162) 的问题报告和 Meteor2333 在 [#2163](https://github.com/SkinsRestorer/SkinsRestorer/pull/2163) 中的修复。本项目由第三方独立维护。如遇补丁问题，请在[本仓库反馈](https://github.com/TestLA09/SkinJoinFix/issues)，附上版本和已隐去隐私信息的日志。

补丁代码与文档由 OpenAI Codex 生成，服主已在游戏中验证初始补丁。采用 [GPL-3.0-only](LICENSE) 许可。
