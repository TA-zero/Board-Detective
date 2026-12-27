#!/usr/bin/env bash
# 纯手工 APK 构建流水线：aapt2 → javac → d8 → 注入 dex → zipalign → apksigner
# Termux 直接 ./build.sh；桌面 Linux 可用 BT=... ANDROID_JAR=... 覆盖路径。
#
# 关于 android.jar：
#   aapt2 链接资源时使用的框架包必须包含 resources.arsc（完整 SDK 的 android.jar 才有）。
#   如果手上只有「纯 class」的 stub jar（很多 Termux 教程里给的就是这种），
#   脚本会自动改用 framework/fw-res.zip 里内置的框架资源表来链接，
#   而 javac / d8 仍然用你的 android.jar，不需要联网。
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"

if command -v aapt2 >/dev/null 2>&1; then
  BT="$(dirname "$(command -v aapt2)")"
else
  BT="${BT:-/opt/android/android-14}"
fi
AAPT2="$BT/aapt2"
ZIPALIGN="$BT/zipalign"
APKSIGNER="$BT/apksigner"
command -v aapt2 >/dev/null 2>&1 && AAPT2="aapt2"
command -v zipalign >/dev/null 2>&1 && ZIPALIGN="zipalign"
command -v apksigner >/dev/null 2>&1 && APKSIGNER="apksigner"

JAVAC="${JAVAC:-${JAVA_HOME:+$JAVA_HOME/bin/}javac}"

# ---------- 1. 找到 android.jar（提供 java 类，供 javac / d8 用） ----------
has_arsc() {
  python3 - "$1" <<'PY'
import sys, zipfile
try:
    with zipfile.ZipFile(sys.argv[1]) as z:
        sys.exit(0 if 'resources.arsc' in z.namelist() else 1)
except Exception:
    sys.exit(1)
PY
}

if [ -z "${ANDROID_JAR:-}" ]; then
  for cand in \
    "${PREFIX:-/nonexistent}/share/java/android.jar" \
    "$HOME/android.jar" \
    "$HOME/android-35.jar" \
    "$HOME/android-34.jar" \
    "$HOME/android-33.jar" \
    "$ROOT/android.jar" \
    /opt/android/android-35/android.jar \
    /opt/android/android-34/android.jar; do
    if [ -f "$cand" ]; then
      ANDROID_JAR="$cand"
      break
    fi
  done
fi

if [ -z "${ANDROID_JAR:-}" ] || [ ! -f "$ANDROID_JAR" ]; then
  echo "找不到 android.jar。请把 SDK 的 android.jar 放到 \$PREFIX/share/java/ 或 \$HOME/ 下，"
  echo "或直接指定：ANDROID_JAR=/path/to/android.jar ./build.sh"
  exit 1
fi

# ---------- 2. 决定 aapt2 用的框架资源包 ----------
FRAMEWORK="${AAPT2_FRAMEWORK:-}"
if [ -z "$FRAMEWORK" ]; then
  if has_arsc "$ANDROID_JAR"; then
    FRAMEWORK="$ANDROID_JAR"
  else
    echo "[!] $ANDROID_JAR 是纯 class 的 stub jar（没有 resources.arsc），"
    echo "    改用内置框架资源表 framework/fw-res.zip 完成资源链接（不影响产物）。"
    FRAMEWORK="$ROOT/framework/fw-res.zip"
  fi
fi
if [ ! -f "$FRAMEWORK" ]; then
  echo "找不到框架资源包：$FRAMEWORK"
  echo "可用完整 SDK 的 android.jar 覆盖：AAPT2_FRAMEWORK=/path/to/android.jar ./build.sh"
  exit 1
fi

if [ -z "${D8_JAR:-}" ]; then
  if [ -f "$BT/lib/d8.jar" ]; then
    D8_JAR="$BT/lib/d8.jar"
  else
    D8_JAR="${PREFIX:-/nonexistent}/share/java/d8.jar"
  fi
fi

KEYSTORE="${KEYSTORE:-$HOME/.android/debug.keystore}"
MANIFEST="AndroidManifest.xml"
SRC="src"; RES="res"; OUT="build"
MIN_SDK=21; TARGET_SDK=34; APP="app"

VERSION_CODE=$(grep -oP 'android:versionCode="\K[0-9]+' "$MANIFEST")
VERSION_NAME=$(grep -oP 'android:versionName="\K[^"]+' "$MANIFEST")

echo "android.jar : $ANDROID_JAR"
echo "框架资源     : $FRAMEWORK"

rm -rf "$OUT"
mkdir -p "$OUT/gen" "$OUT/classes" "$OUT/dex"

echo "[1/7] aapt2 compile"
"$AAPT2" compile --dir "$RES" -o "$OUT/res.zip"

echo "[2/7] aapt2 link"
"$AAPT2" link -I "$FRAMEWORK" --manifest "$MANIFEST" \
  --min-sdk-version $MIN_SDK --target-sdk-version $TARGET_SDK \
  --version-code "$VERSION_CODE" --version-name "$VERSION_NAME" \
  --java "$OUT/gen" -o "$OUT/unsigned.apk" "$OUT/res.zip"

echo "[3/7] javac"
"$JAVAC" -encoding UTF-8 -source 8 -target 8 -nowarn \
  -bootclasspath "$ANDROID_JAR" -classpath "$ANDROID_JAR" \
  -d "$OUT/classes" \
  $(find "$SRC" "$OUT/gen" -name '*.java')

echo "[4/7] d8"
if command -v d8 >/dev/null 2>&1; then
  d8 --release --min-api $MIN_SDK --lib "$ANDROID_JAR" \
     --output "$OUT/dex" $(find "$OUT/classes" -name '*.class')
else
  java -cp "$D8_JAR" com.android.tools.r8.D8 \
    --release --min-api $MIN_SDK --lib "$ANDROID_JAR" \
    --output "$OUT/dex" $(find "$OUT/classes" -name '*.class')
fi

echo "[5/7] inject dex"
python3 - "$OUT/unsigned.apk" "$OUT/dex/classes.dex" <<'PY'
import sys, zipfile
with zipfile.ZipFile(sys.argv[1], 'a') as z:
    z.write(sys.argv[2], 'classes.dex')
PY

echo "[6/7] zipalign"
"$ZIPALIGN" -p -f 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"

echo "[7/7] apksigner"
if [ ! -f "$KEYSTORE" ]; then
  mkdir -p "$(dirname "$KEYSTORE")"
  keytool -genkeypair -keystore "$KEYSTORE" \
    -storepass android -keypass android \
    -alias androiddebugkey \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -dname "CN=Android Debug,O=Android,C=US"
fi

"$APKSIGNER" sign --ks "$KEYSTORE" \
  --ks-pass pass:android --key-pass pass:android \
  --out "$OUT/$APP.apk" "$OUT/aligned.apk"
"$APKSIGNER" verify "$OUT/$APP.apk"

echo "done: $OUT/$APP.apk ($(du -h "$OUT/$APP.apk" | cut -f1))"
