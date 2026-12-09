# 琉璃音乐 还原工程 —— data 层 Kotlin 编译校验报告

- 生成时间：2026-12-09 17:25:21
- 编译目标：`app/src/main/kotlin/com/liuli/music/data/` 下 **86 个 .kt**（只读，未修改）
- 脚手架写入范围：仅 `_build/`（未改 `app/src/main/kotlin`、`app/src/main/java`、`libs/`、`docs/`）
- 复现：`cd 琉璃音乐_还原工程 && bash _build/compile.sh`（重复执行结果一致；`bash _build/compile.sh clean` 可清生成物重跑）

> **编译通过（签名桩口径）**：最终 0 error，`_build/errors.tsv` 0 行，与 `summary.json.total=0` 一致（脚本内强校验）；kotlinc 日志仅余 warning（opt-in / unchecked cast / deprecation 等），无 `error:` 诊断。

## 0. v6 终局结论（源码收工后终局全量编译 · 2026-12-09 17:14 收口轮）

> **最终诚实结论（按要求原样给出）**：data 层 **83 个还原件 + 3 个新增解耦件（共 86 个 .kt）** 在 kotlinc 2.0.21 + 签名桩下 **0 条 error**；其中 **0 条为真实代码、0 条为桩缺口**（分类器 `_build/work/make_errors_tsv.py` 口径，本轮未改动、未重分类）。
>
> **是否 0 error：** **是。** 最终 `bash _build/compile.sh` 全量编译 **0 error**：`_build/errors.tsv` 0 行、`summary.json.total=0`、kotlinc 日志无 `error:` 诊断（仅余 opt-in/unchecked-cast/deprecation 等 warning）。该结果是在本轮**仅改 `_build/`**（补 android 桩 + 修生成器继承归一化）后达成，并非源码侧一开始就干净；过程见 §0.1/§0.6。
>
> 本收口轮只改 `_build/`（补 android 签名桩、修生成器继承归一化），**未改 `app/src/main/kotlin/` 下任何 .kt**。

### 0.1 收口轮过程与最后一次非零快照（不美化）

源码侧最后一批在 16:59:12 改完 `data/f.kt`（其余最新为 LibraryRepo.kt 16:55:17、h.kt 16:54:52）；17:11 确认近 10 分钟无 .kt 变动后跑权威 `bash _build/compile.sh`。

1. **K3.i 自动解析确认（用户点名）**：先单独跑 `python3 _build/work/gen_java_stubs.py .` 预验，桩数 163→169，`K3.i` 已被自动生成（`_build/stubs/java/K3/i.java`，含 `i(List)` 与 `a()`）。但发现其 `extends p3.AbstractC1297e` 被生成器剥掉（审计 `K3.i KEPT=[] DROPPED=[AbstractC1297e]`），根因是 `resolve_parent` 对**简单名 import** 匹配时未去掉 `import ` 前缀与结尾 `;`（`imp.rsplit(".",1)[-1]` 得到 `AbstractC1297e;` 而失配；`B3.c` 因源码写成点号 FQN 走另一分支才保留）。修复归一化后：`K3.i extends p3.AbstractC1297e`、`p3.AbstractC1297e implements java.util.List`（INHERITANCE_AUDIT 的 KEPT 条目 99→102）。终跑 0 error，`data/source/b.kt:109-114` 的 `K3.i(list)`、`iVar.a()` 及把 `iVar` 作为 `List` 传给 `l3.d0`/`G.J`/`P0.c` 全部通过——**K3.i 已由 compile.sh 重新生成桩并自动解析，无需手改 b.kt**。
2. **最后一次非零快照（we_final2.log，补 android 桩之前）= 1 条**，逐条性质如下（分类器桶与人工根因分开写，不把桩缺口说成真实代码）：

| 文件:行 | 编译器原文（节选） | 分类器桶（口径未改） | 人工根因性质 | 处置（仅 `_build/`） |
|---|---|---|---|---|
| `data/f.kt:112:42` | `cannot access 'android.os.Parcelable' which is a supertype of 'N.C0349e0'. Check your module classpath for missing or conflicting dependencies.`（`E3.a.g0((p as N.C0349e0).j())`） | **真实代码**：消息为 `cannot access 'X' which is a supertype`，不含 `cannot access class '` 字样，分类器按既有规则落入真实桶；`make_errors_tsv.py` 未改动、未重分类 | **根因是桩缺口**：classpath 无 android.jar，`_build/stubs/android/` 缺 `android.os.Parcelable`/`Parcel`；生成桩 `N.C0349e0 implements android.os.Parcelable`（libs/N/C0349e0.java:9,10,23），f.kt 强转访问该类时触发超类型加载 | 新增 `_build/stubs/android/android/os/Parcelable.kt`（`Creator<T>`/`describeContents`/`writeToParcel` 签名）与 `Parcel.kt`（空类，仅作参数类型）；重跑 compile.sh（we_final3.log）→ 0 |

3. **处置**：仅在 `_build/stubs/android/android/os/` 新增 `Parcelable.kt`、`Parcel.kt`（签名桩，方法体空/无假值），重跑 `bash _build/compile.sh`（we_final3.log）→ `errors.tsv` 0 行、`summary.json.total=0`、kotlinc 日志无 `error:` 诊断。

### 0.2 基线时间线（978 → 186 → 0，诚实归因）

- **978**：14:52 陈旧基线，早于 WA/WB/WC/T1 及源码多批修复。
- **186**：16:35 旧终局（185 真实 / 1 分类器 stub缺口），当时源码批尚未收工（NeteaseSource 125、CookieTester 44、b.kt 5、Http 4、f.kt 3、h.kt 2、g.kt 2、SourceManager 1 等仍在）。**该数字已被随后源码批次修复超越，属陈旧基线，不得当作最终结果。**
- **0**：17:14 收口轮，源码侧全部收工 + 本轮 `_build/` 桩加固（K3.i 继承链、android.os.Parcelable/Parcel）后达成。
- 978→0 是**源码多批还原修复与桩多批加固的共同贡献**，不能全部记在桩上；本轮 `_build/` 的贡献仅为补齐最后两个传递/超类型缺口并修正生成器一处 import 归一化 bug，**未修改 `make_errors_tsv.py` 归类口径**（该脚本 mtime=2026-12-09 14:44，本轮未触碰）。

### 0.3 快照一致性（任务 2.2）

- 终跑时间：2026-12-09 17:25:21；终跑前 10 分钟内 `app/src/main/kotlin` **无 .kt 变动**（最新 .kt mtime=2026-12-09 16:59:12），快照一致。
- 终跑前/后均执行 `find app/src/main/kotlin -name '*.kt' -mmin -10` 复核，编译窗口内无 .kt 变动。最终报告以最后一次 `bash _build/compile.sh` 为准（compile.sh 每次重建桩与 errors.tsv，并由本脚本重新生成本报告）。

### 0.4 桩台账（逐条可追溯；只补签名，方法体空/TODO，无假常量）

| 类 / 位置 | 本批补的内容 | 证据（文件:行） |
|---|---|---|
| C3/l | 缺失桩：`public abstract class l`（a–j 静态方法） | libs/C3/l.java:7 |
| B0/b | 缺失桩：final class b，字段 f340a、ctor `b(C1305m)` | libs/B0/b.java:56,59,76 |
| B2/M | 缺失桩：final class M；尾部 `m()` 经 EXTRA_METHODS 补回 | libs/B2/M.java:33,921 |
| i0/g | 手写桩 `final class g extends i0.e`，静态单例 `a` | _smali/i0/g.smali:1,2,7；_smali/i0/e.smali:1,2 |
| T0/b | 缺失桩：interface b（抽象 a()/r() + default） | libs/T0/b.java:7 |
| B3/e | 缺失桩：interface e extends InterfaceC1230e，`invoke(Object,Object)`，别名 `Function2` | libs/B3/e.java:6-7 |
| N2/b | 保留 `implements B3.c`（Function1） | app/src/main/java/N2/b.java:43 |
| l3/N | 保留 `implements B3.c` | app/src/main/java/l3/N.java:13 |
| G/J | 保留 `implements B3.c`（extends C3.m 因 C3.m 未生成被剥，见 INHERITANCE_AUDIT） | libs/G/J.java:10 |
| l3/d0 | 保留 `implements B3.c` | libs/l3/d0.java:7 |
| l3/o0 | 保留 `implements B3.c`（构造器形参为 B3.e） | libs/l3/o0.java:6 |
| N3/LyricLineRenderer | 保留 `implements B3.e`（Function2） | app/src/main/java/N3/LyricLineRenderer.java:18 |
| m3/I | 补 `protected I() {}`（真实类无显式构造器，仅 `<clinit>`；不编造 `I(List)`） | libs/m3/I.java:4；_smali/m3/I.smali:1-2 |
| android.net.Uri | companion 补 `encode(s: String): String`（真实 Android API） | _build/stubs/android/android/net/Uri.kt:21 |
| F3.a | 保留 `extends F3.e`（真实继承） | libs/F3/a.java:6；libs/F3/e.java:6,12,60 |
| K2.l | 补 dex 原名字段 `c`/`d`（jadx 改名 f4659c/f4660d，类型 o3.g） | _smali/K2/l.smali:11,13；libs/K2/l.java:33-37 |
| K2.a | 签名重写 `a(Context): K2.l`（源 `import C3.l` 遮蔽同包 K2.l；smali 权威返回 LK2/l;） | _smali/K2/a.smali:9,25；libs/K2/a.java:3,23 |
| T2.d | 补 dex 原名字段 `a`/`b`（类型 T2.h/T2.i）；T2.h/T2.i 加种子（`g()`） | _smali/T2/d.smali:7,9；libs/T2/d.java:6-10；libs/T2/h.java:12；libs/T2/i.java:12 |
| e4.AbstractC0691c | 手写空抽象锚点；e4.n/e4.B 据此保留 `extends AbstractC0691c` | libs/e4/z.java:69；libs/e4/n.java:9；libs/e4/B.java:4 |
| M2.n | 加种子（e4.D.f9324t 字段类型，`j()`） | libs/M2/n.java:43；libs/e4/D.java:30 |
| o3.g | 加种子（K2.l.c/d 字段类型，`getValue()`） | libs/o3/g.java:4-5 |
| j3.x | 加种子（i3.ServiceLocator.h() 返回类型，`o(int,boolean)`） | app/src/main/java/j3/x.java:53；app/src/main/java/i3/ServiceLocator.java:30,153 |
| i4.h | 加种子（e4.x.a 返回类型，`f()`） | libs/i4/h.java:22,215；libs/e4/x.java:106 |
| e3.g.y | EXTRA_METHODS 补 `public static B y(String,e4.v)`（JADX 残片 `e(` 致提取器截断） | app/src/main/java/e3/g.java:1608（import e4.B 见 :38） |
| Serializable 映射 | 修正兜底映射 `java.lang.Serializable`→`java.io.Serializable`（原误写致 9 个桩 cannot access） | 真实 JDK：java.io.Serializable；libs/o3/m.java:3,6 |
| android.os.Parcelable / Parcel（收口轮） | 新增手写 Kotlin 签名桩：`Parcelable`（嵌套 `Creator<T>`、`describeContents():Int`、`writeToParcel(Parcel,Int)`）与空类 `Parcel`（仅作参数类型）；无方法体实现、无假值 | f.kt:112 报错；libs/N/C0349e0.java:9,10,23；libs/N/C0351f0.java:9,10,23；_build/stubs/android/android/os/Parcelable.kt、Parcel.kt |
| K3.i 继承链（收口轮，生成器修复） | 修 `resolve_parent` 简单名 import 归一化后，`K3.i` 保留 `extends p3.AbstractC1297e`，后者保留 `implements java.util.List`；b.kt:109-114 把 `iVar` 当 `List` 传参因此通过 | libs/K3/i.java:12,18；libs/p3/AbstractC1297e.java:10；_build/stubs/java/K3/i.java:13；INHERITANCE_AUDIT.txt |

### 0.5 生成器 `_build/work/gen_java_stubs.py` 关键改动

1. **继承保留而非无脑剥离**：`split_class_header` 新增父类型可解析判定——父类型属于已生成桩、`manual-java/` 手写桩、或 kotlin/java/android/androidx/okhttp3/okio/`com.liuli.music.data` 外部根时保留 `extends/implements`；不可解析才剥离，并写 `_build/stubs/java/INHERITANCE_AUDIT.txt`（KEPT/DROPPED 可审计）。
2. **FUNCTION_ALIAS**：把混淆名 `B3.a/B3.c/B3.e` 还原为 `kotlin.jvm.functions.Function0/1/2`（证据 libs/B3/a.java:6-7、B3/c.java:6-7、B3/e.java:6-7，均为单 invoke/a 方法 + 空标记父接口 o3.InterfaceC1230e）。
3. **FORCE_FQNS 强制种子**：补齐 WD 清单缺失类与终编译暴露的传递类型（C3.l、B0.b、B2.M、T0.b、B3.e、F3.a、B3.a/c、i0.AbstractC0812e、i0.C0814g、g0.C0735l、j3.x、K2.l、i4.h、M2.n、o3.g、T2.h、T2.i）。
4. **EXTRA_CTOR**：m3.I 补 `protected I() {}`（证据 libs/m3/I.java:4 无构造器、_smali/m3/I.smali 仅 `<clinit>`）。
5. **EXTRA_METHODS**：补回被 JADX 残片/提取器截断漏掉的 `e3.g.y`（app/src/main/java/e3/g.java:1608）、`B2.M.m`（libs/B2/M.java:921）。
6. **EXTRA_FIELDS**：按 smali 原名补 jadx 改名字段 `K2.l.c/d`、`T2.d.a/b`。
7. **SIGNATURE_REWRITE**：`K2.a` 简单名 `l` 按 smali 权威签名限定为 `K2.l`，消除 `import C3.l` 对同包 K2.l 的遮蔽。
8. **match_brace**：字符串/字符/转义感知的平衡括号扫描，替换朴素深度计数，修复方法体/嵌套类跳过错位。
9. **补丁查表规范化**：gen_one 内用路径权威 FQN（pkg.cls）查 EXTRA_*，修复 seed 为方法调用 token（如 `K2.a.a`）时补丁落空。
10. **manual-java 纳入父类型集合**：main 扫描 `_build/stubs/manual-java/**.java` 并入 generated_fqns，使手写锚点类（e4.AbstractC0691c）可作为父类型被保留继承。
11. 配套：`kotlinc.sh`/`check_file.sh` 源清单加入 `_build/stubs/manual-java/*.java`；手写桩目录 `_build/stubs/manual-java/`（i0/e、i0/g、e4/AbstractC0691c）不被 compile.sh 清理；`android/net/Uri.kt` 补 `encode`。
12. **简单名 import 归一化（收口轮）**：`resolve_parent` 遍历 imports 时先 `re.sub(r"^\s*import\s+", "", imp_raw).rstrip(";").strip()` 再取末段比对，修复 `import p3.AbstractC1297e;` / `import java.util.List;` 这类简单名因末段带 `;` 失配而被剥继承的问题（K3.i、p3.AbstractC1297e、b4.e、p3.C1314v 等受益）。

### 0.6 剩余错误逐条性质（最终）

**最终 `_build/errors.tsv` 为 0 行，无剩余错误项。** 最后一次非零快照的 1 条（`data/f.kt:112`）性质与处置见 §0.1 表：分类器桶为「真实代码」（消息形态所致，分类脚本未改），人工根因为 android 超类型桩缺口，已在 `_build/` 补桩清零。除此之外无其它残留；不存在「桩快照没跟上」的未处理项——compile.sh 每次 `rm -rf _build/stubs/generated _build/stubs/java` 后由生成器按当前源码引用重建，K3.i 即为例证（上一轮未引用故无桩，本轮引用后自动生成并解析）。

### 0.7 F3 忠实写法闭环（任务点 5）

- 16:35 旧报告曾记录 `F3.a extends F3.e` 桩已保留、并建议 QQSource.kt 还原为 `F3.e.f2498o.f()`；本轮终跑 **0 error**，证明源码批已把 `source/QQSource.kt` 的 F3 cast 还原并通过类型检查，该 workaround 议题闭环（源码不在本任务修改范围，此处仅以终跑结果确认）。

---



## 1. 环境与工具链结论

| 项 | 实测 |
|---|---|
| OS | `Linux vefaas-75dgnqpm-3vlamuzzql-dccepcg0di1lclobfg8g-sandbox 6.6.95.bck.4-rc5-amd64 #rc5 SMP Debian 6.6.95.bck.4-rc5 Tue Nov  3 08:37:47 UTC 2026 x86_64 x86_64 x86_64 GNU/Linux` |
| JDK | `openjdk version "11.0.33" 2026-10-20`（**仅 JRE，无 javac**，`javac` 不存在） |
| 内存 | `total        used        free      shared  buff/cache   available / Mem:            8128         768        6614          18         745        7230` |
| Android SDK | **无**（无 ANDROID_HOME，全盘无 android.jar） |
| kotlinc / gradle | **无二进制**（`~/.gradle/wrapper/dists` 为空）；改用 `java -cp kotlin-compiler-embeddable.jar org.jetbrains.kotlin.cli.jvm.K2JVMCompiler` 直接启动 |
| 网络 | `https://repo1.maven.org/maven2/` 可达（okhttp / serialization 从中央仓下载） |
| 编译器 | kotlin-compiler-embeddable **2.0.21**（gradle 缓存），JDK11 可启动；被编译代码 `-jvm-target 11` |
| 关键坑 | ① embeddable 不自带运行时，launch classpath 需 8 个 jar；② serialization 插件必须 `-Xplugin=<jar>`（等号），冒号写法不加载；③ 代码生成期需 `org.jetbrains:annotations:23.0.0` 在 launch CP；④ 裸 `java` 用 `-Xmx2g`（非 `-J-Xmx2g`） |

**app 内部 Java 源解析结论（任务#4）**：把整个 `app/src/main/java`（365 个 .java）作为源根一起交给 kotlinc **不可行**——其中 `com/liuli/music/data/` 有 187 个 JADX 反编译 .java，与 data 层 .kt（当时 83 个还原件，现共 86 个 = 83 还原 + 3 新增解耦）大量同 FQN（AccountRepo/Banner/CacheRepo 等），整根编译实测 **1618 条 error**，含大量 `redeclaration`（如 `AccountRepo.kt:22` 与 `AccountRepo.kt:187` 重复声明）。且 kotlinc 无 `-java-source-roots` 选项，Java 源只能作为位置参数/@argfile 传入。**最终采用签名式 Java 桩**（见 §0.3/§3 与 `_build/work/gen_java_stubs.py`）：对 data 层直接引用、FORCE 种子及终编译暴露的传递类型（当前 **169 个**生成桩 + `manual-java/` 手写桩），保留 package/import/类声明与字段/方法/构造器签名、方法体置空；**父类型可解析时保留 extends/implements**（v6 加固，见 §0.4），不可解析才剥离并写入 INHERITANCE_AUDIT.txt，输出到 `_build/stubs/java/` 由 kotlinc 作 Java 源解析（不产出 class）。

---

## 2. 依赖 jar 清单（坐标 + 版本 + 路径）

### 2.1 编译器启动 classpath（launch CP，8 个 jar，均在 gradle 缓存）

| 组 | 坐标 | 版本 | 来源/用途 | 路径 | 存在 |
|---|---|---|---|---|---|
| org.jetbrains.kotlin | kotlin-compiler-embeddable | 2.0.21 | gradle 缓存（编译器本体，-cp 启动） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-compiler-embeddable/2.0.21/79346ed53db48b18312a472602eb5c057070c54d/kotlin-compiler-embeddable-2.0.21.jar` | ✅ |
| org.jetbrains.kotlin | kotlin-stdlib | 2.0.21 | gradle 缓存（编译器运行时） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-stdlib/2.0.21/618b539767b4899b4660a83006e052b63f1db551/kotlin-stdlib-2.0.21.jar` | ✅ |
| org.jetbrains.kotlin | kotlin-script-runtime | 2.0.21 | gradle 缓存（编译器运行时） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-script-runtime/2.0.21/c9b044380ad41f89aa89aa896c2d32a8c0b2129d/kotlin-script-runtime-2.0.21.jar` | ✅ |
| org.jetbrains.kotlin | kotlin-daemon-embeddable | 2.0.21 | gradle 缓存（编译器运行时） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-daemon-embeddable/2.0.21/c9e933b23287de9b5a17e2116b4657bb91aea72c/kotlin-daemon-embeddable-2.0.21.jar` | ✅ |
| org.jetbrains.intellij.deps | trove4j | 1.0.20200330 | gradle 缓存（编译器运行时） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains.intellij.deps/trove4j/1.0.20200330/3afb14d5f9ceb459d724e907a21145e8ff394f02/trove4j-1.0.20200330.jar` | ✅ |
| org.jetbrains.kotlinx | kotlinx-coroutines-core-jvm | 1.6.4 | gradle 缓存（仅编译器自身运行时；被编译代码用 1.9.0） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlinx/kotlinx-coroutines-core-jvm/1.6.4/2c997cd1c0ef33f3e751d3831929aeff1390cb30/kotlinx-coroutines-core-jvm-1.6.4.jar` | ✅ |
| org.jetbrains.kotlin | kotlin-reflect | 2.0.21 | gradle 缓存（编译器运行时） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-reflect/2.0.21/669e1d35e4ca1797f9ddb2830dd6c36c0ca531e4/kotlin-reflect-2.0.21.jar` | ✅ |
| org.jetbrains | annotations | 23.0.0 | gradle 缓存（代码生成期 org.jetbrains.annotations.NotNull） | `~/.gradle/caches/modules-2/files-2.1/org.jetbrains/annotations/23.0.0/8cc20c07506ec18e0834947b84a864bfc094484e/annotations-23.0.0.jar` | ✅ |

### 2.2 被编译代码 classpath（`-classpath`，`_build/libs/`）

| 组 | 坐标 | 版本 | 来源/用途 | 路径 | 存在 |
|---|---|---|---|---|---|
| org.jetbrains.kotlin | kotlin-stdlib | 2.0.21 | gradle 缓存复制 | `_build/libs/kotlin-stdlib-2.0.21.jar` | ✅ |
| org.jetbrains.kotlinx | kotlinx-coroutines-core-jvm | 1.9.0 | gradle 缓存复制 | `_build/libs/kotlinx-coroutines-core-jvm-1.9.0.jar` | ✅ |
| com.squareup.okio | okio-jvm | 3.7.0 | gradle 缓存复制（okhttp 传递依赖） | `_build/libs/okio-jvm-3.7.0.jar` | ✅ |
| com.squareup.okhttp3 | okhttp | 4.12.0 | Maven Central 下载 | `_build/libs/okhttp-4.12.0.jar` | ✅ |
| org.jetbrains.kotlinx | kotlinx-serialization-core-jvm | 1.7.3 | Maven Central 下载（兼容 Kotlin 2.0.21） | `_build/libs/kotlinx-serialization-core-jvm-1.7.3.jar` | ✅ |
| org.jetbrains.kotlinx | kotlinx-serialization-json-jvm | 1.7.3 | Maven Central 下载 | `_build/libs/kotlinx-serialization-json-jvm-1.7.3.jar` | ✅ |
| org.jetbrains.kotlin | kotlin-serialization-compiler-plugin-embeddable | 2.0.21 | Maven Central 下载；-Xplugin 加载，@Serializable 必需 | `_build/libs/kotlin-serialization-compiler-plugin-embeddable-2.0.21.jar` | ✅ |
| androidx.compose.runtime | runtime-android | 1.7.6 | gradle 缓存 AAR 解出 classes.jar（build.gradle 写 1.7.5，缓存实际 1.7.6） | `_build/libs/aar/runtime-android-1.7.6/classes.jar` | ✅ |
| androidx.compose.ui | ui-geometry-android | 1.7.6 | gradle 缓存 AAR 解出 classes.jar（Offset） | `_build/libs/aar/ui-geometry-android-1.7.6/classes.jar` | ✅ |
| androidx.compose.ui | ui-graphics-android | 1.7.6 | gradle 缓存 AAR 解出 classes.jar（Color） | `_build/libs/aar/ui-graphics-android-1.7.6/classes.jar` | ✅ |

> 说明：
> - `kotlinx-serialization-json-jvm`/`core-jvm` 选 **1.7.3**（与 Kotlin 2.0.21 兼容的 1.7.x）；序列化编译器插件用同版本 **2.0.21** 的 `kotlin-serialization-compiler-plugin-embeddable`（Maven Central 坐标可用，已下载并经 `@Serializable` 端到端验证生成 serializer）。
> - compose 缓存实际为 **1.7.6**（`app/build.gradle` 写 1.7.5），本脚手架用缓存 1.7.6 的 AAR 解出 classes.jar；版本差异在报告中注明，不影响 data 层仅用到的 `MutableState/mutableStateOf/State`、`Offset`、`Color` 签名检查。
> - data 层 **未 import 任何 `androidx.media3.*`**（已全量扫描 83 kt 的 import），故 media3 真实版本缺失不影响本批编译；`okhttp3` 用 4.12.0，`okio` 3.7.0 为其传递依赖。

---

## 3. 编译命令行原文

以下为 `_build/work/kotlinc.sh` 实际执行并落盘到 `_build/work/compile_cmd.txt` 的命令（CP 为展开后的绝对/相对路径）：

```bash
java -Xmx2g -cp "/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-compiler-embeddable/2.0.21/79346ed53db48b18312a472602eb5c057070c54d/kotlin-compiler-embeddable-2.0.21.jar:/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-stdlib/2.0.21/618b539767b4899b4660a83006e052b63f1db551/kotlin-stdlib-2.0.21.jar:/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-script-runtime/2.0.21/c9b044380ad41f89aa89aa896c2d32a8c0b2129d/kotlin-script-runtime-2.0.21.jar:/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-daemon-embeddable/2.0.21/c9e933b23287de9b5a17e2116b4657bb91aea72c/kotlin-daemon-embeddable-2.0.21.jar:/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains.intellij.deps/trove4j/1.0.20200330/3afb14d5f9ceb459d724e907a21145e8ff394f02/trove4j-1.0.20200330.jar:/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlinx/kotlinx-coroutines-core-jvm/1.6.4/2c997cd1c0ef33f3e751d3831929aeff1390cb30/kotlinx-coroutines-core-jvm-1.6.4.jar:/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-reflect/2.0.21/669e1d35e4ca1797f9ddb2830dd6c36c0ca531e4/kotlin-reflect-2.0.21.jar:/home/user/.gradle/caches/modules-2/files-2.1/org.jetbrains/annotations/23.0.0/8cc20c07506ec18e0834947b84a864bfc094484e/annotations-23.0.0.jar" org.jetbrains.kotlin.cli.jvm.K2JVMCompiler \
  @_build/work/sources.txt -d _build/out/cur -jvm-target 11 \
  -classpath "_build/libs/kotlin-serialization-compiler-plugin-embeddable-2.0.21.jar:_build/libs/kotlin-stdlib-2.0.21.jar:_build/libs/kotlinx-coroutines-core-jvm-1.9.0.jar:_build/libs/kotlinx-serialization-core-jvm-1.7.3.jar:_build/libs/kotlinx-serialization-json-jvm-1.7.3.jar:_build/libs/okhttp-4.12.0.jar:_build/libs/okio-jvm-3.7.0.jar:_build/libs/aar/runtime-android-1.7.6/classes.jar:_build/libs/aar/ui-geometry-android-1.7.6/classes.jar:_build/libs/aar/ui-graphics-android-1.7.6/classes.jar" \
  -Xplugin=_build/libs/kotlin-serialization-compiler-plugin-embeddable-2.0.21.jar \
  -no-reflect -no-stdlib
```

源文件清单由 `_build/work/kotlinc.sh` 每次重新生成到 `_build/work/sources.txt`：86 个 data .kt + `_build/stubs/**/*.kt`（android 手写桩 + R 生成桩）+ `_build/stubs/java/**/*.java`（169 个生成签名桩）+ `_build/stubs/manual-java/**/*.java`（手写锚点桩）。

### 3.1 桩的构成（仅签名，不含实现，禁止用 `Any?` 糊返回值）

- `_build/stubs/android/`：**手写精确 Kotlin 桩**，覆盖 data 层真实用到的 13 个 android 类型（ClipboardManager/ClipData/ComponentName/ContentResolver/ContentValues/Context/PackageManager/SharedPreferences/Uri/Build/Environment/MediaStore/Base64），另补 `android.app.Application`、`android.content.res.Resources`（VisualAssets.kt 用到 `application.resources.getIdentifier(...)` 与 `application.packageName`）。成员签名按真实 Android API（如 `Resources.getIdentifier(name, defType, defPackage): Int`）；`Context.getSystemService(name): Any?` 的 `Any?` 是真实平台返回类型（`Object`），非伪造。收口轮另补 `android.os.Parcelable`（含嵌套 `Creator<T>`、`describeContents`、`writeToParcel`）与 `android.os.Parcel`（空类，仅作参数类型），供生成 Java 桩 `N.C0349e0`/`N.C0351f0`/`B2.M` 的超类型与方法参数解析（f.kt:112 强转访问触发，见 §0.1）。
- `_build/stubs/generated/com/liuli/music/R.kt`：由 `gen_r_stub.py` 从只读 `app/src/main/java/com/liuli/music/R.java` 解析 data 实际引用的 drawable(37)/mipmap(5) 字段，**保留真实 hex 常量值**生成。
- `_build/stubs/java/`：169 个混淆/app 内部 Java 类的签名桩（`gen_java_stubs.py`），零自身编译错误；`_build/stubs/manual-java/` 为 compile.sh 不清理的手写锚点桩（i0/e、i0/g、e4/AbstractC0691c）。

---

## 4. 错误总览（总数 = errors.tsv 行数）

- **错误总数：0**
- `_build/errors.tsv` 数据行数（无表头）：**0** —— 一致 ✅
- 归类分布：stub缺口 **0**；真实代码 **0**；环境限制 **0**。

### 4.1 维度一：按错误类型

| 错误类型 | 数量 |
|---|---|


### 4.2 维度二：按涉及文件（Top，全部文件见 `_build/errors.tsv`）

| 文件（相对 data/） | 错误数 |
|---|---|


### 4.3 维度三：stub 缺口（0 条，全部点名缺失 FQN/类型）

**仍缺失的类型 FQN / 混淆类（去重 0 个）：**



> 最终 **0 条** stub 缺口：桩生成器覆盖 169 个生成桩 + `manual-java/` 手写桩 + `android/` 手写桩后，编译不再暴露缺失的传递类型/父类型。

**stub 缺口逐条（文件:行 + 编译器原文）：**

| 位置 | 错误信息 |
|---|---|


### 4.4 维度四：真实代码（0 条，均含 文件:行号 与编译器语义）

最终 **0 条**真实代码错误（`errors.tsv` 为空）。

#### 4.4.1 高置信、可直接分派修复的内部门面/导入问题（0 条）



#### 4.4.2 其余真实代码 / 级联错误（0 条，全列）

> 说明：以下每条都落在具体 kt 的具体行，消息为 kotlinc 原文。其中大量 `unresolved reference 'a/it/size/...'`、`cannot infer type`、`argument type mismatch`、`overload resolution ambiguity` 是**接收者未解析导致的级联**（根因多为 §4.4.1 的门面问题或 §4.3 的桩缺口），下一批修复根因后会批量消失；本报告不臆测逐条根因，故统一计入“真实代码”（因为位置与语义明确、可直接分派），并在 §5 单独列出“疑似桩签名诱发的 mismatch”供复核。



---

## 5. 疑似由桩签名不完整诱发的类型错误（0 条，供人工复核）

最终 **0 条**疑似桩诱发错误（`summary.stub_induced_count=0`）。

这些 mismatch/推断/歧义消息中出现了外部/桩类型（如 `a4.ShareCardBuilder`、`m3.D1`、`N.InterfaceC0341a0!`、`MutableState<...>`、`ERROR CLASS`），可能是 Java 签名桩剥离 `implements`/泛型后与真实 API 不一致所致，也可能是 kt 真实类型错误；**不直接判定为桩缺口**，列出供下一批结合源码复核：



---

## 6. 原始错误输出

- 完整原始日志（120 行）：`_build/compile_raw.log`（由 `compile.sh` 从 `_build/work/compile.log` 复制）。
- 下方按任务要求嵌入**前 400 行**（超出部分见完整文件）：

```
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:61:5: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    prettyPrintIndent = base.prettyPrintIndent
    ^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:61:30: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    prettyPrintIndent = base.prettyPrintIndent
                             ^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:64:5: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    classDiscriminatorMode = base.classDiscriminatorMode
    ^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:64:35: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    classDiscriminatorMode = base.classDiscriminatorMode
                                  ^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:66:5: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    decodeEnumsCaseInsensitive = base.decodeEnumsCaseInsensitive
    ^^^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:66:39: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    decodeEnumsCaseInsensitive = base.decodeEnumsCaseInsensitive
                                      ^^^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:67:5: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    allowTrailingComma = base.allowTrailingComma
    ^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:67:31: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    allowTrailingComma = base.allowTrailingComma
                              ^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:68:5: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    allowComments = base.allowComments
    ^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:68:26: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    allowComments = base.allowComments
                         ^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:88:13: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
        if (classDiscriminatorMode != ClassDiscriminatorMode.POLYMORPHIC) { // 原 b4/EnumC0549a.f8694o = POLYMORPHIC（libs/b4/EnumC0549a.java:L25-L26）
            ^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:95:13: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
        if (prettyPrintIndent != "    ") {
            ^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:96:24: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
            for (ch in prettyPrintIndent) {
                       ^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:100:29: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
                            prettyPrintIndent
                            ^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:105:16: warning: this declaration needs opt-in. Its usage should be marked with '@kotlinx.serialization.ExperimentalSerializationApi' or '@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)'
    } else if (prettyPrintIndent != "    ") {
               ^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/f.kt:74:48: warning: unchecked cast of 'N2.b' to 'kotlin.Function1<com.liuli.music.data.AppSettings, com.liuli.music.data.AppSettings>'.
            settings.update(N2.b(12, uiPreset) as Function1<AppSettings, AppSettings>)
                                               ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/f.kt:86:50: warning: unchecked cast of 'l3.N' to 'kotlin.Function1<com.liuli.music.data.AppSettings, com.liuli.music.data.AppSettings>'.
            settings.update(l3.N(appIconPack, 0) as Function1<AppSettings, AppSettings>)
                                                 ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/f.kt:203:16: warning: unchecked cast of 'kotlin.Any?' to 'androidx.compose.runtime.MutableState<kotlin.Boolean>'.
            (q as MutableState<Boolean>).value = false
               ^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/BilibiliSource.kt:69:25: warning: 'val BILI_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
        "User-Agent" to BILI_UA,
                        ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/BilibiliSource.kt:70:22: warning: 'val REFERER: String' is deprecated. 原 public static final 常量，保留以兼容引用.
        "Referer" to REFERER,
                     ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/BilibiliSource.kt:106:43: warning: 'val BILI_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
                    mapOf("User-Agent" to BILI_UA),
                                          ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/BilibiliSource.kt:266:17: warning: condition is always 'true'.
            if (u != null && u.startsWith("http")) {
                ^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/BilibiliSource.kt:312:29: warning: 'val BILI_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "User-Agent" to BILI_UA,
                            ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:182:29: warning: 'val MOBILE_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "User-Agent" to MOBILE_UA,
                            ^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:197:29: warning: 'val MOBILE_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "User-Agent" to MOBILE_UA,
                            ^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:254:29: warning: 'val ANDROID_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "User-Agent" to ANDROID_UA,
                            ^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:255:26: warning: 'val CHANNEL: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "channel" to CHANNEL,
                         ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:256:26: warning: 'val VERSION: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "version" to VERSION,
                         ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:339:29: warning: 'val MOBILE_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "User-Agent" to MOBILE_UA,
                            ^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/QianqianSource.kt:57:67: warning: 'val REFERER: String' is deprecated. 原 public static final 常量，保留以兼容引用.
    private val headers: Map<String, String> = mapOf("Referer" to REFERER)
                                                                  ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/QianqianSource.kt:96:25: warning: 'val APP_ID: String' is deprecated. 原 public static final 常量，保留以兼容引用.
        tree["appid"] = APP_ID
                        ^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/QianqianSource.kt:99:46: warning: 'val SECRET: String' is deprecated. 原 public static final 常量，保留以兼容引用.
        tree["sign"] = Text.md5(rawForSign + SECRET)
                                             ^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/SourceManager.kt:126:55: warning: unchecked cast of 'kotlin.Any!' to 'kotlin.collections.Map<kotlin.String, com.liuli.music.data.Quality>'.
            val current = _resolvedQuality.getValue() as Map<String, Quality>
                                                      ^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/SourceManager.kt:246:55: warning: unchecked cast of 'kotlin.Any!' to 'kotlin.collections.Map<kotlin.String, com.liuli.music.data.Quality>'.
            val current = _resolvedQuality.getValue() as Map<String, Quality>
                                                      ^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/a.kt:40:20: warning: unchecked cast of 'kotlin.Any?' to 'kotlin.jvm.functions.Function1<kotlin.Any?, kotlin.Any?>'.
                (o as Function1<Any?, Any?>).invoke(clamped)
                   ^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:62:23: warning: unchecked cast of 'kotlin.Any?' to 'java.util.LinkedHashMap<kotlin.String, com.liuli.music.data.Song>'.
                    p as LinkedHashMap<String, Song>,
                      ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:63:23: warning: unchecked cast of 'kotlin.Any?' to 'com.liuli.music.data.source.Ref<kotlin.String?>'.
                    q as Ref<String?>,
                      ^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:64:23: warning: unchecked cast of 'kotlin.Any?' to 'com.liuli.music.data.source.Ref<kotlin.String?>'.
                    r as Ref<String?>,
                      ^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:71:31: warning: unchecked cast of 'kotlin.Any?' to 'kotlin.collections.List<com.liuli.music.data.Song>'.
                val songs = o as List<Song>
                              ^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:167:31: warning: unchecked cast of 'kotlin.Any?' to 'kotlin.jvm.functions.Function1<kotlin.Any?, kotlin.Any?>'.
                val click = r as Function1<Any?, Any?>
                              ^^^^^^^^^^^^^^^^^^^^^^^^
```

### 6.1 日志尾部 40 行（自检 tail）

```
                         ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:256:26: warning: 'val VERSION: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "version" to VERSION,
                         ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/MiguSource.kt:339:29: warning: 'val MOBILE_UA: String' is deprecated. 原 public static final 常量，保留以兼容引用.
            "User-Agent" to MOBILE_UA,
                            ^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/QianqianSource.kt:57:67: warning: 'val REFERER: String' is deprecated. 原 public static final 常量，保留以兼容引用.
    private val headers: Map<String, String> = mapOf("Referer" to REFERER)
                                                                  ^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/QianqianSource.kt:96:25: warning: 'val APP_ID: String' is deprecated. 原 public static final 常量，保留以兼容引用.
        tree["appid"] = APP_ID
                        ^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/QianqianSource.kt:99:46: warning: 'val SECRET: String' is deprecated. 原 public static final 常量，保留以兼容引用.
        tree["sign"] = Text.md5(rawForSign + SECRET)
                                             ^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/SourceManager.kt:126:55: warning: unchecked cast of 'kotlin.Any!' to 'kotlin.collections.Map<kotlin.String, com.liuli.music.data.Quality>'.
            val current = _resolvedQuality.getValue() as Map<String, Quality>
                                                      ^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/SourceManager.kt:246:55: warning: unchecked cast of 'kotlin.Any!' to 'kotlin.collections.Map<kotlin.String, com.liuli.music.data.Quality>'.
            val current = _resolvedQuality.getValue() as Map<String, Quality>
                                                      ^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/a.kt:40:20: warning: unchecked cast of 'kotlin.Any?' to 'kotlin.jvm.functions.Function1<kotlin.Any?, kotlin.Any?>'.
                (o as Function1<Any?, Any?>).invoke(clamped)
                   ^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:62:23: warning: unchecked cast of 'kotlin.Any?' to 'java.util.LinkedHashMap<kotlin.String, com.liuli.music.data.Song>'.
                    p as LinkedHashMap<String, Song>,
                      ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:63:23: warning: unchecked cast of 'kotlin.Any?' to 'com.liuli.music.data.source.Ref<kotlin.String?>'.
                    q as Ref<String?>,
                      ^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:64:23: warning: unchecked cast of 'kotlin.Any?' to 'com.liuli.music.data.source.Ref<kotlin.String?>'.
                    r as Ref<String?>,
                      ^^^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:71:31: warning: unchecked cast of 'kotlin.Any?' to 'kotlin.collections.List<com.liuli.music.data.Song>'.
                val songs = o as List<Song>
                              ^^^^^^^^^^^^^
app/src/main/kotlin/com/liuli/music/data/source/b.kt:167:31: warning: unchecked cast of 'kotlin.Any?' to 'kotlin.jvm.functions.Function1<kotlin.Any?, kotlin.Any?>'.
                val click = r as Function1<Any?, Any?>
                              ^^^^^^^^^^^^^^^^^^^^^^^^
```

---

## 7. 环境根本做不到 / 仍缺什么

1. **无 javac**：JDK 11 仅 JRE。kotlinc 可解析 Java 源做符号分析但**不产出 class**；本脚手架不编译 `app/src/main/java` 为字节码，仅以签名桩参与类型检查。
2. **无 Android SDK / android.jar**：`android.*` 全部以**精确签名 Kotlin 桩**替代（仅类型检查，无运行时实现）；无法做 Android 运行期校验、无法生成 APK/AAR。`android.app.Application` 等桩的成员按公开 API 签名书写，但若 data 层用到未覆盖的 android 成员，会以 unresolved 暴露在 §4.3/§4.4。
3. **media3 / 部分依赖真实版本未暴露**：`app/build.gradle` 中 `kotlinx-serialization-json` 与 `media3` 标为 `1.x`；已确认 data 层不 import media3，故本批不受影响；若后续批次涉及 media3，需先从 `app/build.gradle`/gradle 缓存确认真实版本。
4. **compose 版本偏差**：缓存为 1.7.6，build.gradle 写 1.7.5；data 层仅用少量稳定 API，签名层面兼容，但严格一致性需在有 Android SDK + Gradle 时对齐。
5. **反编译 Java 不完整**：`libs/`（4689 个 .java）与 `app/src/main/java`（365 个 .java）为 JADX 反编译产物，存在混淆、泛型擦除、缺失父类型/方法体；签名桩覆盖 data 直接引用 + FORCE 种子 + 终编译暴露的传递类型（当前 169 个生成桩），个别传递混淆类型仍需补桩或在有完整依赖时解析。
6. **整根 Java 源不可行**：见 §1 任务#4 实证（1618 错 + redeclaration），不能作为源根直接编译。
7. **不能打包/出 APK**：本任务只做编译校验脚手架与错误清单；不运行 `_parallel_kt/merge_and_check.py`，不打包。

---

## 8. 分类方法学与口径

- **stub缺口**（严格）：消息直接点名脚手架缺失的类型/FQN —— `cannot access class 'X'`（缺传递类型/父类型）或类型型 `unresolved reference 'X'`（外部包根/混淆类名）。每条都能在 §4.3 指出 FQN。
- **真实代码**：其余全部 —— 裸成员 unresolved、语法错误、类型/推断/重载/参数错误、已知 API 误用（如 `Http.kt:121` 直接调用 okhttp 4.x 内部 `FormBody` 构造器）、内部门面问题（JsonKt/INSTANCE/OriginTag）、缺 import（FileFilter/coroutineContext/LyricLineRenderer 包名大小写）。每条都在 §4.4 给出 `文件:行号` 与编译器原文语义。
- **环境限制**：工具链/环境层面错误；本轮编译日志中为 0（环境缺失已通过桩与缓存绕过，剩余平台缺口在 §7 文字说明）。
- **级联保守处理**：接收者未解析引发的成员/推断/mismatch 级联不强行归因，统一计入真实代码（位置明确、可分派），并在 §5 单列外部类型参与的 mismatch 供复核；下一批修复根因后以重新编译结果为准。
- 分类由 `_build/work/make_errors_tsv.py` 自动生成，规则可审计、可调整；`_build/errors.tsv` 为无表头 TSV，供下一步按文件分派修复。

## 9. 一键复现与自检

```bash
cd /home/user/Doubao/chats/38459198437347330/琉璃音乐_还原工程
bash _build/compile.sh 2>&1 | tail -40
wc -l _build/errors.tsv
```

- `compile.sh` 每次重建 `_build/stubs/generated`、`_build/stubs/java`、`_build/out/cur`、`errors.tsv`、`compile_report.md`；`_build/libs` 依赖幂等复用（缺失才下载/复制/解包），重复执行错误总数与 `errors.tsv` 内容一致。
- 报告错误总数 0 == `wc -l _build/errors.tsv` = 0。
