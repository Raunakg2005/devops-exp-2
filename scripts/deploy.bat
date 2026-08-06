@echo off
REM ---------------------------------------------------------------------------
REM Deploy stage for the Jenkins CI/CD pipeline (DevOps Lab Experiment 3).
REM Publishes the freshly built jar to a versioned release folder and then runs
REM a smoke test so the pipeline fails if the deployed artifact does not start.
REM Usage:  deploy.bat <build-number>
REM ---------------------------------------------------------------------------
setlocal ENABLEEXTENSIONS
set BUILD=%1
if "%BUILD%"=="" set BUILD=local

set ARTIFACT=target\devops-exp-2.jar
set RELEASE_DIR=deploy\releases
set RELEASE=%RELEASE_DIR%\devops-exp-2-build-%BUILD%.jar
set CURRENT=deploy\devops-exp-2-current.jar

echo ---------------------------------------------------------------
echo  DEPLOY  build #%BUILD%
echo ---------------------------------------------------------------

if not exist "%ARTIFACT%" (
    echo ERROR: build artifact "%ARTIFACT%" not found - run the Build stage first.
    exit /b 1
)

if not exist "%RELEASE_DIR%" mkdir "%RELEASE_DIR%"
copy /Y "%ARTIFACT%" "%RELEASE%" >nul
copy /Y "%ARTIFACT%" "%CURRENT%" >nul
echo Published %ARTIFACT% -^> %RELEASE%

echo Running smoke test on the deployed artifact...
java -jar "%CURRENT%" Production
if errorlevel 1 (
    echo Smoke test FAILED - the deployed artifact did not run correctly.
    exit /b 1
)

echo Deploy stage complete - artifact published to %RELEASE_DIR% and verified.
endlocal
