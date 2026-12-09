/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.AppearanceKt
 */
package com.liuli.music.data;

import java.util.List;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class AppearanceKt {
    private static final List<HomeBlock> DefaultHomeBlocks = AbstractC1307o.W(HomeBlock.BANNER, HomeBlock.ENTRIES, HomeBlock.DAILY, HomeBlock.STYLES, HomeBlock.PLAYLISTS, HomeBlock.TOPLISTS);

    public static final List<HomeBlock> getDefaultHomeBlocks() {
        return DefaultHomeBlocks;
    }
}
