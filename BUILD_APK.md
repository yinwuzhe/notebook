# 📦 APK 打包指南

本指南将帮助你生成笔记应用的 APK 文件，包括调试版和发布版。

## 🔑 签名配置

我已经在 `build.gradle.kts` 中添加了签名配置，使用默认的测试密钥：

```kotlin
signingConfigs {
    create("release") {
        storeFile = file("notebook.keystore")
        storePassword = "notebook123"
        keyAlias = "notebook"
        keyPassword = "notebook123"
    }
}
```

**注意**: 这是测试密钥，仅用于开发和测试。正式发布时请使用正式签名密钥。

## 🛠️ 生成 APK 的方法

### 方法一：使用 Android Studio GUI（推荐）

1. **打开项目** 在 Android Studio 中打开项目
2. **选择构建变体**
   - 点击左下角的 `Build Variants` 标签
   - 在 `Active Build Variant` 中选择：
     - `debug` - 调试版本（无需签名）
     - `release` - 发布版本（需要签名）

3. **生成 APK**
   ```
   Build -> Build Bundle(s) / APK(s) -> Build APK(s)
   ```

4. **查看生成的 APK**
   - APK 文件将生成在：`app/build/outputs/apk/`
   - 调试版：`app/build/outputs/apk/debug/app-debug.apk`
   - 发布版：`app/build/outputs/apk/release/app-release.apk`

### 方法二：使用 Gradle 命令行

#### 生成调试版 APK
```bash
./gradlew assembleDebug
```

#### 生成发布版 APK
```bash
./gradlew assembleRelease
```

#### 清理并重新构建
```bash
./gradlew clean assembleRelease
```

#### 仅构建特定变体
```bash
./gradlew assembleDebug assembleRelease
```

### 方法三：使用 Android Studio 的终端

在 Android Studio 的终端中执行：

```bash
# 生成调试版
./gradlew assembleDebug

# 生成发布版
./gradlew assembleRelease

# 查看所有可用任务
./gradlew tasks
```

## 📁 APK 文件位置

生成的 APK 文件位于：

```
app/build/outputs/apk/
├── debug/
│   ├── app-debug.apk          # 调试版 APK
│   └── output-metadata.json   # 调试版元数据
└── release/
    ├── app-release.apk        # 发布版 APK
    ├── app-release-unsigned.apk # 未签名发布版
    └── output-metadata.json   # 发布版元数据
```

## 🔧 构建配置说明

### 调试版配置
- **应用ID**: `com.example.notebook.debug`
- **版本名**: `1.0-DEBUG`
- **功能**: 支持调试，包含调试信息
- **大小**: 较大，包含调试符号

### 发布版配置
- **应用ID**: `com.example.notebook`
- **版本名**: `1.0`
- **优化**: 启用代码混淆和资源压缩
- **签名**: 使用测试密钥签名
- **大小**: 较小，经过优化

## ⚙️ 构建优化

发布版本启用了以下优化：

```kotlin
release {
    isMinifyEnabled = true      // 启用代码混淆
    isShrinkResources = true     // 启用资源压缩
    proguardFiles(...)          // 混淆规则文件
}
```

## 🚨 常见问题解决

### 问题 1: 签名错误
**错误信息**: `Keystore file not found`
**解决方案**: 创建测试密钥库

```bash
keytool -genkey -v -keystore notebook.keystore -alias notebook -keyalg RSA -keysize 2048 -validity 10000
```

### 问题 2: 构建失败
**解决方案**: 清理项目并重新构建

```bash
./gradlew clean
./gradlew assembleDebug
```

### 问题 3: 依赖冲突
**解决方案**: 检查依赖版本，同步 Gradle

```
File -> Sync Project with Gradle Files
```

### 问题 4: APK 文件过大
**解决方案**: 检查是否启用了优化
- 确认 `isMinifyEnabled = true`
- 确认 `isShrinkResources = true`

## 📋 验证 APK

### 安装测试
1. 将 APK 文件传输到 Android 设备
2. 在设备上安装 APK
3. 测试所有功能：
   - 创建笔记
   - 保存笔记
   - 查看笔记
   - 编辑笔记
   - 删除笔记

### 使用 ADB 安装
```bash
# 安装调试版
adb install app/build/outputs/apk/debug/app-debug.apk

# 安装发布版
adb install app/build/outputs/apk/release/app-release.apk

# 强制重新安装
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## 🔒 正式发布准备

正式发布前需要：

1. **创建正式密钥库**
   ```bash
   keytool -genkey -v -keystore my-release-key.keystore -alias my-alias -keyalg RSA -keysize 2048 -validity 10000
   ```

2. **更新签名配置**
   ```kotlin
   signingConfigs {
       create("release") {
           storeFile = file("my-release-key.keystore")
           storePassword = "your_secure_password"
           keyAlias = "my-alias"
           keyPassword = "your_secure_password"
       }
   }
   ```

3. **保护密钥库**
   - 不要将密钥库提交到版本控制
   - 使用环境变量存储密码
   - 备份密钥库文件

## 📊 APK 分析

使用 Android Studio 的 APK Analyzer：

```
Build -> Analyze APK...
```

可以查看：
- APK 文件大小组成
- 资源文件大小
- 依赖库大小
- 优化建议

## 🎯 下一步

1. **生成 APK** - 按照上述方法生成 APK
2. **测试安装** - 在设备上安装并测试功能
3. **优化大小** - 使用 APK Analyzer 分析并优化
4. **准备发布** - 创建正式签名配置

---

**祝你打包顺利！** 🎉