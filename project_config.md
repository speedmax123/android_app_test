# SellerXAI 项目配置说明

## 项目概述
这是一个使用最新Android技术构建的现代化应用项目，展示了当前Android开发的最佳实践。

## 技术栈配置

### 1. 构建工具
- **Gradle版本**: 8.2
- **Android Gradle Plugin**: 8.2.0
- **Kotlin版本**: 1.9.20
- **编译SDK**: 34 (Android 14)
- **最低SDK**: 24 (Android 7.0)
- **目标SDK**: 34 (Android 14)

### 2. 核心依赖版本
- **Jetpack Compose BOM**: 2023.10.01
- **Hilt**: 2.48
- **Retrofit**: 2.9.0
- **Room**: 2.6.1
- **Coroutines**: 1.7.3
- **Navigation Compose**: 2.7.5

### 3. 架构模式
- **MVVM**: Model-View-ViewModel
- **Repository Pattern**: 数据访问层
- **Use Case Pattern**: 业务逻辑层
- **Dependency Injection**: Hilt

## 项目结构

```
android-sellerxai-demo/
├── app/                          # 应用模块
│   ├── build.gradle.kts         # 应用构建配置
│   └── src/main/
│       ├── java/com/sellerxai/app/
│       │   ├── MainActivity.kt  # 主活动
│       │   ├── SellerXAIApplication.kt # 应用类
│       │   ├── data/            # 数据层
│       │   │   ├── model/       # 数据模型
│       │   │   └── remote/      # 网络服务
│       │   ├── di/              # 依赖注入
│       │   ├── ui/              # 用户界面
│       │   │   ├── screens/     # 页面
│       │   │   └── theme/       # 主题
│       │   └── viewmodel/       # 视图模型
│       └── res/                 # 资源文件
├── build.gradle.kts             # 项目构建配置
├── settings.gradle.kts          # 项目设置
├── gradle.properties            # Gradle属性
└── README.md                    # 项目说明
```

## 配置说明

### 1. 应用ID
- 包名: `com.sellerxai.app`
- 应用名称: "SellerXAI"

### 2. 权限配置
- `INTERNET`: 网络访问权限
- `ACCESS_NETWORK_STATE`: 网络状态访问权限

### 3. 主题配置
- 支持深色/浅色主题
- 支持动态颜色 (Android 12+)
- Material Design 3 规范

### 4. 构建配置
- 启用Jetpack Compose
- 启用KSP注解处理
- 启用Hilt代码生成
- 启用ViewBinding

## 开发环境要求

### 必需软件
- Android Studio Hedgehog | 2023.1.1 或更高
- JDK 17 或更高
- Android SDK 34

### 推荐配置
- 内存: 16GB RAM
- 存储: 至少10GB可用空间
- 网络: 稳定的网络连接（用于依赖下载）

## 快速开始

### 1. 环境准备
```bash
# 确保已安装JDK 17
java -version

# 确保已安装Android SDK 34
sdkmanager "platforms;android-34"
```

### 2. 项目导入
1. 在Android Studio中选择"Open an existing project"
2. 选择项目根目录
3. 等待Gradle同步完成

### 3. 运行应用
1. 连接Android设备或启动模拟器
2. 点击运行按钮
3. 选择目标设备

## 常见问题

### 1. Gradle同步失败
- 检查网络连接
- 清理项目: `./gradlew clean`
- 重新同步: File -> Sync Project with Gradle Files

### 2. 编译错误
- 检查JDK版本是否为17
- 检查Android SDK版本是否为34
- 清理并重新构建项目

### 3. 运行时错误
- 检查设备API级别是否支持（最低24）
- 检查权限是否正确配置
- 查看Logcat日志

## 自定义配置

### 1. 修改应用ID
在 `app/build.gradle.kts` 中修改:
```kotlin
android {
    namespace = "your.package.name"
    defaultConfig {
        applicationId = "your.package.name"
    }
}
```

### 2. 修改最低SDK版本
```kotlin
android {
    defaultConfig {
        minSdk = 21 // 修改为所需版本
    }
}
```

### 3. 添加新依赖
在 `app/build.gradle.kts` 的 `dependencies` 块中添加:
```kotlin
implementation("group:artifact:version")
```

## 部署配置

### 1. 签名配置
在 `app/build.gradle.kts` 中添加:
```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("keystore.jks")
            storePassword = "your_store_password"
            keyAlias = "your_key_alias"
            keyPassword = "your_key_password"
        }
    }
    
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            isMinifyEnabled = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
}
```

### 2. 版本管理
```kotlin
android {
    defaultConfig {
        versionCode = 1
        versionName = "1.0.0"
    }
}
```

## 性能优化

### 1. 构建优化
- 启用Gradle构建缓存
- 启用并行构建
- 使用增量编译

### 2. 运行时优化
- 使用LazyColumn进行列表优化
- 启用Compose编译优化
- 使用适当的图片格式和大小

## 测试配置

### 1. 单元测试
- 使用JUnit 4
- 测试目录: `app/src/test/`

### 2. 集成测试
- 使用Espresso
- 测试目录: `app/src/androidTest/`

### 3. 运行测试
```bash
# 运行所有测试
./gradlew test

# 运行Android测试
./gradlew connectedAndroidTest
```

---

**注意**: 此配置文件会随着项目的发展而更新，请定期查看最新版本。
