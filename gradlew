#!/usr/bin/env sh

set -e

APP_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd -P)
DISTRIBUTION_URL="https://services.gradle.org/distributions/gradle-9.4.1-bin.zip"
GRADLE_USER_HOME="${GRADLE_USER_HOME:-$HOME/.gradle}"
GRADLE_HOME="$GRADLE_USER_HOME/wrapper/dists/gradle-9.4.1-bin/gradle-9.4.1"
ZIP_PATH="$GRADLE_USER_HOME/wrapper/dists/gradle-9.4.1-bin/gradle-9.4.1-bin.zip"

if [ ! -x "$GRADLE_HOME/bin/gradle" ]; then
  mkdir -p "$(dirname "$ZIP_PATH")"
  if [ ! -f "$ZIP_PATH" ]; then
    echo "Downloading Gradle 9.4.1..."
    curl -L "$DISTRIBUTION_URL" -o "$ZIP_PATH"
  fi
  unzip -q "$ZIP_PATH" -d "$(dirname "$GRADLE_HOME")"
fi

exec "$GRADLE_HOME/bin/gradle" -p "$APP_HOME" "$@"

