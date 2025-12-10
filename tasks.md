# 📱 Notebook 笔记应用开发任务清单

## 项目信息
- **项目名称**: Notebook（笔记本应用）
- **技术栈**: Kotlin + Jetpack Compose + Room Database
- **架构模式**: MVVM (Model-View-ViewModel)
- **开发时间**: 预计 2.5-3 小时（核心功能）

---

## 🎯 核心功能需求

### 基础功能
- [x] 创建笔记 - 用户可以创建新的笔记，包含标题和内容
- [x] 保存笔记 - 将笔记持久化存储到本地数据库
- [x] 读取笔记 - 显示所有已保存的笔记列表
- [x] 查看笔记详情 - 点击笔记查看完整内容
- [x] 编辑笔记 - 修改已有笔记的内容
- [x] 删除笔记 - 删除不需要的笔记

---

## 📋 开发任务清单

### 阶段一：环境配置与依赖添加 ✅
- [x] 1.1 修改 `build.gradle.kts` 添加 Room 数据库依赖
- [x] 1.2 添加 ViewModel 和 Lifecycle 依赖
- [x] 1.3 添加 Navigation Compose 依赖
- [x] 1.4 添加 KSP 插件配置
- [ ] 1.5 同步 Gradle 配置（需要在 Android Studio 中手动同步）

**依赖清单**:
```kotlin
// Room 数据库
implementation("androidx.room:room-runtime:2.6.1")
implementation("androidx.room:room-ktx:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// ViewModel
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

// Navigation
implementation("androidx.navigation:navigation-compose:2.7.6")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
```

---

### 阶段二：数据层搭建 (Data Layer) ✅
- [x] 2.1 创建 `data/local/Note.kt` - 笔记实体类
  - 字段：id, title, content, createdAt, updatedAt
  - 使用 Room 注解 @Entity
  
- [x] 2.2 创建 `data/local/NoteDao.kt` - 数据访问对象
  - getAllNotes(): Flow<List<Note>>
  - getNoteById(id: Int): Note?
  - insertNote(note: Note)
  - updateNote(note: Note)
  - deleteNote(note: Note)
  
- [x] 2.3 创建 `data/local/NoteDatabase.kt` - Room 数据库
  - 配置数据库版本
  - 注册 Note 实体
  - 提供 NoteDao 实例
  
- [x] 2.4 创建 `data/repository/NoteRepository.kt` - 数据仓库
  - 封装数据操作
  - 提供统一的数据访问接口

---

### 阶段三：ViewModel 层 ✅
- [x] 3.1 创建 `viewmodel/NoteViewModel.kt`
  - 管理 UI 状态（笔记列表、当前笔记等）
  - 实现业务逻辑方法：
    - getAllNotes()
    - getNoteById(id: Int)
    - saveNote(note: Note)
    - updateNote(note: Note)
    - deleteNote(note: Note)
  - 使用 StateFlow 管理状态

---

### 阶段四：UI 组件开发 ✅
- [x] 4.1 创建 `ui/components/NoteItem.kt` - 笔记列表项组件
  - 显示标题
  - 显示内容预览（前2行）
  - 显示创建/修改时间
  - 支持点击事件
  
- [x] 4.2 创建 `ui/screens/NoteListScreen.kt` - 笔记列表界面
  - 使用 LazyColumn 显示笔记列表
  - 添加浮动按钮（FAB）用于创建新笔记
  - 空状态提示（无笔记时）
  
- [x] 4.3 创建 `ui/screens/AddEditNoteScreen.kt` - 添加/编辑笔记界面
  - TopAppBar（标题 + 保存按钮）
  - 标题输入框（TextField）
  - 内容输入框（多行 TextField）
  - 表单验证
  - 保存成功提示
  
- [x] 4.4 创建 `ui/screens/NoteDetailScreen.kt` - 笔记详情界面
  - TopAppBar（编辑 + 删除按钮）
  - 显示完整标题和内容
  - 显示创建和修改时间
  - 删除确认对话框

---

### 阶段五：导航配置 ✅
- [x] 5.1 创建 `ui/navigation/NavGraph.kt`
  - 定义路由常量
  - 配置导航图
  - 设置界面间跳转逻辑
  
- [x] 5.2 修改 `MainActivity.kt`
  - 集成 NavHost
  - 设置起始界面为笔记列表

---

### 阶段六：测试与优化 🚧
- [ ] 6.1 功能测试（需要在真机或模拟器上测试）
  - 创建笔记测试
  - 保存笔记测试
  - 读取笔记测试
  - 编辑笔记测试
  - 删除笔记测试
  - 应用重启后数据持久化测试
  
- [ ] 6.2 UI/UX 优化
  - 优化界面布局和间距
  - 添加加载状态
  - 添加错误处理
  - 优化动画效果
  - 适配深色模式
  
- [ ] 6.3 性能优化
  - 优化数据库查询
  - 优化列表滚动性能
  - 内存泄漏检查

---

## 🚀 扩展功能（后续开发）

### 功能一：微云同步功能 ☁️
**优先级**: 高  
**预计时间**: 2-3 天

#### 任务清单
- [ ] 7.1 微云 SDK 集成
  - [ ] 添加微云 SDK 依赖
  - [ ] 配置 AppKey 和权限
  - [ ] 初始化微云 SDK
  
- [ ] 7.2 用户认证
  - [ ] 实现微云登录界面
  - [ ] OAuth 授权流程
  - [ ] Token 管理和刷新
  - [ ] 登录状态持久化
  
- [ ] 7.3 数据同步逻辑
  - [ ] 创建 `CloudSyncRepository.kt`
  - [ ] 实现上传笔记到微云
  - [ ] 实现从微云下载笔记
  - [ ] 实现增量同步（只同步变更的笔记）
  - [ ] 冲突解决策略（本地优先/云端优先/手动选择）
  
- [ ] 7.4 同步状态管理
  - [ ] 添加同步状态字段到 Note 实体
    - syncStatus: NOT_SYNCED, SYNCING, SYNCED, CONFLICT
    - cloudId: 云端笔记ID
    - lastSyncTime: 最后同步时间
  - [ ] 实现同步状态 UI 指示器
  
- [ ] 7.5 UI 功能
  - [ ] 添加设置界面
    - 登录/登出微云账号
    - 自动同步开关
    - 同步频率设置
    - 同步网络设置（仅WiFi/移动网络）
  - [ ] 笔记列表添加同步状态图标
  - [ ] 添加手动同步按钮
  - [ ] 同步进度提示
  - [ ] 同步失败错误提示
  
- [ ] 7.6 后台同步
  - [ ] 使用 WorkManager 实现定期同步
  - [ ] 网络状态监听
  - [ ] 电量优化（低电量时暂停同步）
  
- [ ] 7.7 数据安全
  - [ ] 笔记内容加密（可选）
  - [ ] 安全传输（HTTPS）
  - [ ] 本地数据备份

#### 技术方案
```kotlin
// 微云同步数据模型
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val createdAt: Long,
    val updatedAt: Long,
    
    // 微云同步字段
    val cloudId: String? = null,
    val syncStatus: SyncStatus = SyncStatus.NOT_SYNCED,
    val lastSyncTime: Long? = null
)

enum class SyncStatus {
    NOT_SYNCED,   // 未同步
    SYNCING,      // 同步中
    SYNCED,       // 已同步
    CONFLICT      // 冲突
}
```

---

### 功能二：搜索功能
- [ ] 8.1 实现全文搜索
- [ ] 8.2 搜索历史记录
- [ ] 8.3 搜索结果高亮

---

### 功能三：笔记分类与标签
- [ ] 9.1 创建分类/标签实体
- [ ] 9.2 笔记与标签关联
- [ ] 9.3 按分类筛选笔记
- [ ] 9.4 标签管理界面

---

### 功能四：富文本编辑
- [ ] 10.1 支持 Markdown 语法
- [ ] 10.2 富文本编辑器
- [ ] 10.3 图片插入
- [ ] 10.4 代码高亮

---

### 功能五：笔记导出与分享
- [ ] 11.1 导出为文本文件
- [ ] 11.2 导出为 PDF
- [ ] 11.3 分享到其他应用
- [ ] 11.4 批量导出

---

### 功能六：提醒功能
- [ ] 12.1 为笔记设置提醒时间
- [ ] 12.2 通知推送
- [ ] 12.3 提醒管理

---

## 📊 数据模型设计

### Note 实体（核心版本）
```kotlin
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
```

### Note 实体（扩展版本 - 含微云同步）
```kotlin
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    
    // 微云同步字段
    val cloudId: String? = null,
    val syncStatus: SyncStatus = SyncStatus.NOT_SYNCED,
    val lastSyncTime: Long? = null,
    
    // 扩展字段
    val categoryId: Int? = null,
    val tags: String? = null, // JSON 格式存储标签
    val reminderTime: Long? = null,
    val isPinned: Boolean = false
)
```

---

## 🏗️ 项目结构

```
📦 com.example.notebook
 ┣ 📂 data                          # 数据层
 ┃ ┣ 📂 local                       # 本地数据源
 ┃ ┃ ┣ 📜 Note.kt                  # 笔记实体类
 ┃ ┃ ┣ 📜 NoteDao.kt               # 数据访问对象
 ┃ ┃ ┗ 📜 NoteDatabase.kt          # Room数据库
 ┃ ┣ 📂 remote                      # 远程数据源（微云）
 ┃ ┃ ┣ 📜 CloudSyncService.kt      # 微云同步服务
 ┃ ┃ ┗ 📜 CloudAuthManager.kt      # 微云认证管理
 ┃ ┗ 📂 repository                  # 数据仓库
 ┃   ┣ 📜 NoteRepository.kt        # 笔记仓库
 ┃   ┗ 📜 CloudSyncRepository.kt   # 云同步仓库
 ┣ 📂 ui                            # UI层
 ┃ ┣ 📂 screens                     # 界面
 ┃ ┃ ┣ 📜 NoteListScreen.kt        # 笔记列表界面
 ┃ ┃ ┣ 📜 NoteDetailScreen.kt      # 笔记详情界面
 ┃ ┃ ┣ 📜 AddEditNoteScreen.kt     # 添加/编辑笔记界面
 ┃ ┃ ┗ 📜 SettingsScreen.kt        # 设置界面（微云登录等）
 ┃ ┣ 📂 components                  # 可复用组件
 ┃ ┃ ┣ 📜 NoteItem.kt              # 笔记列表项组件
 ┃ ┃ ┗ 📜 SyncStatusIcon.kt        # 同步状态图标
 ┃ ┣ 📂 navigation                  # 导航
 ┃ ┃ ┗ 📜 NavGraph.kt              # 导航图
 ┃ ┗ 📂 theme                       # 主题
 ┣ 📂 viewmodel                     # ViewModel层
 ┃ ┣ 📜 NoteViewModel.kt           # 笔记视图模型
 ┃ ┗ 📜 SyncViewModel.kt           # 同步视图模型
 ┣ 📂 worker                        # 后台任务
 ┃ ┗ 📜 SyncWorker.kt              # 定期同步Worker
 ┗ 📜 MainActivity.kt               # 主Activity
```

---

## ✅ 验收标准

### 核心功能验收
- ✓ 用户可以创建新笔记
- ✓ 笔记能够保存到本地数据库
- ✓ 应用重启后笔记依然存在
- ✓ 用户可以查看所有笔记列表
- ✓ 用户可以查看笔记详情
- ✓ 用户可以编辑已有笔记
- ✓ 用户可以删除笔记
- ✓ UI 美观、操作流畅
- ✓ 无明显 Bug 和崩溃

### 微云同步功能验收
- ✓ 用户可以登录微云账号
- ✓ 笔记可以上传到微云
- ✓ 笔记可以从微云下载
- ✓ 多设备间笔记可以同步
- ✓ 同步状态清晰可见
- ✓ 网络异常时有友好提示
- ✓ 冲突处理合理
- ✓ 后台自动同步正常工作

---

## 📝 开发日志

### 2025-12-10
- [x] 创建项目开发计划
- [x] 编写 tasks.md 任务清单
- [x] 完成核心功能开发
  - [x] 配置项目依赖（Room、Navigation、ViewModel）
  - [x] 创建数据层（Note、NoteDao、NoteDatabase、NoteRepository）
  - [x] 创建 ViewModel 层（NoteViewModel）
  - [x] 创建 UI 组件（NoteItem）
  - [x] 创建界面（NoteListScreen、AddEditNoteScreen、NoteDetailScreen）
  - [x] 配置导航（NavGraph）
  - [x] 更新 MainActivity
  - [x] 创建 README.md 文档

---

## 🔗 相关资源

### 官方文档
- [Room 数据库](https://developer.android.com/training/data-storage/room)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)

### 微云 SDK
- [腾讯微云开放平台](https://www.weiyun.com/developer)
- 微云 SDK 文档（待补充具体链接）

---

## 📌 注意事项

1. **数据安全**: 确保用户笔记数据的安全性和隐私性
2. **性能优化**: 大量笔记时保持流畅性能
3. **错误处理**: 完善的错误提示和异常处理
4. **用户体验**: 简洁直观的操作流程
5. **代码质量**: 遵循 Kotlin 编码规范，保持代码整洁
6. **版本控制**: 及时提交代码，编写清晰的 commit 信息

---

**当前状态**: ✅ 核心功能开发完成，等待测试  
**下一步**: 
1. 在 Android Studio 中同步 Gradle
2. 在真机或模拟器上运行应用
3. 测试所有功能
4. 开始微云同步功能开发