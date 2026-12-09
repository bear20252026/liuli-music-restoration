# 07 Kotlin 改写规范（data 层并行改写统一口径）

本轮把 `app/src/main/java/com/liuli/music/data/` 下的 **83 个主类**改写成 Kotlin，输出到**独立目录**，
Java 树一字不动。本文是全部改写者必须遵守的唯一口径，冲突时以本文为准。

## 1. 目录与文件

| 项目 | 规定 |
| --- | --- |
| Kotlin 输出根 | `app/src/main/kotlin/com/liuli/music/data/` |
| source 子包 | `app/src/main/kotlin/com/liuli/music/data/source/` |
| 文件名 | 类名 + `.kt`，**不重命名**（`a.java` → `a.kt`，`Quality.java` → `Quality.kt`） |
| 包名 | 与原 Java 一致：`package com.liuli.music.data` / `com.liuli.music.data.source` |
| 禁止 | 不修改/删除 `app/src/main/java/**` 任何 `.java`；不生成 `Xxx$yyy$2.kt` 或 `Xxx$$serializer.kt`；不生成 `.java` |

## 2. 文件头（强制）

```kotlin
/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】<从原文件原样复制>
 * 【判断依据】<从原文件原样复制，没有就保留空>
 * 【原始类名】com.liuli.music.data.Xxx
 * 【Kotlin 改写】自动 | 手工 | 部分
 */
```

- 四个【】条目**原样迁移**，不改措辞、不补推测；仅当原注释明显写错（如整包都写「UI 组件/辅助类（推断）」但其实是数据模型）时，保留原文并在其后用 `（改写者注：…）` 补充。
- `【Kotlin 改写】` 取值：
  - `自动` —— 纯结构映射（POJO→data class、枚举、常量），无语义推断，无 TODO；
  - `手工` —— 有语义重写（协程内联、工具函数惯用化），无 TODO；
  - `部分` —— 文件内含 `// TODO: 反编译未能还原`。

## 3. 结构映射表

| 反编译形态 | Kotlin 还原 |
| --- | --- |
| `final class` + 全 final 字段 + 构造 + `getX()` + `equals/hashCode/toString` + `copy/componentN` + `copy$default` + `$stable` | `data class`（删除全部合成成员，主构造写属性） |
| `extends Enum<X>` + `$VALUES`/`$ENTRIES`/`values()`/`valueOf()`/`getEntries()` | `enum class`，构造参数保留为 `val` 属性，中文值原样 |
| 有 `INSTANCE` 或 `Companion` 且无实例状态的工具类 | `object` |
| `interface`；`sealed`（子类同文件） | `interface` / `sealed interface` |
| `@W3.e` + `X$$serializer` + `Companion.serializer()` + `$cachedSerializer$delegate` | `@Serializable` + `@SerialName("原字段名")`，**字段名与顺序以序列化器描述符为准**；删除 Companion/serializer/delegate |
| `public final Object foo(..., InterfaceC1488d cont)` + `AbstractC0419y.B(...)` + `X$foo$1/$2` | `suspend fun foo(...)`，把 `X$foo$N.invokeSuspend` 的真实逻辑内联进函数体 |
| `C3.l.f(x, "name")` | 参数/属性非空；不生成判空代码 |
| `C3.l.a(a, b)` | `a == b` |
| `o3.z` / `Unit` | `Unit` |
| `t3.a`（COROUTINE_SUSPENDED 哨兵）、`InterfaceC1488d`、`label` 字段 | 全部删除 |
| `e3.d.a0(obj)`（`RESULT` 解包）、`e3.d.J(t)`（吞异常）、`f1.AbstractC0703a` 等 | 删除解包调用；吞异常处保留空 `catch` + 注释 |
| `v.Z(true, s, "x")` / `v.Y(false, s, ".tmp")` | `s == "x"` / `endsWith(".tmp")`，必要时行尾注释原调用 |
| Compose 产物（`Composer`、`$changed`、`$default`、`remember`） | data 层不应出现；若出现，删除并加 `// TODO: 反编译未能还原` |

## 4. 可空性判定

1. 构造/入口处有 `l.f(x, "x")`，或紧随其后 `x.hashCode()` / `x.length()` 的 → **非空**。
2. 有 `if (x == null)`、`x?.`、`= null` 默认值、或 `l.a` 前隐式判空的 → **可空**（`X?`）。
3. 序列化类：描述符字段（`u4.m("name", false)`）里的 `false` 表示**无默认值=必填非空**；`true` 表示有默认值。
4. 拿不准就非空 + 行尾 `// TODO: 反编译未能还原（可空性未定）`，不要随手加 `?`。

## 5. 无法还原时（硬规则）

- **不编造**：不许臆造 API、字段、取值范围、协议参数。
- 混淆的库类型（`j3.C0854a`、`N2.j`、`B1.u`、`K2.a`…）**保留原 FQN 作为类型占位**，行尾或上方加：
  `// TODO: 反编译未能还原（j3.C0854a，疑似音频磁盘缓存）`
- 逻辑分支无法判断 → 函数内写 `// TODO: 反编译未能还原`，函数 KDoc 补一句「原逻辑见 `Xxx$yyy$2.java` 第 N 行」。
- 单类过大（>500 行）或状态机过密（≥5 个 `$xxx$N`）→ 允许 `部分改写`：保留完整签名 + 可确定的分支，其余集中到文件末尾：

```kotlin
// TODO 清单（部分改写，待补）
// 1. refreshGradually 的分页并发合并逻辑（原 HomeRepo$refreshGradually$2$1..$4）未还原
// 2. ...
```

## 6. 惯用化细则

- `getX()` → 属性；`isX()` → `val isX`；`setX()` → `var`。
- 单例里的工具/工厂函数 → `companion object`；`object` 类直接写成员。
- `XxxKt.java`（`JsonKt`、`HttpKt`、`ModelsKt`、`AppearanceKt`、`CacheRepoKt`、`SettingsRepoKt`）→ **顶层函数/扩展属性**，文件名不变，包不变。
- `long` 位掩码/字节数/时间戳 → `Long`，字面量加 `L`；计数/索引 → `Int`。数字可读性：`1500000` → `1_500_000`。
- 集合：Java 手工循环 + `AbstractC1306n.F0(x)` 之类 → `for (e in x)` / `map` / `filter` / `sumOf`；`HashMap` 遍历 → `for ((k, v) in map)`。
- 可空链：`if (x != null) x.foo()` → `x?.foo()`。
- 回调接口（`B3.c/e` 等）→ 函数类型 `(T) -> R` 或 `suspend (T) -> R`；`X$lambda$N` 合成类不再生成，直接写 lambda。

## 7. 逐类映射表（每个改写者都要产出）

写入 `_parallel_kt/kt_mapping/batch_<X>.csv`，UTF-8（不必 BOM），表头固定：

```
原Java文件,Kotlin文件,改写方式,未还原点数量,备注
```

- `原Java文件`：相对 `app/src/main/java/com/liuli/music/data/` 的路径，如 `source/QQSource.java`；
- `Kotlin文件`：相对 `app/src/main/kotlin/com/liuli/music/data/` 的路径；
- `改写方式`：`自动` / `手工` / `部分`（与文件头一致）；
- `未还原点数量`：该 `.kt` 内 `// TODO: 反编译未能还原` 出现次数（整数，可为 0）；
- `备注`：一句中文说明，含逗号时整体加半角双引号。

## 8. 交付前自检（必须逐条执行并在回执里贴出结果）

```bash
KT=/home/user/Doubao/chats/38459198437347330/琉璃音乐_还原工程/app/src/main/kotlin/com/liuli/music/data
grep -L "【Kotlin 改写】" $KT/*.kt $KT/source/*.kt      # 必须无输出
grep -rn "Composer\|\$changed\|\$\$serializer\|cachedSerializer\|copy\$default" $KT   # 必须 0 行
grep -rn "^package " $KT | grep -v "com.liuli.music.data"   # 必须无输出
```

另外自查：分配清单里每个类都有对应 `.kt`；CSV 行数 = 分配类数；无同名文件冲突。

## 9. 参考样本（已冻结，照此风格写，不要另立风格）

- `app/src/main/kotlin/com/liuli/music/data/Quality.kt` —— 枚举 + companion（自动/手工）
- `app/src/main/kotlin/com/liuli/music/data/Banner.kt` —— `@Serializable data class`
- `app/src/main/kotlin/com/liuli/music/data/CacheRepo.kt` —— suspend 状态机内联 + TODO 标注
