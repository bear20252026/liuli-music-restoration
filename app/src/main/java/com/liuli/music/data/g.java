/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.g
 */
package com.liuli.music.data;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9018n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f9019o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f9020p;

    public /* synthetic */ g(String str, List list) {
        this.f9019o = str;
        this.f9020p = list;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f9018n) {
            case 0:
                return LibraryRepo.d(this.f9019o, this.f9020p, (LibraryData) obj);
            default:
                return LibraryRepo.i(this.f9019o, this.f9020p, (LibraryData) obj);
        }
    }

    public /* synthetic */ g(List list, String str) {
        this.f9020p = list;
        this.f9019o = str;
    }
}
