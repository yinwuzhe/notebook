# 📱 Notebook - 笔记应用

一个简洁优雅的 Android 笔记应用，使用 Kotlin + Jetpack Compose + Room 数据库开发。

## ✨ 功能特性

### 核心功能
- ✅ **创建笔记** - 快速创建新笔记，支持标题和内容
- ✅ **保存笔记** - 自动保存到本地数据库，数据持久化
- ✅ **读取笔记** - 查看所有已保存的笔记列表
- ✅ **查看详情** - 点击笔记查看完整内容
- ✅ **编辑笔记** - 随时修改笔记内容
- ✅ **删除笔记** - 删除不需要的笔记

### 扩展功能（计划中）
- 🔄 **微云同步** - 将笔记同步到腾讯微云
- 🔍 **搜索功能** - 快速搜索笔记内容
- 🏷️ **标签分类** - 为笔记添加标签和分类
- 📝 **富文本编辑** - 支持 Markdown 和富文本格式
- 📤 **导出分享** - 导出笔记为文本或 PDF

## 🏗️ 技术架构

### 技术栈
- **语言**: Kotlin
- **UI 框架**: Jetpack Compose
- **架构模式**: MVVM (Model-View-ViewModel)
- **数据库**: Room Database
- **异步处理**: Kotlin Coroutines + Flow
- **导航**: Navigation Compose
- **依赖注入**: 手动注入（未来可升级为 Hilt）

### 项目结构
```
com.example.notebook
├── data                    # 数据层
│   ├── local              # 本地数据源
│   │   ├── Note.kt       # 笔记实体
│   │   ├── NoteDao.kt    # 数据访问对象
│   │   └── NoteDatabase.kt # Room 数据库
│   └── repository         # 数据仓库
│       └── NoteRepository.kt
├── ui                     # UI 层
│   ├── components         # 可复用组件
│   │   └── NoteItem.kt
│   ├── screens            # 界面
│   │   ├── NoteListScreen.kt
│   │   ├── NoteDetailScreen.kt
│   │   └── AddEditNoteScreen.kt
│   ├── navigation         # 导航
│   │   └── NavGraph.kt
│   └── theme              # 主题
├── viewmodel              # ViewModel 层
│   └── NoteViewModel.kt
└── MainActivity.kt        # 主入口
```

## 🚀 快速开始

### 环境要求
- Android Studio Hedgehog (2023.1.1) 或更高版本
- JDK 11 或更高版本
- Android SDK 24 (Android 7.0) 或更高版本
- Gradle 8.0+

### 构建步骤

1. **克隆项目**
   ```bash
   git clone <repository-url>
   cd notebook
   ```

2. **打开项目**
   - 使用 Android Studio 打开项目
   - 等待 Gradle 同步完成

3. **同步依赖**
   - 点击 `File` -> `Sync Project with Gradle Files`
   - 或点击工具栏的 🐘 图标

4. **运行应用**
   - 连接 Android 设备或启动模拟器
   - 点击 `Run` 按钮 (▶️) 或按 `Shift + F10`

### 主要依赖

```kotlin
// Jetpack Compose
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.material3:material3")
implementation("androidx.activity:activity-compose:1.12.0")

// Room 数据库
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// Navigation
implementation("androidx.navigation:navigation-compose:2.8.5")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0")
```

## 📖 使用说明

### 创建笔记
1. 在主界面点击右下角的 ➕ 按钮
2. 输入笔记标题和内容
3. 点击右上角的 ✓ 保存

### 查看笔记
- 在主界面点击任意笔记卡片即可查看详情

### 编辑笔记
1. 在笔记详情页点击右上角的 ✏️ 编辑按钮
2. 修改内容后点击 ✓ 保存

### 删除笔记
1. 在笔记详情页点击右上角的 🗑️ 删除按钮
2. 确认删除操作

## 📱 界面预览

### 主要界面
- **笔记列表** - 显示所有笔记，支持点击查看
- **笔记详情** - 显示完整的笔记内容和时间信息
- **添加/编辑** - 简洁的编辑界面，支持标题和内容输入

### 设计特点
- 🎨 Material Design 3 设计语言
- 🌓 支持深色模式
- 📐 响应式布局
- ✨ 流畅的动画效果

## 🔧 开发计划

详细的开发任务和进度请查看 [tasks.md](tasks.md)

### 当前状态
- ✅ 核心功能已完成
- 🚧 微云同步功能开发中
- 📋 更多扩展功能规划中

## 📝 数据模型

### Note 实体
```kotlin
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,           // 标题
    val content: String,         // 内容
    val createdAt: Long,         // 创建时间
    val updatedAt: Long          // 更新时间
)
```

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

### 开发规范
- 遵循 Kotlin 编码规范
- 使用有意义的变量和函数命名
- 添加必要的注释
- 保持代码整洁

## 📄 许可证

MIT License

## 👨‍💻 作者

Willie Yin

## 📞 联系方式

如有问题或建议，欢迎通过以下方式联系：
- 提交 Issue
- 发送邮件

---

**享受记录的乐趣！** ✍️