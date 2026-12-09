/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.e
 */
package com.liuli.music.data;

import java.io.File;
import java.io.FileFilter;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        boolean invokeSuspend$lambda$0;
        invokeSuspend$lambda$0 = CacheRepo$autoClean$2.invokeSuspend$lambda$0(file);
        return invokeSuspend$lambda$0;
    }
}
