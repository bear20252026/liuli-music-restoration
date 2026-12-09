/*
 * 【Kotlin 改写】P3_weapi 批次新增
 * 【替代语义】原混淆单字段可变持有器 C3.w（libs/C3/w.java:L6-L12：`public final class w implements Serializable`，
 *   唯一 public 字段 `Object f1301n`，`toString()` = `String.valueOf(f1301n)`）。
 * 【字节码依据】_smali/C3/w.smali:L11 字段声明 `n:Ljava/lang/Object;`（public，非 final），
 *   构造仅 `invoke-direct Object.<init>`，无其它方法体；QishuiSource.smali:L786-L792 两次
 *   `new-instance LC3/w;` 后直接写 `n` 字段承载歌单标题/封面。
 * 【语义对齐】可空、可变、public 字段；泛型写实（原字节码擦除为 Object，手写 Kotlin 用 Ref<T> 保留元素类型）。
 *   原 `C3.w.n` 读写分别对应 `Ref.value` 的读/写；`toString()` 语义由 Kotlin 默认 data/普通类 toString 承担，
 *   调用点仅做 `as? String` 取值，不依赖其 toString。
 */
package com.liuli.music.data.source

/**
 * 单字段可变持有器（替代原 `C3.w`）。
 *
 * @param T 持有值的静态类型（QishuiSource 标题/封面均为 [String]?）
 */
internal class Ref<T>(var value: T?)
