#!/usr/bin/env bash
# 单文件定向类型检查：给并行批次自查用。
# 与 compile.sh / kotlinc.sh 的区别：不写公共 sources.txt、不写 _build/out/cur，
# 所有中间产物带 WHO+PID 后缀，多进程并行互不干扰。
#
# 用法: bash _build/check_file.sh <who> <kt 文件路径> [更多 kt 文件...]
#   例: bash _build/check_file.sh WA app/src/main/kotlin/com/liuli/music/data/source/BilibiliSource.kt
# 输出: 只打印与给定文件相关的 error 行；末尾给该文件的错误计数。
# 退出码: 0 = 给定文件 0 error；1 = 仍有 error；2 = 环境/参数问题。
#
# 注意：必须先有一次成功的 `bash _build/compile.sh`（生成 _build/stubs 与 _build/libs）。
set -uo pipefail
PROJ="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$PROJ"

WHO="${1:-}"; shift || true
if [ -z "$WHO" ] || [ $# -eq 0 ]; then
  echo "用法: bash _build/check_file.sh <who> <kt 文件...>" >&2
  exit 2
fi
TAG="${WHO}.$$"
SRC_LIST="_build/work/sources_${TAG}.txt"
OUT_DIR="_build/out/check_${TAG}"
LOG="_build/work/check_${TAG}.log"

CACHE="${GRADLE_CACHE:-$HOME/.gradle/caches/modules-2/files-2.1}"
KC="$CACHE/org.jetbrains.kotlin/kotlin-compiler-embeddable/2.0.21/79346ed53db48b18312a472602eb5c057070c54d/kotlin-compiler-embeddable-2.0.21.jar"
KS="$CACHE/org.jetbrains.kotlin/kotlin-stdlib/2.0.21/618b539767b4899b4660a83006e052b63f1db551/kotlin-stdlib-2.0.21.jar"
KSR="$CACHE/org.jetbrains.kotlin/kotlin-script-runtime/2.0.21/c9b044380ad41f89aa89aa896c2d32a8c0b2129d/kotlin-script-runtime-2.0.21.jar"
KDAEMON="$CACHE/org.jetbrains.kotlin/kotlin-daemon-embeddable/2.0.21/c9e933b23287de9b5a17e2116b4657bb91aea72c/kotlin-daemon-embeddable-2.0.21.jar"
TROVE="$CACHE/org.jetbrains.intellij.deps/trove4j/1.0.20200330/3afb14d5f9ceb459d724e907a21145e8ff394f02/trove4j-1.0.20200330.jar"
CORO164="$CACHE/org.jetbrains.kotlinx/kotlinx-coroutines-core-jvm/1.6.4/2c997cd1c0ef33f3e751d3831929aeff1390cb30/kotlinx-coroutines-core-jvm-1.6.4.jar"
KREFLECT="$CACHE/org.jetbrains.kotlin/kotlin-reflect/2.0.21/669e1d35e4ca1797f9ddb2830dd6c36c0ca531e4/kotlin-reflect-2.0.21.jar"
ANNOT="$CACHE/org.jetbrains/annotations/23.0.0/8cc20c07506ec18e0834947b84a864bfc094484e/annotations-23.0.0.jar"

for j in "$KC" "$KS" "$KSR" "$KDAEMON" "$TROVE" "$CORO164" "$KREFLECT" "$ANNOT"; do
  [ -s "$j" ] || { echo "缺少编译器运行时 jar: $j" >&2; exit 2; }
done
[ -d _build/stubs ] || { echo "缺少 _build/stubs，请先跑一次 bash _build/compile.sh" >&2; exit 2; }
[ -d _build/libs ]  || { echo "缺少 _build/libs，请先跑一次 bash _build/compile.sh" >&2; exit 2; }

LAUNCH="$KC:$KS:$KSR:$KDAEMON:$TROVE:$CORO164:$KREFLECT:$ANNOT"
CP=""
for j in _build/libs/*.jar; do CP="$CP:$j"; done
for j in _build/libs/aar/*/classes.jar; do [ -s "$j" ] && CP="$CP:$j"; done
CP="${CP#:}"

# 私有源清单（不碰公共 sources.txt）
{
  find app/src/main/kotlin/com/liuli/music/data -name '*.kt' | sort
  find _build/stubs -name '*.kt' 2>/dev/null | sort
  find _build/stubs/java -name '*.java' 2>/dev/null | sort
  find _build/stubs/manual-java -name '*.java' 2>/dev/null | sort
} > "$SRC_LIST"

rm -rf "$OUT_DIR"; mkdir -p "$OUT_DIR"

java -Xmx1400m -cp "$LAUNCH" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler \
  "@$SRC_LIST" \
  -d "$OUT_DIR" -jvm-target 11 \
  -classpath "$CP" \
  -Xplugin=_build/libs/kotlin-serialization-compiler-plugin-embeddable-2.0.21.jar \
  -no-reflect -no-stdlib > "$LOG" 2>&1
RC=$?

TMP="_build/work/filter_${TAG}.txt"
: > "$TMP"
for f in "$@"; do
  norm="${f#./}"
  grep -F "$norm:" "$LOG" >> "$TMP" || true
done

N=$(wc -l < "$TMP" | tr -d ' ')
echo "==== $WHO 定向检查：$* ===="
if [ "$N" -eq 0 ]; then
  echo "OK  给定文件的 error 数 = 0（kotlinc 整体退出码 $RC）"
else
  echo "ERR 给定文件的 error 数 = $N"
  cat "$TMP"
fi
echo "---- 全量日志: $LOG（整体 error 总数 $(grep -c ': error: ' "$LOG" || true)）----"

rm -rf "$OUT_DIR"; rm -f "$SRC_LIST" "$TMP"
[ "$N" -eq 0 ] || exit 1
exit 0
