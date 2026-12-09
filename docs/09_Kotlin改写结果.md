# 09 Kotlin 改写结果与遗留问题（v5）

> v6（2026-12-09）：补 3 个解耦件；weapi 簇收敛至 ObfuscatedWeapiClient；e4.l / m4.d / C3.w / B1.s 的 data 层引用归零。详见 docs/11。

data 层 **83 个主类 → 83 个 .kt**，全部落在 `app/src/main/kotlin/com/liuli/music/data/`（source 子包在 `.../data/source/`），
`app/src/main/java/` 下的 365 个 `.java` **一字未改**（校验：基线 `2026-12-08 18:52:41` 之后 0 个 `.java` 被写入）。

> **v6 更新（2026-12-09）——文件总数 83 → 86**：`find app/src/main/kotlin -name '*.kt' | wc -l` 实测 **86 = 83 还原件 + 3 新增解耦件**。3 个新增件**没有对应 Java 主类**，不改变 83 个还原件与 `08_Kotlin类映射表.csv` 的一一对应（详见 [`11_收尾轮记录（v6）.md`](11_收尾轮记录（v6）.md) §8）：
> - `data/source/WeapiClient.kt`：weapi 传输接口 `WeapiClient`（`newParams/toEncryptJson/get/postForm/postJson`）与有序参数接口 `WeapiParams`（`putString/putInt/putBoolean`），纯真实 Kotlin 类型，data 层只依赖接口。
> - `data/source/ObfuscatedWeapiClient.kt`：`WeapiClient` 的混淆字节码适配器，weapi 簇唯一隔离 `e3.g/e3.d/J2.a/b4.y/b4.r/L2.CookieProvider/e4.*` FQN 的边界，承接原 CookieTester 请求链与响应关闭（含 `addSuppressed`）语义。
> - `data/source/Ref.kt`：`internal class Ref<T>(var value: T?)`，替代原混淆单字段可变持有器 `C3.w`。

逐类对照见 [`08_Kotlin类映射表.csv`](08_Kotlin类映射表.csv)；改写规则见 [`07_Kotlin改写规范.md`](07_Kotlin改写规范.md)；
本轮（v5）修了哪些、依据是什么，见 [`10_反编译遗留修复清单.md`](10_反编译遗留修复清单.md)。

## 1. 总量

| 指标 | v4 | v5（本轮） |
| --- | --- | --- |
| 主类 / 产出 .kt | 83 / 83 | **83 / 83**（v5） |
| 产出 .kt 总数（v6 更新） | — | **86 = 83 还原件 + 3 新增解耦件**（v6，见文首注记与 docs/11 §8） |
| Java 主类代码行 | 17,006 | 17,006（未改） |
| Kotlin 代码行 | 8,301 | **9,595**（+1,294，来自把占位与空壳换成真实实现） |
| `suspend fun` | 105 | **106** |
| `@Serializable` 文件 / `@SerialName` | 28 / 149 | 28 / 149 |
| `data class` / `enum class` / `object` / `interface` | 30 / 17 / 7 / 2 | 55 / 17 / 7 / 1 |
| 改写方式 | 自动 33 · 手工 22 · 部分 28 | **自动 32 · 手工 51 · 部分 0** |
| `// TODO: 反编译未能还原` | 62 | **0** |
| `// 无法还原：…（证据：…）` | 5 | **0** |
| `依据：` 证据注释 | — | **78 条**（其中 48 条直接引 `_smali` 行号） |

## 2. 每类都做了哪些还原

| 反编译产物 | 处理 |
| --- | --- |
| `$$serializer` + `Companion.serializer()` + `$cachedSerializer$delegate` | 删除，改 `@Serializable` + `@SerialName`；28 个文件完成。其中 PoolSnapshot / LibraryData / AppSettings 三个描述符缺失的类，已用 `$$serializer.smali` 复核字段序、必填/默认与可空性 |
| `$stable`、`copy$default`、`componentN`、合成构造 | 删除，由 data class 生成；`copy$default` 的位掩码语义在 `UiLayout`/`UiPreset` 里按 smali 反推并落注释 |
| `$VALUES` / `$ENTRIES` / `values()` / `valueOf()` / `getEntries()` | 删除，改 `enum class`；17 个枚举中文取值逐条对齐 |
| `C3.l`（Intrinsics）、`o3.z`（Unit）、`t3.a`（COROUTINE_SUSPENDED） | 删除 |
| `Xxx$method$N`（`AbstractC1548i` 状态机） | 106 个 suspend 函数按 `invokeSuspend` 真实逻辑内联，不再生成状态机类 |
| `XxxKt` 文件类（JsonKt / HttpKt / ModelsKt / AppearanceKt / CacheRepoKt / SettingsRepoKt） | 还原为顶层函数与顶层属性 |
| 合成 lambda 类（data 根 `a`–`h`、source `a`/`b`） | 保留原类名（不改名以免与 02/05 号文档冲突），KDoc 写清分派职责；本轮把 `B3.a/B3.c` 等函数接口统一换成 `kotlin.jvm.functions.Function0/Function1` 并同步调用点 |
| 混淆库类型（`b4.*` `Q3.*` `N3.*` `e4.*` `o3.*` `B1.*` `j3.*` 等） | 身份已取证，能替换的换成真实库类型（Json 家族 / Flow / 协程 / OkHttp / Pair / Media3）；证据不足的保留 FQN 并写明缺什么 |

## 3. 未还原点：清零

| 类 | v4 缺口 | v5 状态 |
| --- | --- | --- |
| DownloadRepo.kt | 7（`run` 主状态机） | **0** — `run` 按 smali L818–L2108 逐段还原 |
| BilibiliSource.kt | 6 | **0** — 含候选两阶段选择、audio id→Quality、cookieHeader 加解锁、`Song.id="bvid\|cid"` |
| QQSource / KugouSource / MiguSource / RecommendEngine | 4 / 4 / 4 / 4 | **0** — 请求体序列化、字符串工具、`buildDaily`(2845) / `buildStyle`(1082) 全部落地 |
| source/SourceManager.kt | 3 | **0** — `resolve` 的 label4 / label5 已静态定死 |
| CacheRepo / HomeRepo / LibraryRepo / LyricRepo | 3 / 2 / 2 / 2 | **0** — 图片缓存双路清理、`refreshGradually` 顺序编排、缓存键与原子写 |
| UiPreset.kt | 1 | **0** — 10 套预设的 low/high 掩码逐个从 smali const 解出 |

另有 Http.kt（2）、JsonKt.kt、SettingsRepo.kt、AccountRepo.kt、Catalog.kt、VisualAssets.kt、f.kt、h.kt、b.kt、LrcParser.kt 等共 20 余处单点缺口，均在本轮清零。

**全工程 `TODO` 与 `无法还原` 均为 0，且不存在「为了清零而编造」的实现**——独立复核 27 条断言的结论见第 6 节。

## 4. 真正还没解决的（不是改写遗漏，是外部信息缺失）

1. **9 类混淆库身份证据不足，保留 FQN**：`e4.l`（app 树 1325 行 R8 合并大类，混 okhttp TLS / 协程 / 集合 / 业务，缺合并前边界）、`q3.C1362b`、`m4.d`、`J2.a`、`g0.C0743u`、`C3.w`、`N3.y`、`B1.s`、`e4.z.b(C0692d)`。逐条缺证理由见 `_parallel_kt/v5/lib_map.md` §3。
   > **v6 更新（2026-12-09）**：上述 9 条已全部收口，逐条终态见 [`11_收尾轮记录（v6）.md`](11_收尾轮记录（v6）.md) §2 归宿表。data 层代码级引用归零情况：`e4.l`（8 个调用点全部替换为 `listOf`/`response.close()`/`mutableListOf`，CookieTester 点并入适配器）、`m4.d`（`source/a.kt` 改 `Int.coerceIn`）、`g0.C0743u`（`h.kt` 改 `androidx.compose.ui.graphics.Color`）、`C3.w`（改 `Ref<T>`）、`B1.s`（`f.kt` 三处改字符串模板，且更正为 StringBuilder 拼接、非 Closeable）均为 **0**；`q3.C1362b` 裁定等价 `MutableList` 并已迁 `mutableListOf`；`N3.y` 裁定 `withTimeoutOrNull`/`delay`（data 层本就只有注释、无代码调用）；`e4.z.b` 裁定 `Request.Builder.cacheControl(CacheControl)`（无调用点，仅落书面结论）；`J2.a` 在 data 层经 `WeapiClient` 接口解耦，FQN 仅保留于 `ObfuscatedWeapiClient` 适配器内部（3 条字节码不可分理由见 docs/11 §4.6）。
2. **应用自有类保留原 FQN（它们不是库，换掉反而错）**：`j3.C0854a`（Media3 SimpleCache 封装，`App.java` L60/L82 注入）、`L2.CookieProvider`、`i3.ServiceLocator`、`k3.w0`、`N2.b`、`l3.N`、`m3.*`、`a4.ShareCardBuilder`、`e3.g`/`e3.d`。
3. **CookieTester.kt 与 NeteaseSource.kt 的 weapi 簇**：请求链与 `e3.g.y`/`e3.d.M` 门面（返回混淆 `e4` 类型）以及 `J2.a.p0/o0`（吃 `b4.y`）深度耦合，局部换真实类型会造成类型不闭合，故整簇保留并写明耦合点。
   > **v6 更新（2026-12-09）**：已用「接口 + 适配器」解耦——新增 `WeapiClient`/`WeapiParams` 接口与 `ObfuscatedWeapiClient` 适配器，`NeteaseSource`/`CookieTester`/`source-a`/`source-b`/`QishuiSource` 改依赖真实类型接口；`J2.a`/`b4.y`/`e3.g`/`e3.d`/`L2.CookieProvider` 仅在适配器边界内保留（3 条字节码不可分理由见 [`11_收尾轮记录（v6）.md`](11_收尾轮记录（v6）.md) §4.6）。响应关闭语义（成功 `close()`、异常 `close()`+`addSuppressed`）由适配器统一承接，见 docs/11 §5。
4. **仍不能直接编译**：`libs/` 是 jadx 反编译出的 Java 源集，`b4.q` 等类为空壳（缺构造器）、`Q3.T`/`i4.h`/`b4.x` 为 internal 实现类，需要按真实依赖的公开 API 做一次「源码集替换 + 编译验证」才能真正构建。本轮交付的是**证据完备的可读源码**，不是可构建工程。
   > **v6 更新（2026-12-09）**：构建配置已收口（`app/build.gradle` 5 处改动、`settings.gradle` 补仓库、三个占位版本定稿、`libs/` 移出编译源集，详见 [`11_收尾轮记录（v6）.md`](11_收尾轮记录（v6）.md) §7）；编译验证由 `_build/` 批次（kotlinc + stub）执行，结论待回执，本文件不预填。
5. **动态行为未做运行期验证**：所有结论均为 smali 静态取证（控制流 + 常量 + 寄存器槽位），未跑真机。
6. **`extractPlaylistId` 可空性不统一**：`MusicSource` 声明 `String?`，Bilibili/Kugou/Migu/QQ 覆盖为 `String`（Kotlin 允许协变不报错），五种音源 6 个实现写法不一致，建议后续统一。

## 5. 一致性校验（本轮结果）

```bash
python3 /home/user/Doubao/chats/38459198437347330/_parallel_kt/merge_and_check.py
# 主类总数      : 83
# 映射表行数    : 83
# 多余 .kt      : 无
# 改写方式分布  : {'手工': 51, '自动': 32}
# TODO 点合计   : 0
# 问题数        : 0
```

> **v6 更新**：`merge_and_check.py` 已新增 `ADDED_V6 = {"WeapiClient.kt", "ObfuscatedWeapiClient.kt", "Ref.kt"}` 白名单（脚本 L134），把 3 个无 Java 主类的新增解耦件排除出「多余 .kt」，输出口径改为 `.kt 文件总数: 86（还原件 83 + v6 新增解耦件 3）`（脚本 L143-147）。该脚本会重写 `docs/08_Kotlin类映射表.csv`，本轮按硬约束**未运行**，CSV 由父 agent 负责生成。

脚本逐类检查：`.kt` 是否存在、包名是否为 `com.liuli.music.data(.source)`、`【Kotlin 改写】` 是否标注、
`部分` 是否真有「无法还原」记录、`自动/手工` 是否误带记录、代码区（排除注释）是否残留
`Composer / $changed / $$serializer / cachedSerializer / InterfaceC1488d / copy$default / $stable`。

## 6. 独立复核结论

另起一路**只读审计**（不采信任何「已还原」声明，自己重新定位 smali 行号），对 6 组共 **27 条关键断言**逐条求证：

| 组 | 对象 | 断言 | 一致 | 不一致 |
| --- | --- | ---: | ---: | ---: |
| A | RecommendEngine.buildDaily | 8 | 8 | 0 |
| B | RecommendEngine.buildStyle | 4 | 4 | 0 |
| C | DownloadRepo.run | 4 | 4 | 0 |
| D | HomeRepo.refreshGradually | 3 | 3 | 0 |
| E | UiPreset.getSpec | 3 | 3 | 0 |
| F | SourceManager.resolve | 5 | 5 | 0 |

**结论：可信，0 处不一致。** 其中 4 条是「证伪型」检查（是否存在 `.tmp` 改名、是否有 `B1.u` 缓存写入、`run` 内是否有重试、循环后是否有兜底解析），全部确认「不存在」——即那些实现是**没写**，而不是**写了假的**。详见 `_parallel_kt/v5/V1_audit.md`。

## 7. 怎么读

- 想对照看：IDE 里 `app/src/main/kotlin` 与 `app/src/main/java` 同名文件并排打开；
- 想知道某类改了多少、依据什么：查 `08_Kotlin类映射表.csv` 的「改写方式 / 未还原点数量 / 备注」三列；
- 想知道某段逻辑凭什么这么写：搜 `依据：`，78 条证据注释里 48 条直接给了 `_smali/…:Lx-Ly`；
- 想接着补：先看 `10_反编译遗留修复清单.md` 的「仍未解决」一节，那里列的是**缺什么证据**，不是没干完的活。
