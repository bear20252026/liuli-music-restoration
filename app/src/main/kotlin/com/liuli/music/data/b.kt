/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.b
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlin.jvm.functions.Function1

/**
 * 合成 lambda 分派器（原 `b implements B3.c`，即 Function1）。
 *
 * 按构造参数 `n` 分派：
 * - `n = 0` → `AccountRepo.f(o, p, q, accounts)`；
 * - `n = 1` → `AccountRepo.b(o, p, q, accounts)`；
 * - `n = 2` → `AccountRepo.e(o, p, q, accounts)`；
 * - `default` → `LibraryRepo.renamePlaylist$lambda$9(o, p, q, libraryData)`（重命名歌单）。
 *
 * 字段 `o`/`p`/`q` 为三个 String（账号/歌单标识、名称等）。
 *
 * 原为编译器合成的 lambda 类；惯用等价写法为按 `n` 分支返回对应 lambda。
 */
class b(
    private val o: String,
    private val n: Int,
    private val p: String,
    private val q: String,
) : Function1<Any?, Any?> {

    override fun invoke(obj: Any?): Any? = when (n) {
        0 -> AccountRepo.f(o, p, q, obj as PlatformAccounts)
        1 -> AccountRepo.b(o, p, q, obj as PlatformAccounts)
        2 -> AccountRepo.e(o, p, q, obj as PlatformAccounts)
        // default 分支依据 b.smali 顶部 fall-through：LibraryRepo.j(o,p,q,data)
        // （即 renamePlaylist$lambda$9 合成桥；LibraryRepo.kt 已内联，非 WD 清单，见回执）。
        else -> LibraryRepo.j(o, p, q, obj as LibraryData)
    }

    // 三分支已由 smali 锁定为 AccountRepo 的三个合成桥（b.smali 调用描述符 + AccountRepo.smali 方法体）：
    // - n=0 → AccountRepo.f(platform,id,label,accounts) = rename$lambda$9
    //   （_smali/com/liuli/music/data/b.smali:L98；_smali/com/liuli/music/data/AccountRepo.smali:L346-L354）；
    // - n=1 → AccountRepo.b(platform,id,status,accounts) = setStatus$lambda$11
    //   （b.smali:L83；AccountRepo.smali:L222-L230）；
    // - n=2 → AccountRepo.e(platform,activeId,cookie,accounts) = set$lambda$13
    //   （b.smali:L68；AccountRepo.smali:L336-L344）；
    // - default → LibraryRepo.j(...) = renamePlaylist$lambda$9（b.smali:L53）。
    // 注：AccountRepo.kt 已把这三个 lambda 内联进 rename/setStatus/set 的 mutate{}，
    // 未再声明 f/b/e；本轮按 b.smali 原样保留 FQN 调用，下一批合并时决定补桥或改调公开方法。
}
