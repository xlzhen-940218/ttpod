# TTPod (天天动听) 7.6.1 Rebuild

## 项目简介
本项目是经典音乐播放器 **天天动听 (TTPod) 7.6.1 版本** 的重新编译与修复版。旨在让这款曾经的经典应用能在现代 Android 开发环境（Android Studio）中重新焕发生命力，并修复已失效的在线服务。

## 下载
最新签名版 APK：[Releases](https://github.com/xlzhen-940218/ttpod/releases/latest)

## 核心进展
- **代码修复**：将 JADX 反编译出的伪代码重构为可运行的 Java 源代码，修复了大量反编译导致的逻辑错误。
- **环境适配**：全面支持最新版 Android Studio 编译，升级了 Gradle 插件及依赖库。
- **资源重构**：重新整理并还原了 `res` 资源文件，修复了部分 UI 布局及资源引用问题。
- **功能恢复与增强**：
    - **本地播放**：完美的本地音乐扫描、媒体库管理及播放体验。
    - **在线榜单**：通过内置 `FakeHttpServer` 适配，新增了排行榜数据展示（接入 QQ 音乐数据源）。
    - **动态歌词**：支持在线歌词搜索与动态显示，接入了 `lrclib.net` 等歌词库。
    - **经典音效**：完整保留并修复了经典的十段均衡器、低音增强及各类预设音效。

## 技术特性
- **编译配置**：采用 `compileSdkVersion 37`，兼容 `Android 15` 工具链。
- **接口模拟**：利用 `NanoHTTPD` 在本地构建 Mock 服务，解决了官方服务器关停导致的在线功能瘫痪。
- **现代特性**：适配了 Android 11+ 的分区存储访问权限。

## 预览截图
![排行页](rank_page.jpg)
![播放页歌词](play_page_lrc.jpg)

## 自动构建与发布
仓库内置 GitHub Actions 工作流 [`.github/workflows/release.yml`](.github/workflows/release.yml)，签名打包在 GitHub 上完成，无需本地出包。

- **触发方式**
    - 推送 `v*` 标签（如 `v7.6.1`），或在 Actions 页面手动运行并填写 tag：构建签名 APK 并创建 Release，产物为 `app-release.apk`。
    - 推送 `main`：只构建并上传 workflow artifact，不创建 Release。
- **签名**：密钥文件不入库，由仓库 Actions secrets 还原后签名。
    - `KEYSTORE_BASE64`：JKS 文件的 base64 内容
    - `KEYSTORE_PASSWORD` / `KEY_PASSWORD`：密钥库与私钥口令
    - `KEY_ALIAS`：密钥别名
- **构建环境**：JetBrains JDK 21（`gradle/gradle-daemon-jvm.properties` 指定）、`platforms;android-37.0`、`build-tools` 36/37；构建完成后用 `apksigner` 校验签名。
- **本地构建（可选）**：`app/build.gradle` 从环境变量 `KEYSTORE_FILE`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD` 读取签名信息，未设置时产出未签名 APK。
- **密钥备份**：签名密钥请在仓库之外另行备份，丢失后无法用新包覆盖升级已安装的旧版本。

## 待办事项 (To-Do)
- [ ] **主题系统**：进一步修复皮肤/主题的加载问题（已完成部分）。
- [ ] **UI 适配**：解决部分矢量图标及老旧位图资源在高分辨率设备上的显示问题。
- [ ] **稳定性优化**：持续清理 JADX 残留的冗余代码，修复潜在的内存泄漏和崩溃。

## 免责声明
本项目仅供技术交流与怀旧使用，软件版权归原开发商所有。请勿用于商业用途。
