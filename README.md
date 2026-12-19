# SkinJoinFix

[简体中文](README_CN.md) · [Releases](https://github.com/TestLA09/SkinJoinFix/releases) · [Changelog](CHANGELOG.md)

An unofficial, server-only patch for **Minecraft 26.3 · Fabric · SkinsRestorer 15.12.6**.
Use it if a saved skin appears after `/skin update` but disappears again on reconnect.

## Choose one JAR

| Download | Saved skins on join | Admin update message on join |
| --- | --- | --- |
| [v1.1.0](https://github.com/TestLA09/SkinJoinFix/releases/download/v1.1.0/SkinJoinFix-1.1.0-26.3-SR15.12.6.jar) | Restored | Hidden |
| [v1.0.0](https://github.com/TestLA09/SkinJoinFix/releases/download/v1.0.0/SkinJoinFix-1.0.0-26.3-SR15.12.6.jar) | Restored | Kept |

**v1.1.0 hides the SkinsRestorer version warning at every login**, including future releases. Background update checks, console output and other chat notices stay enabled. Check [upstream releases](https://github.com/SkinsRestorer/SkinsRestorer/releases) for updates.

## Install

1. Stop the dedicated server. Keep [SkinsRestorer 15.12.6 for Fabric](https://modrinth.com/plugin/skinsrestorer/version/15.12.6-fabric) and its dependencies installed.
2. Remove any older SkinJoinFix JAR, then put **one** patch JAR in the server's `mods/` directory. Clients need nothing.
3. Start the server. Check for `skinjoinfix` in the mod list. Reconnect twice with a saved skin, without running `/skin update`. Ask another player to verify the skin.

To uninstall, stop the server, remove the patch and restart. **Remove it before upgrading Minecraft or SkinsRestorer.**
[Upstream 15.12.7](https://github.com/SkinsRestorer/SkinsRestorer/releases/tag/15.12.7) includes a join fix for Fabric 26.4.

## What it changes

SkinsRestorer resolves a textured profile during login. The server can still hold the previous profile when it switches to configuration. The patch keeps the resolved profile only when the name and UUID match and textures are present. It never issues a command or writes player data.

Tested on a dedicated offline-mode server with Fabric Loader 0.20.1 and Java 25. No testing on proxy networks or other Minecraft versions. A missing saved skin, disabled join application, failed texture download or client skin override can still cause default skins.

## Build from source

Use JDK 25. Start a Fabric 26.3 server once so it has `libraries/` and `versions/26.3/server-26.3.jar`. Place the unmodified `SkinsRestorer-Mod-Fabric-15.12.6.jar` in its `mods/` directory. From the repository root run

```sh
java Build.java "/path/to/fabric-server"
```

The build reads local dependencies offline and writes the JAR to `build/libs/`. It does not modify your server. To build a specific release, check out its tag first. The release JAR includes the patch sources and license. Minecraft, Fabric and SkinsRestorer are separate dependencies.

## Credits and license

Based on the diagnosis in [SkinsRestorer #2162](https://github.com/SkinsRestorer/SkinsRestorer/issues/2162) and the fix by Meteor2333 in [#2163](https://github.com/SkinsRestorer/SkinsRestorer/pull/2163). This independent project is unaffiliated with the SkinsRestorer team. Please report patch-specific issues [here](https://github.com/TestLA09/SkinJoinFix/issues) with version details and a redacted log.

The patch code and documentation were generated with OpenAI Codex. The server owner tested the original patch in game. [GPL-3.0-only](LICENSE).
