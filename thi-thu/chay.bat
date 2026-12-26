@echo off
chcp 65001 >nul
title Thi thu INT1332
cd /d "%~dp0"
where java >nul 2>nul || (echo Chua cai JDK hoac chua co java trong PATH. & pause & exit /b 1)
java May.java
pause
