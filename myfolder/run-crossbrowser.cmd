@echo off
call "%~dp0mvnw.cmd" test -Dsurefire.suiteXmlFiles=CrossBrowserTesting.xml
