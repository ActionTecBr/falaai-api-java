@echo off
rem clean.bat - apaga os artefatos GERADOS do SDK java (exemplos + logs)
del /f /q "D:\ProjetoFalaAI\FalaAI\FalaAI_api\sdks\java\examples\*.java" 2>nul
del /f /q "D:\ProjetoFalaAI\FalaAI\FalaAI_api\sdks\java\examples\README.md" 2>nul
del /f /q "D:\ProjetoFalaAI\FalaAI\FalaAI_api\sdks\java\tests\e2e\logs\java_*.json" 2>nul
del /f /q "D:\ProjetoFalaAI\FalaAI\FalaAI_api\sdks\java\tests\e2e\logs\java_*.html" 2>nul
echo done
pause