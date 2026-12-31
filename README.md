# TTPod (天天动听) 7.6.1 Rebuild

## 项目简介
本项目是经典音乐播放器 **天天动听 (TTPod) 7.6.1 版本** 的重新编译与现代化修复版（当前发行版本：`v7.6.3`）。旨在让这款经典应用在现代 Android 设备及 Android Studio 环境中稳定运行，并全面恢复在线音乐、账号体系与主题体验。

## 下载
最新签名版 APK：[Releases](https://github.com/xlzhen-940218/ttpod/releases/latest)

## 核心进展
- **代码全量反混淆与重构**：将 JADX 反编译出的混淆代码全量还原为可读、可维护的 Java 源码，修复大量反编译导致的逻辑与生命周期错误。
- **环境适配**：全面支持最新版 Android Studio 与 Android 15/17 工具链编译（`compileSdkVersion 37` / `targetSdkVersion 37`），升级 Gradle 与依赖库。
- **深色模式与内置主题修复**：
    - 全面适配系统 Dark Mode（`values-night` 主题色与卡片/列表/个人信息页对比度修复）。
    - 修复全部内置 `.tsk` 主题的文字可读性与背景兼容问题，清理异常主题资源。
- **在线音乐与本地内置服务恢复**：
    - **在线模块打通**：首页 `ONLINE`（焦点推荐/精选歌单）、`RANK`（排行榜）、`LIBRARY`（曲库分类/二级频道）及在线搜索均已打通深层歌单详情与实际播放流程。
    - **本地音频流代理**：通过内置 `FakeHttpServer`（`NanoHTTPD`）接入可直连音源并提供带缓存与 `Range` 断点续传的本地 HTTP `/stream` 音频代理，解决老版播放器对现代 TLS 的兼容问题。
    - **内置本地账号系统**：新增 `LocalAuthService`，在 App 本地完整实现注册、登录、资料编辑、头像裁剪上传与持久化，无需依赖已停服的官方账号接口。
- **经典功能与现代系统兼容**：
    - **本地播放与音效**：保留本地音乐扫描、媒体库管理、动态歌词（`lrclib.net`）及经典十段均衡器与预设音效。
    - **现代 Android 权限与媒体适配**：适配 Android 11+ 分区存储、`<queries>` 包可见性、相册 `content://` 读取、`FileProvider` 拍照与运行时 `CAMERA` 权限申请，修复 `CropImageView` 裁剪确认后原生 `libhwui` 崩溃问题。

## 技术特性
- **编译配置**：`compileSdkVersion 37`、`minSdkVersion 23`、`targetSdkVersion 37`，当前版本 `7.6.3`（`versionCode 7630`）。
- **内置本地服务**：基于 `NanoHTTPD`（`127.0.0.1:18098`）承载在线音乐桥接、音频流代理与本地用户认证服务。
- **现代特性**：兼容 Android 11+ 分区存储、系统深色模式、FileProvider 及运行时权限模型。

## 预览截图
![排行页](rank_page.jpg)
![播放页歌词](play_page_lrc.jpg)

## 自动构建与发布
仓库内置 GitHub Actions 工作流 [`.github/workflows/release.yml`](.github/workflows/release.yml)，签名打包在 GitHub 上完成，无需本地出包。

- **触发方式**
    - 仅在推送 `v*` 版本标签（如 `v7.6.3`），或在 Actions 页面手动运行并填写 tag 时触发构建签名 APK 并创建 Release，同时产出两个版本（普通推送到 `main` 分支不再触发打包）：
        - `ttpod-full-release.apk`：完整版，内置 `assets/skin` 全套皮肤主题。
        - `ttpod-noskin-release.apk`：精简无皮肤版，不含 `assets/skin`，体积大幅缩小。
- **签名**：密钥文件不入库，由仓库 Actions secrets 还原后签名。
    - `KEYSTORE_BASE64`：JKS 文件的 base64 内容
    - `KEYSTORE_PASSWORD` / `KEY_PASSWORD`：密钥库与私钥口令
    - `KEY_ALIAS`：密钥别名
- **构建环境**：JetBrains JDK 21（`gradle/gradle-daemon-jvm.properties` 指定）、`platforms;android-37.0`、`build-tools` 36/37；构建完成后用 `apksigner` 校验签名。
- **本地构建（可选）**：`app/build.gradle` 从环境变量 `KEYSTORE_FILE`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD` 读取签名信息，未设置时产出未签名 APK。
- **密钥备份**：签名密钥请在仓库之外另行备份，丢失后无法用新包覆盖升级已安装的旧版本。

## 待办事项 (To-Do)
- [x] **主题与深色模式**：修复内置 `.tsk` 皮肤显示并完成系统 Dark Mode 适配。
- [x] **在线模块与内置账号**：打通 `ONLINE` / `RANK` / `LIBRARY` 深层播放链路及内置本地登录注册服务。
- [x] **头像裁剪与相机适配**：修复裁剪确认崩溃并适配现代 Android 拍照流程。
- [ ] **UI 细节打磨**：持续优化部分老旧位图与高分辨率屏幕下的视觉细节。
- [ ] **稳定性优化**：持续排查冷门页面与长尾功能的兼容性问题。

## 免责声明
本项目仅供技术交流与怀旧使用，软件版权归原开发商所有。请勿用于商业用途。
