/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.d
 */
package com.liuli.music.data;

import java.io.File;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9013n;

    public /* synthetic */ d(int i5) {
        this.f9013n = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        boolean dirSize$lambda$0;
        LibraryData clearRecent$lambda$22;
        switch (this.f9013n) {
            case 0:
                dirSize$lambda$0 = CacheRepo.dirSize$lambda$0((File) obj);
                return Boolean.valueOf(dirSize$lambda$0);
            case 1:
                clearRecent$lambda$22 = LibraryRepo.clearRecent$lambda$22((LibraryData) obj);
                return clearRecent$lambda$22;
            default:
                return RecommendEngine.a((Source) obj);
        }
    }
}
