#!/bin/sh
APP_HOME=$( cd "${0%/*}" && pwd -P ) || exit 1
CLASSPATH=$APP_HOME/gradle/wrapper/gradle-wrapper.jar
if [ -n "$JAVA_HOME" ] ; then
    JAVACMD=$JAVA_HOME/bin/java
else
    JAVACMD=java
fi
exec "$JAVACMD" -Xmx64m -Xms64m -Dorg.gradle.appname=$(basename "$0") -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
