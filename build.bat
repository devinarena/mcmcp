@echo off 

setlocal
set OUTPUT_DIR="C:\Users\devin\Desktop\Development\Minecraft\test_server\plugins"

mvn clean package && COPY /Y target\*.jar %OUTPUT_DIR%
endlocal