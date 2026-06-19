@echo off
chcp 65001 >nul
echo ==========================================
echo    花语阁 - 智能花卉选择系统 启动脚本
echo ==========================================

:: 检查Java
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] 未找到Java，请先安装JDK 8+
    pause
    exit /b 1
)

:: 编译打包
echo [STEP 1/3] Maven编译打包中...
call mvn clean package -DskipTests -q
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Maven编译失败
    pause
    exit /b 1
)
echo [OK] 编译完成

:: 启动
echo [STEP 2/3] 启动后端服务...
start "花语阁后端" java -jar target/wangshangchaoshi-0.0.1-SNAPSHOT.jar

:: 等待启动
echo [STEP 3/3] 等待服务启动...
timeout /t 8 /nobreak >nul

:: 打开浏览器
echo [OK] 服务已启动，正在打开浏览器...
start http://localhost:8080/wangshangchaoshi/front/front/index.html

echo ==========================================
echo    客户端首页：http://localhost:8080/wangshangchaoshi/front/front/index.html
echo    管理端地址：http://localhost:8080/wangshangchaoshi/admin/admin/dist/index.html
echo    按任意键关闭后端服务
echo ==========================================
pause >nul
taskkill /F /IM java.exe 2>nul