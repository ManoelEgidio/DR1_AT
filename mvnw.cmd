@echo off
setlocal

set MVN_VERSION=3.9.11
set BASE_DIR=%~dp0
set MAVEN_HOME=%BASE_DIR%.mvn\apache-maven-%MVN_VERSION%

if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
  if not exist "%BASE_DIR%.mvn" mkdir "%BASE_DIR%.mvn"
  powershell -NoProfile -ExecutionPolicy Bypass -Command ^
    "$version='%MVN_VERSION%'; $base='%BASE_DIR%'; $mvnDir=Join-Path $base '.mvn'; $archive=Join-Path $mvnDir ('apache-maven-' + $version + '-bin.zip'); $url='https://archive.apache.org/dist/maven/maven-3/' + $version + '/binaries/apache-maven-' + $version + '-bin.zip'; Invoke-WebRequest -Uri $url -OutFile $archive; Expand-Archive -LiteralPath $archive -DestinationPath $mvnDir -Force"
)

call "%MAVEN_HOME%\bin\mvn.cmd" %*
endlocal
