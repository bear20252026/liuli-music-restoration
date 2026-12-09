/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.b
 */
package com.liuli.music.data;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9008n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f9009o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f9010p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f9011q;

    public /* synthetic */ b(String str, int i5, String str2, String str3) {
        this.f9008n = i5;
        this.f9009o = str;
        this.f9010p = str2;
        this.f9011q = str3;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        LibraryData renamePlaylist$lambda$9;
        switch (this.f9008n) {
            case 0:
                return AccountRepo.f(this.f9009o, this.f9010p, this.f9011q, (PlatformAccounts) obj);
            case 1:
                return AccountRepo.b(this.f9009o, this.f9010p, this.f9011q, (PlatformAccounts) obj);
            case 2:
                return AccountRepo.e(this.f9009o, this.f9010p, this.f9011q, (PlatformAccounts) obj);
            default:
                renamePlaylist$lambda$9 = LibraryRepo.renamePlaylist$lambda$9(this.f9009o, this.f9010p, this.f9011q, (LibraryData) obj);
                return renamePlaylist$lambda$9;
        }
    }
}
