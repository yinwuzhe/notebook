# ⚡ 快速构建指南

## 🎯 立即开始

### 方法一：使用构建脚本（推荐）

1. **打开终端** 进入项目根目录
2. **使脚本可执行**（仅需一次）
   ```bash
   chmod +x build.sh
   ```
3. **构建 APK**
   ```bash
   # 构建调试版
   ./build.sh debug
   
   # 构建发布版
   ./build.sh release
   
   # 构建所有版本
   ./build.sh all
   ```

### 方法二：使用 Android Studio

1. **打开项目** 在 Android Studio 中
2. **同步 Gradle**（如果未自动同步）
   ```
   File -> Sync Project with Gradle Files
   ```
3. **构建 APK**
   ```
   Build -> Build Bundle(s) / APK(s) -> Build APK(s)
   ```

### 方法三：使用 Gradle 命令

```bash
# 构建调试版
./gradlew assembleDebug

# 构建发布版
./gradlew assembleRelease

# 清理并重新构建
./gradlew clean assembleRelease
```

## 📁 APK 文件位置

构建完成后，APK 文件位于：

```
app/build/outputs/apk/
├── debug/app-debug.apk          # 调试版（约 15-20MB）
└── release/app-release.apk      # 发布版（约 8-12MB）
```

## 🚀 快速测试

### 安装到设备

```bash
# 使用 ADB 安装
adb install app/build/outputs/apk/debug/app-debug.apk

# 或者使用构建脚本
./build.sh install debug
```

### 功能测试清单

- ✅ 创建新笔记
- ✅ 保存笔记
- ✅ 查看笔记列表
- ✅ 查看笔记详情
- ✅ 编辑笔记
- ✅ 删除笔记
- ✅ 应用重启后数据持久化

## 🔧 构建脚本命令

```bash
# 查看所有命令
./build.sh help

# 常用命令
./build.sh debug              # 构建调试版
./build.sh release            # 构建发布版
./build.sh all                # 构建所有版本
./build.sh clean              # 清理项目
./build.sh list               # 列出APK文件
./build.sh install debug      # 安装调试版到设备
```

## 📋 构建状态检查

### 检查依赖是否同步
```bash
./gradlew dependencies
```

### 检查构建配置
```bash
./gradlew buildEnvironment
```

### 查看可用任务
```bash
./gradlew tasks
```

## 🎉 成功标志

当看到以下信息时，表示构建成功：

```
BUILD SUCCESSFUL in 2m 30s
```

APK 文件将生成在指定目录，可以直接安装到设备进行测试。

---

**立即开始构建你的第一个 APK 吧！** 🚀