#!/bin/bash

# 📦 Notebook APK 构建脚本
# 使用方法: ./build.sh [debug|release|clean|all]

set -e

# 颜色定义
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# 项目根目录
PROJECT_DIR="$(pwd)"
APK_DIR="$PROJECT_DIR/app/build/outputs/apk"

# 打印彩色信息
print_info() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# 检查 Gradle 包装器是否存在
check_gradle_wrapper() {
    if [ ! -f "gradlew" ]; then
        print_error "Gradle wrapper not found. Please run this script from project root."
        exit 1
    fi
    
    if [ ! -x "gradlew" ]; then
        print_info "Making gradlew executable..."
        chmod +x gradlew
    fi
}

# 清理项目
clean_project() {
    print_info "Cleaning project..."
    ./gradlew clean
    print_success "Project cleaned successfully"
}

# 构建调试版 APK
build_debug() {
    print_info "Building debug APK..."
    ./gradlew assembleDebug
    
    if [ -f "$APK_DIR/debug/app-debug.apk" ]; then
        print_success "Debug APK built successfully"
        echo "Debug APK location: $APK_DIR/debug/app-debug.apk"
        echo "File size: $(du -h "$APK_DIR/debug/app-debug.apk" | cut -f1)"
    else
        print_error "Debug APK not found. Build may have failed."
        exit 1
    fi
}

# 构建发布版 APK
build_release() {
    print_info "Building release APK..."
    
    # 检查签名配置
    if [ ! -f "notebook.keystore" ]; then
        print_warning "Test keystore not found. Creating one..."
        create_test_keystore
    fi
    
    ./gradlew assembleRelease
    
    if [ -f "$APK_DIR/release/app-release.apk" ]; then
        print_success "Release APK built successfully"
        echo "Release APK location: $APK_DIR/release/app-release.apk"
        echo "File size: $(du -h "$APK_DIR/release/app-release.apk" | cut -f1)"
    else
        print_error "Release APK not found. Build may have failed."
        exit 1
    fi
}

# 创建测试密钥库
create_test_keystore() {
    print_info "Creating test keystore..."
    
    # 使用 keytool 创建测试密钥库
    keytool -genkey -v -keystore notebook.keystore -alias notebook \
        -keyalg RSA -keysize 2048 -validity 10000 \
        -storepass notebook123 -keypass notebook123 \
        -dname "CN=Notebook Test, OU=Development, O=Notebook, L=City, ST=State, C=US"
    
    if [ -f "notebook.keystore" ]; then
        print_success "Test keystore created successfully"
    else
        print_error "Failed to create keystore"
        exit 1
    fi
}

# 列出 APK 文件
list_apks() {
    print_info "Available APK files:"
    
    if [ -d "$APK_DIR" ]; then
        find "$APK_DIR" -name "*.apk" -type f | while read apk; do
            size=$(du -h "$apk" | cut -f1)
            echo "  $apk ($size)"
        done
    else
        print_warning "No APK files found. Run build first."
    fi
}

# 安装 APK 到设备
install_apk() {
    local apk_type="$1"
    local apk_path=""
    
    if [ "$apk_type" = "debug" ]; then
        apk_path="$APK_DIR/debug/app-debug.apk"
    elif [ "$apk_type" = "release" ]; then
        apk_path="$APK_DIR/release/app-release.apk"
    else
        print_error "Invalid APK type: $apk_type"
        exit 1
    fi
    
    if [ ! -f "$apk_path" ]; then
        print_error "APK not found: $apk_path"
        print_info "Please build the APK first."
        exit 1
    fi
    
    print_info "Installing $apk_type APK to device..."
    adb install -r "$apk_path"
    
    if [ $? -eq 0 ]; then
        print_success "APK installed successfully"
    else
        print_error "Failed to install APK"
        print_info "Make sure:"
        print_info "1. Android device is connected"
        print_info "2. USB debugging is enabled"
        print_info "3. ADB is installed and working"
    fi
}

# 显示帮助信息
show_help() {
    echo "Notebook APK Build Script"
    echo ""
    echo "Usage: $0 [command]"
    echo ""
    echo "Commands:"
    echo "  debug      Build debug APK"
    echo "  release    Build release APK"
    echo "  all        Build both debug and release APKs"
    echo "  clean      Clean project"
    echo "  list       List available APK files"
    echo "  install    Install APK to connected device"
    echo "  help       Show this help message"
    echo ""
    echo "Examples:"
    echo "  $0 debug          # Build debug APK"
    echo "  $0 release        # Build release APK"
    echo "  $0 all            # Build both APKs"
    echo "  $0 install debug  # Install debug APK to device"
    echo ""
}

# 主函数
main() {
    local command="$1"
    local subcommand="$2"
    
    check_gradle_wrapper
    
    case "$command" in
        "debug")
            build_debug
            ;;
        "release")
            build_release
            ;;
        "all")
            build_debug
            build_release
            ;;
        "clean")
            clean_project
            ;;
        "list")
            list_apks
            ;;
        "install")
            if [ -z "$subcommand" ]; then
                print_error "Please specify APK type: debug or release"
                exit 1
            fi
            install_apk "$subcommand"
            ;;
        "help"|""|"-h"|"--help")
            show_help
            ;;
        *)
            print_error "Unknown command: $command"
            show_help
            exit 1
            ;;
    esac
}

# 运行主函数
main "$@"