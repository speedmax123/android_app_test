@echo off
echo ========================================
echo SellerXAI Android 项目启动脚本
echo ========================================
echo.
echo 正在检查项目结构...
echo.

if not exist "app\build.gradle.kts" (
    echo 错误: 未找到 app\build.gradle.kts 文件
    echo 请确保项目结构完整
    pause
    exit /b 1
)

if not exist "settings.gradle.kts" (
    echo 错误: 未找到 settings.gradle.kts 文件
    echo 请确保项目结构完整
    pause
    exit /b 1
)

echo 项目结构检查完成！
echo.
echo 下一步操作:
echo 1. 在 Android Studio 中打开项目
echo 2. 等待 Gradle 同步完成
echo 3. 连接 Android 设备或启动模拟器
echo 4. 点击运行按钮
echo.
echo 项目技术栈:
echo - Kotlin + Jetpack Compose
echo - Material Design 3
echo - MVVM 架构
echo - Hilt 依赖注入
echo - Retrofit + Room
echo.
echo 按任意键退出...
pause > nul
