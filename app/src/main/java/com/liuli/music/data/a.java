/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.a
 */
package com.liuli.music.data;

import C3.l;
import m3.D1;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9005n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f9006o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f9007p;

    public /* synthetic */ a(String str, int i5, String str2) {
        this.f9005n = i5;
        this.f9006o = str;
        this.f9007p = str2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        PlatformAccounts remove$lambda$6;
        PlatformAccounts activate$lambda$7;
        switch (this.f9005n) {
            case 0:
                remove$lambda$6 = AccountRepo.remove$lambda$6(this.f9006o, this.f9007p, (PlatformAccounts) obj);
                return remove$lambda$6;
            case 1:
                activate$lambda$7 = AccountRepo.activate$lambda$7(this.f9006o, this.f9007p, (PlatformAccounts) obj);
                return activate$lambda$7;
            default:
                l.f((r1.b) obj, "$this$viewModel");
                return new D1(this.f9006o, this.f9007p);
        }
    }
}
