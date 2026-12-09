/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.a
 */
package com.liuli.music.data.source;

import B3.c;
import b4.y;
import m4.d;
import o3.z;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9033n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f9034o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f9035p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f9036q;

    public /* synthetic */ a(Object obj, int i5, int i6, int i7) {
        this.f9033n = i7;
        this.f9034o = obj;
        this.f9035p = i5;
        this.f9036q = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        z zVar;
        z search$lambda$3;
        switch (this.f9033n) {
            case 0:
                zVar = NeteaseSource.topPlaylists$lambda$17((String) this.f9034o, this.f9035p, this.f9036q, (y) obj);
                return zVar;
            case 1:
                search$lambda$3 = NeteaseSource.search$lambda$3((String) this.f9034o, this.f9035p, this.f9036q, (y) obj);
                return search$lambda$3;
            default:
                ((c) this.f9034o).invoke(Integer.valueOf(d.q((int) ((Float) obj).floatValue(), this.f9035p, this.f9036q)));
                return z.f13166a;
        }
    }
}
