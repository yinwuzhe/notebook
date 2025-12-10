# 🚀 快速开始指南

## 📋 前置条件

在开始之前，请确保你已经安装了：
- ✅ Android Studio Hedgehog (2023.1.1) 或更高版本
- ✅ JDK 11 或更高版本
- ✅ Android SDK (API 24+)

## 🔧 构建步骤

### 1. 同步 Gradle 依赖

打开项目后，Android Studio 会自动提示同步 Gradle。如果没有自动同步，请按照以下步骤操作：

**方法一：使用菜单**
```
File -> Sync Project with Gradle Files
```

**方法二：使用工具栏**
- 点击工具栏上的 🐘 (Gradle 图标)

**方法三：使用快捷键**
- macOS: `Cmd + Shift + O`
- Windows/Linux: `Ctrl + Shift + O`

### 2. 等待依赖下载

首次同步可能需要几分钟时间，因为需要下载以下依赖：
- Room 数据库 (2.6.1)
- Navigation Compose (2.8.5)
- ViewModel Compose (2.10.0)
- KSP 编译器插件

你可以在 Android Studio 底部的 "Build" 窗口查看进度。

### 3. 解决可能的问题

#### 问题 1: KSP 插件版本不匹配
如果遇到 KSP 版本问题，请检查 `gradle/libs.versions.toml` 中的版本：
```toml
ksp = "2.0.21-1.0.28"  # 确保与 Kotlin 版本匹配
```

#### 问题 2: Gradle 版本过低
如果提示 Gradle 版本过低，请更新 `gradle/wrapper/gradle-wrapper.properties`：
```properties
distributionUrl=https\://services.gradle.org/distributions/gradle-8.0-bin.zip
```

#### 问题 3: SDK 版本问题
确保已安装 Android SDK 36，可以在 SDK Manager 中下载：
```
Tools -> SDK Manager -> SDK Platforms -> Android 14.0 (API 36)
```

### 4. 运行应用

#### 使用模拟器
1. 点击 `Tools -> Device Manager`
2. 创建一个新的虚拟设备（推荐 Pixel 6 或更新的设备）
3. 选择系统镜像（API 24 或更高）
4. 启动模拟器
5. 点击 `Run` 按钮 (▶️) 或按 `Shift + F10`

#### 使用真机
1. 在手机上启用开发者选项和 USB 调试
2. 使用 USB 线连接手机到电脑
3. 在 Android Studio 的设备选择器中选择你的设备
4. 点击 `Run` 按钮 (▶️)

## ✅ 验证功能

应用启动后，请测试以下功能：

### 1. 创建笔记
- ✅ 点击右下角的 ➕ 按钮
- ✅ 输入标题和内容
- ✅ 点击 ✓ 保存
- ✅ 返回列表，确认笔记已创建

### 2. 查看笔记
- ✅ 点击列表中的任意笔记
- ✅ 查看完整内容和时间信息

### 3. 编辑笔记
- ✅ 在详情页点击 ✏️ 编辑按钮
- ✅ 修改内容
- ✅ 保存并返回
- ✅ 确认修改已生效

### 4. 删除笔记
- ✅ 在详情页点击 🗑️ 删除按钮
- ✅ 确认删除
- ✅ 返回列表，确认笔记已删除

### 5. 数据持久化
- ✅ 创建几条笔记
- ✅ 完全关闭应用（从最近任务中移除）
- ✅ 重新打开应用
- ✅ 确认笔记仍然存在

## 🐛 调试技巧

### 查看数据库内容

使用 Android Studio 的 Database Inspector：
```
View -> Tool Windows -> App Inspection -> Database Inspector
```

选择 `note_database`，可以查看 `notes` 表中的所有数据。

### 查看日志

在 Logcat 中过滤应用日志：
```
package:com.example.notebook
```

### 常见错误

#### 1. 应用崩溃
- 检查 Logcat 中的错误信息
- 确认所有依赖都已正确同步
- 清理并重新构建项目：`Build -> Clean Project` -> `Build -> Rebuild Project`

#### 2. 数据库错误
- 卸载应用重新安装（清除旧数据）
- 检查 Room 数据库配置是否正确

#### 3. UI 不显示
- 检查 Compose 预览是否正常
- 确认 Navigation 配置正确
- 查看 ViewModel 中的状态是否正确更新

## 📊 性能监控

### 使用 Android Profiler

```
View -> Tool Windows -> Profiler
```

可以监控：
- CPU 使用率
- 内存使用情况
- 网络活动
- 数据库查询性能

## 🎯 下一步

核心功能测试通过后，可以开始开发扩展功能：

1. **微云同步** - 参考 `tasks.md` 中的微云同步开发计划
2. **搜索功能** - 已在 NoteDao 中预留了搜索方法
3. **标签分类** - 扩展数据模型
4. **富文本编辑** - 集成 Markdown 编辑器

## 💡 提示

- 使用 `Ctrl + Shift + A` (macOS: `Cmd + Shift + A`) 快速搜索 Android Studio 的任何功能
- 使用 `Alt + Enter` (macOS: `Option + Enter`) 快速修复代码问题
- 使用 `Ctrl + B` (macOS: `Cmd + B`) 跳转到定义
- 使用 `Shift + F6` 重命名变量/类/文件

## 📞 获取帮助

如果遇到问题：
1. 查看 [README.md](README.md) 了解项目架构
2. 查看 [tasks.md](tasks.md) 了解开发进度
3. 检查 Android Studio 的 Build 输出
4. 查看 Logcat 日志

---

**祝你开发顺利！** 🎉