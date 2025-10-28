#!/bin/bash
  set -euo pipefail
  shopt -s nullglob

  # --- Config ---
  BUILD="/Users/atchaya-ts475/Desktop/m_app/build"
  SRC_DIR="/Users/atchaya-ts475/Desktop/m_app/src/main/java"
  BUILD_CLASSES="/Users/atchaya-ts475/Desktop/m_app/build/classes"
  APP_DIR="/Users/atchaya-ts475/Desktop/m_app/build/app"
  LIB_DIR="$APP_DIR/WEB-INF/lib"
  MICK_LIB_DIR="/Users/atchaya-ts475/Downloads/MickNew/AdventNet/MickeyLite/lib"
  TMP_DIR="/Users/atchaya-ts475/Desktop/m_app/build/tmp_jars"
  JAR_NAME="app.jar"
  DIST_DIR="/Users/atchaya-ts475/Desktop/m_app/dist"
  WAR_NAME="app.war"

  # --- Setup ---
  rm -rf "${BUILD:?}"/*
  mkdir -p "$BUILD_CLASSES" "$LIB_DIR" "$TMP_DIR" "$DIST_DIR"



  # --- Optional classpath from Mickey libs ---
  C_PATH=""
  if [ -d "$MICK_LIB_DIR" ]; then
    C_PATH=$(find "$MICK_LIB_DIR" -type f -name '*.jar' -print0 | xargs -0 printf "%s:" || true)
    C_PATH=${C_PATH%:}
    echo "Using $(echo "$C_PATH" | tr ':' '\n' | wc -l) MickeyLite jars in classpath"
  else
    echo "Warning: MickeyLite libs not found at $MICK_LIB_DIR — compiling without external jars"
  fi

  # --- Check source directory ---
  if [ ! -d "$SRC_DIR" ]; then
    echo "Error: source directory not found: $SRC_DIR" >&2
    exit 1
  fi

  if ! find "$SRC_DIR" -name '*.java' -print -quit | grep -q .; then
    echo "No Java files found under $SRC_DIR — nothing to compile"
    exit 0
  fi

  # --- Compile sources ---
  echo "Compiling Java sources from $SRC_DIR → $BUILD_CLASSES ..."
  if [ -n "$C_PATH" ]; then
    find "$SRC_DIR" -name '*.java' -print0 | xargs -0 javac -d "$BUILD_CLASSES" -cp "$C_PATH"
  else
    find "$SRC_DIR" -name '*.java' -print0 | xargs -0 javac -d "$BUILD_CLASSES"
  fi

  CLASS_COUNT=$(find "$BUILD_CLASSES" -type f -name '*.class' | wc -l)
  echo "Generated $CLASS_COUNT class files"

  if [ "$CLASS_COUNT" -eq 0 ]; then
    echo "No .class files were generated — aborting"
    exit 1
  fi

  # --- Package everything into a single JAR in WEB-INF/lib ---
  echo "Creating $JAR_NAME ..."
  rm -f "$LIB_DIR/$JAR_NAME" || true
  jar cf "$TMP_DIR/$JAR_NAME" -C "$BUILD_CLASSES" .
  mv -f "$TMP_DIR/$JAR_NAME" "$LIB_DIR/$JAR_NAME"

  # --- Ensure webapp folder exists (if you have web resources, copy them before this script) ---
  if [ ! -d "$APP_DIR" ]; then
    echo "Warning: $APP_DIR does not exist. Creating empty app folder for WAR."
    mkdir -p "$APP_DIR"
  fi

  # If you keep your webapp sources in src/main/webapp, copy them into build/app before war:
  WEBAPP_SRC="src/main/webapp"
  if [ -d "$WEBAPP_SRC" ] && find "$WEBAPP_SRC" -type f -print -quit | grep -q .; then
    echo "Copying webapp files from $WEBAPP_SRC into $APP_DIR"
    cp -a "$WEBAPP_SRC/." "$APP_DIR/"
  fi

  # --- Create WAR from build/app and place in dist/ ---
  # Defensive check: ensure APP_DIR contains something
  if [ -z "$(find "$APP_DIR" -mindepth 1 -print -quit || true)" ]; then
    echo "Warning: $APP_DIR is empty — WAR will be created but may be empty."
  fi

  echo "Creating WAR: $DIST_DIR/$WAR_NAME"
  rm -f "$DIST_DIR/$WAR_NAME" || true
  jar cf "$DIST_DIR/$WAR_NAME" -C "$APP_DIR" .

  # --- Cleanup temporary files ---
  rm -rf "$TMP_DIR"

  echo "Done. Created $LIB_DIR/$JAR_NAME and $DIST_DIR/$WAR_NAME"
