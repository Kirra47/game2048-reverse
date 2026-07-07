# 2048 APK 逆向与 Mod

Peas Studio 早年开发的 2048 游戏（包名 `com.magicalstory.game2048`）在源码丢失后的逆向工程与功能增强项目。

## 项目背景

- 原版：MagicalStory / Peas Studio 出品，Android 原生 Java
- 原版撤回：只能撤回 **1 步**，且每走一步会覆盖上一快照
- 本项目：基于 apktool 解包修改，增加多步撤回、道具系统等

## 目录结构

```
逆向/
├── apktool/        # 可编辑的 smali 工程（主要改这里）
├── jadx/           # 反编译 Java 参考
├── verify-final/   # jadx 全量源码参考
└── build/          # 本地构建输出（不含 APK，需自行打包）
```

## 核心改动（Mod 版）

| 功能 | 原版 | Mod 版 |
|------|------|--------|
| 撤回历史 | 1 份快照 | 最多 5 步历史栈 |
| 撤回次数 | 无限但只能撤 1 步 | 默认 5 次 |
| 触发方式 | 棋盘触摸区 | 独立撤回按钮 |
| 道具 | 无 | DIY 方块、清除道具等 |

关键 smali 类：

- `b3/n.smali` — 游戏控制器
- `b3/u.smali` — 历史快照 `HistorySnapshot`
- `b3/i.smali` — 触摸 / 撤回交互
- `com/magicalstory/game2048/MainActivity.smali` — 主界面

## 构建（需本地 Android 工具链）

```bash
# 1. 修改 apktool/ 下的 smali 或资源
# 2. 重新打包
apktool b apktool -o build/game2048-mod-unsigned.apk

# 3. 对齐 + 签名（自行生成 keystore，勿提交仓库）
zipalign -v 4 build/game2048-mod-unsigned.apk build/game2048-mod-aligned.apk
apksigner sign --ks your.keystore --out build/game2048-mod.apk build/game2048-mod-aligned.apk
```

## 依赖工具

- [apktool](https://apktool.org/)
- [jadx](https://github.com/skylot/jadx)（仅参考，非必须）
- Android SDK `zipalign` / `apksigner`

## 许可说明

本项目为个人作品恢复与 Mod 研究用途。游戏版权归原开发者所有。
