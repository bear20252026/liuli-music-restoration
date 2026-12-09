# 琉璃音乐 v1.1.8 — 还原工程

从 `base.apk.1`（`com.liuli.music` 1.1.8 / versionCode 19）反编译并重组得到的可阅读工程。

原始 APK 6.6 MB，单 `classes.dex`（4.88 MB），Kotlin 2.0.21 + Jetpack Compose + Media3。

## 这次“还原”做了什么

| 项目 | 反编译原始产物 | 本工程 |
| --- | --- | --- |
| Java 文件 | 5054 个平铺在一起 | 应用代码 **365** 个（`app/`）+ 三方库 **4689** 个（`libs/`）分开 |
| 目录结构 | 全部按混淆后的短包堆放 | `app/src/main/{java,res,AndroidManifest.xml}` 标准 Android 布局 + `libs/` 参考源码 |
| 类名 | 全部 `C0890A`、`AbstractC1074d1` 式 | **35 个类**改为语义名（入口 + 主要页面/动作），其余保留原名 + 中文注释头 |
| 类职责 | 无 | 365 个应用类每个文件头都有【推断职责】【判断依据】 |
| 索引 | 无 | `docs/03_类索引.csv` 全量对照表 |
| 构建信息 | 无 | `app/build.gradle` 还原 AGP/Kotlin/依赖版本 |

**重命名的 35 个类**：从入口链（`ServiceLocator`/`AppTheme`/`MainScreen`）一路命名到主要页面与动作（`NowPlayingScreen`、`PlaylistDetailScreen`、`SettingsScreen`、`PlaybackQueue`、`PlaybackErrorHandler`、`ShareCardBuilder`…），完整对照表见 `docs/02_混淆对照表.md`。

命名只做**类型位置**的替换（`import`、`new`、参数/返回值、强转），并逐条做冲突预检：凡是与包名、方法名、局部变量同名的（如 `l3.k0` 撞 `Composer.k0()`、`k3.w0` 撞包名 `w0`、`m3.D0` 撞 `A2/W` 里的同名方法）一律放弃，改用注释说明，避免“改得好看但编译不过”。剩余候选与建议名见 `docs/05_命名建议.md`。

## 目录

```
琉璃音乐_还原工程/
├── README.md                    本文件
├── 原始APK.apk                  原包（比对用）
├── app/
│   ├── build.gradle             依赖与构建参数（版本从 APK 的 META-INF 还原）
│   └── src/main/
│       ├── AndroidManifest.xml  已还原为明文
│       ├── java/                365 个应用类
│       │   ├── com/liuli/music/     业务层（193 个，未混淆，最易读）
│       │   ├── k3/ m3/ l3/ j3/      UI 主体（混淆）
│       │   └── …                    回调/工具类
│       ├── kotlin/              data 层 Kotlin 改写（83 个 .kt，与 java 树并存，java 未改）
│       │   └── com/liuli/music/data/{,source/}
│       ├── res/                 资源（strings、drawable、values…）
│       ├── assets/              仅 dexopt 基线文件
│       └── jniLibs/             仅 androidx.graphics.path 四个 ABI
├── libs/                        三方库反编译源码（只读参考，不参与编译）
└── docs/
    ├── 01_阅读指南.md           架构、启动/搜索/播放/下载/歌词链路、阅读顺序
    ├── 02_混淆对照表.md          35 个重命名对照 + 混淆包 → 功能主题
    ├── 03_类索引.csv             365 个应用类：原类名 / 新位置 / 职责 / 依据
    ├── 04_调用关系.md            入口链、主要页面下游依赖、枢纽类排行
    ├── 05_命名建议.md            未应用的候选类名（单字母类）与原因
    ├── 06_播放页逐屏导读.md      播放页 1016 行逐段拆解 + 8 种播放器样式与方法的对应
    ├── 07_Kotlin改写规范.md       data 层 Kotlin 改写的统一口径（映射表 / 可空性 / TODO 写法）
    ├── 08_Kotlin类映射表.csv      83 个主类逐类对照：Java → Kotlin → 改写方式 → 未还原点数
    └── 09_Kotlin改写结果.md       本轮结果统计、未还原点分布、已知遗留问题
```

## 怎么打开 / 怎么构建

> **当前状态：data 层 Kotlin 源码已通过 kotlinc 2.0.21 + 签名式桩的类型检查（2026-12-09 17:23 终跑 0 error，见 `_build/compile_report.md`）；但 APK 构建尚未验证——本机无 Android SDK / Gradle 分发，脚手架不产出 APK。** 即「**类型检查已过、APK 构建未验证**」：本工程仍是证据完备的可读源码，外加一套可在无 SDK 环境运行的符号级类型检查脚手架，不是「已验证可 `assembleDebug` 的工程」。
> 依赖坐标与版本已尽量按 APK 内证据还原（见 `app/build.gradle` 行尾注释）；本机**没有 Android SDK、没有 Gradle 分发**，标准 Gradle 构建未在本机执行。`_build/compile.sh` 只做签名桩口径的类型检查（见下方情况二），不能替代 APK 构建；直接 `assembleDebug` 仍可能失败，卡点包括：
> 1. **环境缺失**：无 Android SDK（无 `android.jar`、platform 34、build-tools），也无 Gradle 8.7 分发；
> 2. **`libs/` 是空壳参考源**：4689 个三方库反编译 `.java`（含空壳类、反编译失败类），不是可链接的 aar/jar，且已被排除在编译路径之外；
> 3. **混淆类型保留项**：`app/src/main/java`（365 个反编译 `.java`）仍保留混淆库 FQN（如 `b4.*`=kotlinx.serialization、`j3.*`=media3、`e4.*`=okhttp、`Q3.*`=coroutines.flow），真编译需按真实依赖公开 API 替换；data 层 Kotlin 已改用真实类型，仅 `source/ObfuscatedWeapiClient.kt` 等适配器内隔离少量混淆 FQN；
> 4. **R8 混淆与改写性质**：原始类名/方法名/包名缺失，Compose 代码为 Java 形态；data 层 86 个 `.kt`（83 还原件 + 3 新增解耦件）已在签名桩口径下通过类型检查，但它们是 Kotlin 重建件、并非原字节码的等价物，`app/src/main/java`（365 个反编译 `.java`）也未参与桩检查，能否 `assembleDebug` 仍取决于 AGP / 资源 / Compose 代码形态。

### 情况一：有 Android SDK + 网络的机器（标准构建路径）

前置：**JDK 17**、Android SDK Platform 34 与 Build-Tools 34.x、**Gradle 8.7**（与 AGP 8.5.2 / Kotlin 2.0.21 配套）。

```bash
cd 琉璃音乐_还原工程
# 工程当前未附带 gradle wrapper；若本机已装 Gradle 8.7，先生成 wrapper：
gradle wrapper --gradle-version 8.7
# 然后标准构建：
./gradlew :app:assembleDebug
# 预期产物（仅在源码可编译时）：app/build/outputs/apk/debug/app-debug.apk
```

`settings.gradle` 已配置 `google()` / `mavenCentral()`（插件解析另含 `gradlePluginPortal()`），`app/build.gradle` 已声明 Compose 编译器插件 `org.jetbrains.kotlin.plugin.compose:2.0.21`、`buildFeatures.compose = true`，Java 与 Kotlin 目标均为 17。三个原占位版本已落定：`androidx.media3:*:1.4.1`（classes.dex 内 `AndroidXMedia3/1.4.1` 版本串取证）、`kotlinx-serialization-json:1.7.3`（推断，Kotlin 2.0.21 兼容线，包内无版本文件）、`io.coil-kt:coil-compose:2.7.0`（2.x 主版本由 dex 包名证实，补丁号推断）。

**配置自洽不等于 APK 可构建**：data 层 86 个 `.kt` 已能通过 kotlinc + 签名桩的类型检查（0 error，见情况二），但 `assembleDebug` 能否成功仍取决于 AGP 8.5.2、Android 资源、Compose 代码形态以及 `app/src/main/java`（365 个反编译 `.java`，未参与桩检查）；`libs/` 已从编译路径移除（既不进 sourceSet，也不 `implementation files('libs')`），data 层是 Kotlin 重建件而非原字节码等价物。若 `assembleDebug` 报错，优先按报错核对 `app/build.gradle` 依赖与 `libs/` 参考源；不要把 `libs/` 加回 sourceSet，也不要 `implementation files('libs')`。

### 情况二：只有 JDK、没有 Android SDK 的机器（实测可用：签名桩类型检查）

工程内 `_build/compile.sh` 已落盘并实测通过（2026-12-09 17:23 终跑 **0 error**，`_build/errors.tsv` 0 行 / 0 字节）。它在**无 Android SDK** 环境下用 gradle 缓存里的 `kotlin-compiler-embeddable 2.0.21`（JDK 11 JRE 即可，无需 `javac`）编译 data 层 86 个 `.kt`（83 还原件 + 3 新增解耦件）；依赖与签名桩全部放在 `_build/` 内，不修改 `app/src/main`、`libs/`、`docs/`。

```bash
cd 琉璃音乐_还原工程
bash _build/compile.sh                       # 一键：备依赖 → 重生成签名桩 → kotlinc 类型检查 → 错误分类 → 生成报告
bash _build/compile.sh clean                 # 清掉桩/输出/tsv/报告（保留 _build/libs 依赖缓存）后重跑
bash _build/check_file.sh <who> <kt 路径>     # 单文件定向检查（中间产物带 WHO+PID 后缀，可并行）
```

- **能做什么**：对 data 层做符号解析与类型一致检查；自动生成 169 个混淆/app Java 签名桩 + android 手写桩 + R 桩，按可解析性保留 `extends/implements`；把错误分类为「真实代码 / 桩缺口 / 环境限制」，产出 `_build/compile_report.md`（环境、jar 清单、命令原文、四维分类、原始日志）与 `_build/errors.tsv`（文件 / 行号 / 信息 / 归类，行数 = 错误总数），原始日志在 `_build/compile_raw.log`。
- **不能做什么**：**不产出 APK/AAR**，不做 Android 运行期校验、资源处理与 DEX 打包；签名桩方法体为空，0 error 只证明「符号解析 + 类型一致」，**不证明运行时行为**；`app/src/main/java`（365 个 `.java`）未参与编译，`libs/`（4,689 个反编译 `.java`）仅作只读参考。它**不是** `./gradlew :app:assembleDebug` 的等价物，也不替代 Android SDK 构建。
- **前置与网络**：JDK 11（仅 JRE）、`$HOME/.gradle/caches` 内有 kotlin-compiler-embeddable 2.0.21 等 launch jar；首次运行需 Maven Central 可达以下载 okhttp 4.12.0 / kotlinx-serialization 1.7.3（`_build/libs` 幂等复用）。
- **工程无 gradle wrapper**：`gradlew` / `gradlew.bat` / `gradle/wrapper/` 均不存在；标准构建仍走情况一。

### 情况三：纯阅读（不构建）

- **业务层最易读**：`app/src/main/java/com/liuli/music/`（193 个未混淆类），入口从 `App.java` 开始；其余 `app/src/main/java/k3/ m3/ l3/ j3/` 为混淆后的 UI 主体，文件头有【推断职责】。
- **data 层 Kotlin 改写**：`app/src/main/kotlin/com/liuli/music/data/`（83 个 `.kt`，可读性交付，与 java 树并存）。
- **`libs/`**：4689 个三方库反编译 `.java`，**只读参考源，不参与编译**（未配置为 sourceSet，也没有 `implementation files('libs')`）；遇到 `b4.*`、`j3.*` 等混淆 FQN 时可在此对照原始 API 形态。
- **`docs/`**：索引与导读——`01_阅读指南.md`（链路图与阅读顺序）、`03_类索引.csv`（365 个应用类对照，可按中文界面文案检索）、`04_调用关系.md`、`06_播放页逐屏导读.md`、`08_Kotlin类映射表.csv` / `09_Kotlin改写结果.md` 等。
- **`原始APK.apk`**：原包，仅作比对取证用。

阅读建议：① 只想读代码就用 Android Studio / IDEA 打开本工程，从 `App.java` 开始；② 按图索骥先看 `docs/01_阅读指南.md` 的链路图，再跳到对应文件；③ 找某个界面在 `docs/03_类索引.csv` 里按“关键界面文案”搜中文即可定位；④ 想读懂播放页直接看 `docs/06_播放页逐屏导读.md`，里面给了 6 个 Compose 反编译套路和 7 个样式渲染器的行号。

## 还原到什么程度（务必先看）

- **能还原的**：Java 结构、业务逻辑、接口地址、数据模型、界面文案、资源、依赖版本。
- **不能还原的**：原始类名/方法名/包名。发布包被 R8 混淆且**没有附带 mapping.txt**，Kotlin `@Metadata` 注解也被整体剥离（校验过：5235 个类里 0 个保留 Metadata），因此无法自动恢复命名。
- 因此 UI 层类名仍是 `C0921k` 这类，但每个文件顶部都标了推断职责，可按功能检索。
- Compose 代码是 Java 形态：`Composer`、`$composer`、`$changed` 是编译器生成参数；`suspend` 函数被还原成 `switch(label)` 状态机。这类结构无法还原成 Kotlin 源码，只能读懂逻辑。
- jadx 全局有 1663 处 `Code restructure failed`（以等价跳转呈现）、55 个类反编译失败（集中在 `libs/`）。

依赖版本：AGP 8.5.2、Gradle 8.7、Kotlin 2.0.21、Compose 1.7.5、Material3 1.3.1、Lifecycle 2.8.7、Navigation 2.8.4、OkHttp 4.12.0、Coroutines 1.9.0。

## 最新一轮改动（v5）：清零 57 处反编译遗留

v4 留下的 57 处 `// TODO: 反编译未能还原` 全部清掉，**没有一处用「看起来像」的推断顶替**：先把 `classes.dex` 用 baksmali 2.5.2 全量反汇编（5,235 个类），再逐方法对照 smali 指令与常量重写 Kotlin，每条改动留 `依据：_smali/…:Lx-Ly`（共 78 条证据注释）。

- **第三方库真实身份**：`b4`=kotlinx.serialization.json、`Q3`=coroutines.flow、`N3`=coroutines、`e4`=okhttp3、`o3.j`=kotlin.Pair、`B1/j3`=media3… 82 条类型 + 63 条方法映射，每条 ≥2 条独立证据（见 `_parallel_kt/v5/lib_map.md`）。**9 条证据不足的保留 FQN**（如 `e4.l` 是 R8 合并大类），逐条写明缺什么。另核实 `j3.C0854a` **不是库**而是应用自己的 Media3 缓存封装，换掉反而是错的。
- **`Http.resolvePage` 恢复 `Pair<String,String>`**（最终 URL + HTML），三个调用方同步；`importFromShare` 这才真正用上重定向后的地址。
- **四个主编排按 smali 逐段还原**：`DownloadRepo.run`(1052 条)、`RecommendEngine.buildDaily`(2845)、`buildStyle`(1082)、`HomeRepo.refreshGradually`(788)。
- **`UiPreset.getSpec()`** 从 20 条 `const` 位掩码反推「哪些字段显式覆盖」，10 套预设逐个解出。
- **三个缺失描述符**（PoolSnapshot / LibraryData / AppSettings）用 `$$serializer.smali` 复核，结论是字段本来就对，0 处改动。
- 顺带纠正 v4 的 18 处「能跑但语义错」（`trimEnd` 当成排序、`e4.l.q` 当成排序、酷狗 specialid 用正则、`SourceManager.resolve` 循环结构、`hasMore` 比较符、5sing 专辑名分支反转、B站 `Song.id` 格式…），逐条列在 `docs/10_反编译遗留修复清单.md`。
- 结果：`TODO` 0、`无法还原` 0、Kotlin 9,595 行（+1,294）、Java 树 0 改动、独立复核 27 条断言**0 处不一致**。

> 仍然是**可读性交付**：`libs/` 是反编译出的 Java 源集、里面 `b4.q` 等是空壳类，要真编译得先按真实依赖的公开 API 换掉源码集。证据不足的混淆类型保留 FQN，不做猜测替换。

## 上一轮改动（v4）：data 层 Kotlin 改写

`data` 包（纯数据/仓储层，不含 UI）的 **83 个主类**已改写为 Kotlin，输出在 `app/src/main/kotlin/com/liuli/music/data/`，与 `app/src/main/java/` 并存，**java 树一字未改**。

- 83 个 `.kt` ↔ 83 个主类，100% 覆盖；8,301 行 Kotlin（原 Java 17,006 行）。
- 28 个 `@Serializable data class` 用 `@SerialName` 还原字段名与顺序，`$$serializer`、`Companion.serializer()`、`$cachedSerializer$delegate` 全部删除。
- 17 个 `enum class` 保留 label/desc 等构造参数与全部中文取值。
- **105 个 `suspend fun`** 由 `Xxx$method$N` 状态机内联还原，不再有 `switch(label)`；`Composer`/`$changed`/Intrinsics 清零。
- 改写方式：自动 33 · 手工 22 · 部分 28；62 处无法确定的语义以 `// TODO: 反编译未能还原` 标注，没有伪代码填充。
- 逐类对照见 `docs/08_Kotlin类映射表.csv`，统计与已知遗留问题（混淆库 FQN 占位、`Http.resolvePage` 语义缩水等）见 `docs/09_Kotlin改写结果.md`。

> 注意：这批 `.kt` 是**可读性交付**，混淆库类型（`b4.*`、`Q3.*`、`N3.*`、`e4.*`、`j3.*`、`o3.j`）仍以原 FQN 占位，不具备直接编译条件。

## 最新一轮改动（v3）

- `docs/06_播放页逐屏导读.md`：把 1016 行的播放页按 15 个方法切开，确认 8 种 `PlayerStyle` 对应 7 个渲染方法（`u/a/q/b/c/v/p`，LYRIC 回落 `a`），并给每个方法加了中文 JavaDoc 注释。
- 命名复核：35 个重命名里有 17 个实现的是 `B3.a/c/e` 函数式接口（lambda 分派器），不是 UI 组件。其中 `k3.CompanionGreeting` 与实际用途不符，已改名为 `k3.UiActionDispatcher`（12 个文件 30 处引用同步更新）；`m3.AboutSettingsSection` 同类问题，列入待改。

## 关于版权与用途（务必阅读）

- 本仓库是对《琉璃音乐》v1.1.8 的**学习性逆向分析记录**，不是原作者发布的源码。
- 仓库内的 APK、图片、文案等资源的著作权归原开发者所有；代码为 jadx 反编译 + 人工可读化产物。
- 仅供学习与研究使用，**请勿用于商业用途或再分发**。如权利人认为不妥，请联系删除。
