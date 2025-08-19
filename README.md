# SellerXAI Android 应用

这是一个使用最新Android技术构建的现代化应用项目。

## 🚀 技术特性

- **Kotlin** - 官方推荐的Android开发语言
- **Jetpack Compose** - 现代化的声明式UI框架
- **Material Design 3** - 最新的设计系统和组件
- **MVVM架构** - 清晰的分层架构模式
- **Hilt** - 依赖注入框架
- **Retrofit** - 网络请求库
- **Room** - 本地数据库
- **Coroutines** - 异步编程
- **Navigation Compose** - 导航组件

## 📱 应用功能

- 现代化的用户界面
- 响应式设计
- 深色/浅色主题支持
- 动态颜色支持（Android 12+）
- 导航系统
- 个人资料页面

## 🛠️ 开发环境要求

- Android Studio Hedgehog | 2023.1.1 或更高版本
- Android SDK 34
- Kotlin 1.9.20
- Gradle 8.2
- JDK 17

## 📁 项目结构

```
app/
├── src/main/
│   ├── java/com/sellerxai/app/
│   │   ├── MainActivity.kt          # 主活动
│   │   ├── SellerXAIApplication.kt  # 应用类
│   │   └── ui/
│   │       ├── screens/             # 页面
│   │       │   ├── HomeScreen.kt    # 主页
│   │       │   └── ProfileScreen.kt # 个人资料页
│   │       └── theme/               # 主题
│   │           ├── Color.kt         # 颜色定义
│   │           ├── Theme.kt         # 主题配置
│   │           └── Type.kt          # 字体样式
│   └── res/                         # 资源文件
└── build.gradle.kts                 # 应用构建配置
```

## 🚀 快速开始

1. 克隆项目到本地
2. 在Android Studio中打开项目
3. 同步Gradle文件
4. 运行应用到设备或模拟器

## 📦 依赖管理

项目使用Gradle Kotlin DSL进行依赖管理，主要依赖包括：

- **UI框架**: Jetpack Compose BOM 2023.10.01
- **架构组件**: ViewModel, LiveData, Navigation
- **依赖注入**: Hilt 2.48
- **网络**: Retrofit 2.9.0, OkHttp 4.11.0
- **数据库**: Room 2.6.1
- **异步**: Coroutines 1.7.3
- **图片加载**: Coil 2.5.0

## 🎨 设计系统

应用遵循Material Design 3规范，支持：

- 动态颜色（Android 12+）
- 深色/浅色主题
- 响应式布局
- 无障碍支持

## 🔧 构建配置

- 最低SDK版本: 24 (Android 7.0)
- 目标SDK版本: 34 (Android 14)
- 编译SDK版本: 34
- Java版本: 17

## 📝 开发规范

- 使用Kotlin进行开发
- 遵循MVVM架构模式
- 使用Compose构建UI
- 遵循Material Design设计规范
- 使用Hilt进行依赖注入

## 🤝 贡献指南

1. Fork项目
2. 创建功能分支
3. 提交更改
4. 推送到分支
5. 创建Pull Request

## 📄 许可证

本项目采用MIT许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 📞 联系方式

如有问题或建议，请通过以下方式联系：

- 创建Issue
- 发送邮件
- 提交Pull Request

---

**注意**: 这是一个演示项目，展示了现代Android开发的最佳实践。在实际生产环境中，请根据具体需求进行调整和优化。
