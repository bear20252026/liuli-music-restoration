/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1135y0
 */
package m3;

import com.liuli.music.data.LyricLine;

/* renamed from: m3.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1135y0 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ B3.c f12625n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ LyricLine f12626o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f12627p;

    public C1135y0(B3.c cVar, LyricLine lyricLine, B3.a aVar) {
        this.f12625n = cVar;
        this.f12626o = lyricLine;
        this.f12627p = aVar;
    }

    @Override // B3.a
    public final Object a() {
        B3.c cVar = this.f12625n;
        if (cVar != null) {
            cVar.invoke(Long.valueOf(this.f12626o.getTimeMs()));
        } else {
            this.f12627p.a();
        }
        return o3.z.f13166a;
    }
}
