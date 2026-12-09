#!/usr/bin/env bash
# =============================================================================
# 琉璃音乐 还原工程 —— data 层 Kotlin 编译校验脚手架（最小可跑）
#
# 作用：用缓存中的 kotlin-compiler-embeddable 2.0.21（JDK11 JRE 即可，无需 javac）
#       编译 app/src/main/kotlin/com/liuli/music/data/ 下 86 个 .kt（83 个还原件 + source/ 下 3 个新增解耦件），
#       依赖与签名桩全部放在工程外的 _build/ 内，绝不修改 app/src/main、libs、docs。
#
# 用法：
#   cd <工程根>/琉璃音乐_还原工程
#   bash _build/compile.sh            # 一键：备依赖 -> 生成桩 -> 编译 -> 分类 -> 报告
#   bash _build/compile.sh clean      # 先清理生成物（桩/输出/tsv/报告）再跑
#
# 产物：
#   _build/errors.tsv          每行 文件<TAB>行号<TAB>错误信息<TAB>归类（无表头，行数=错误总数）
#   _build/compile_report.md   环境/jar 清单/命令原文/总数/四维分类/原始输出
#   _build/compile_raw.log     kotlinc 原始错误输出全文
#   _build/work/                中间脚本、日志、summary.json、命令行原文
#
# 说明：kotlinc 有 error 时退出码为 1，这是预期结果（本脚手架只如实收集错误，不修复代码），
#       因此脚本不会因编译器退出码 1 而中断。重复执行结果一致（生成物每次重建）。
# =============================================================================
set -uo pipefail

PROJ="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$PROJ"
BUILD="_build"
CACHE="${GRADLE_CACHE:-$HOME/.gradle/caches/modules-2/files-2.1}"
mkdir -p "$BUILD/libs/aar" "$BUILD/stubs" "$BUILD/work" "$BUILD/out"

if [ "${1:-}" = "clean" ]; then
  echo "[clean] 删除生成的桩/输出/报告（保留 _build/libs 依赖缓存）"
  rm -rf "$BUILD/stubs/generated" "$BUILD/stubs/java" "$BUILD/out/cur" \
         "$BUILD/errors.tsv" "$BUILD/compile_report.md" "$BUILD/compile_raw.log"
fi

echo "== [0/6] 工具链检查 =="
command -v java >/dev/null || { echo "缺少 java（需要 JDK/JRE 11+）"; exit 2; }
java -version 2>&1 | sed 's/^/  /'
[ -s "$CACHE/org.jetbrains.kotlin/kotlin-compiler-embeddable/2.0.21/79346ed53db48b18312a472602eb5c057070c54d/kotlin-compiler-embeddable-2.0.21.jar" ] \
  || { echo "缺少 kotlin-compiler-embeddable 2.0.21（见任务环境事实）"; exit 2; }

echo "== [1/6] 准备依赖 jar 到 _build/libs（幂等，不污染工程） =="
copy_cache(){ # $1=缓存内绝对路径 $2=目标文件名
  local src="$1" dst="$BUILD/libs/$2"
  if [ -s "$dst" ]; then echo "  HAVE $2"; else
    [ -s "$src" ] || { echo "  缓存缺失: $src"; return 1; }
    cp -f "$src" "$dst" && echo "  COPY $2"; fi
}
copy_cache "$CACHE/org.jetbrains.kotlin/kotlin-stdlib/2.0.21/618b539767b4899b4660a83006e052b63f1db551/kotlin-stdlib-2.0.21.jar" kotlin-stdlib-2.0.21.jar
copy_cache "$CACHE/org.jetbrains.kotlinx/kotlinx-coroutines-core-jvm/1.9.0/9beade4c1c1569e4f36cbd2c37e02e3e41502601/kotlinx-coroutines-core-jvm-1.9.0.jar" kotlinx-coroutines-core-jvm-1.9.0.jar
copy_cache "$CACHE/com.squareup.okio/okio-jvm/3.7.0/276b999b41f7dcde00054848fc53af338d86b349/okio-jvm-3.7.0.jar" okio-jvm-3.7.0.jar

# Maven Central 下载：okhttp / serialization core+json / serialization 编译器插件（幂等）
bash "$BUILD/work/download_deps.sh"

# compose AAR -> 解出 classes.jar（AAR 不能直接当 jar 用）
extract_aar(){ # $1=缓存 aar $2=目标目录名
  local aar="$1" dir="$BUILD/libs/aar/$2"
  mkdir -p "$dir"
  if [ -s "$dir/classes.jar" ]; then echo "  HAVE aar/$2/classes.jar"; else
    [ -s "$aar" ] || { echo "  AAR 缺失: $aar"; return 1; }
    ( cd "$dir" && unzip -o -q "$aar" classes.jar ) && echo "  UNZIP aar/$2/classes.jar"; fi
}
extract_aar "$CACHE/androidx.compose.runtime/runtime-android/1.7.6/4a413ce3ef6d1c1e9f8fdc47613154bbd6780ede/runtime-release.aar" runtime-android-1.7.6
extract_aar "$CACHE/androidx.compose.ui/ui-geometry-android/1.7.6/8144834bd81e6e69d897ebf0411ecb04d13a7aa9/ui-geometry-release.aar" ui-geometry-android-1.7.6
extract_aar "$CACHE/androidx.compose.ui/ui-graphics-android/1.7.6/150850a5fa820d8d57f71ea7c69b28b98f641ffc/ui-graphics-release.aar" ui-graphics-android-1.7.6

echo "== [2/6] 重新生成签名桩（R 桩 + 混淆/app Java 签名桩；android 手写桩保留） =="
rm -rf "$BUILD/stubs/generated" "$BUILD/stubs/java"
python3 "$BUILD/work/gen_r_stub.py" "$PROJ"
python3 "$BUILD/work/gen_java_stubs.py" "$PROJ"

echo "== [3/6] kotlinc 编译 data 层 86 kt（83 还原 + 3 新增解耦；error 退出码 1 属预期，继续） =="
rm -rf "$BUILD/out/cur"; mkdir -p "$BUILD/out/cur"
bash "$BUILD/work/kotlinc.sh" "$BUILD/work/compile.log" || true
cp -f "$BUILD/work/compile.log" "$BUILD/compile_raw.log"

echo "== [4/6] 解析错误 -> _build/errors.tsv =="
python3 "$BUILD/work/make_errors_tsv.py" "$PROJ"

echo "== [5/6] 生成 _build/compile_report.md =="
python3 "$BUILD/work/make_report.py" "$PROJ"

echo "== [6/6] 自检 =="
echo "--- compile.sh 尾部输出（等价 tail -40）---"
tail -40 "$BUILD/work/compile.log" || true
echo "--- errors.tsv 行数 ---"
wc -l "$BUILD/errors.tsv"
echo "DONE. 报告: $BUILD/compile_report.md"
