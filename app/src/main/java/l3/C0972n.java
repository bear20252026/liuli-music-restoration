/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.C0972n
 */
package l3;

import N.C0346d;
import N.C0372q;
import com.liuli.music.data.PlaylistInfo;
import com.liuli.music.data.Song;
import java.util.List;
import m0.C1025e;
import p3.AbstractC1291E;

/* renamed from: l3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0972n implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11303n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f11304o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f11305p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11306q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f11307r;

    public /* synthetic */ C0972n(int i5, int i6, Object obj, Object obj2, Object obj3) {
        this.f11303n = i6;
        this.f11304o = obj;
        this.f11306q = obj2;
        this.f11307r = obj3;
        this.f11305p = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        Integer num = (Integer) obj2;
        switch (this.f11303n) {
            case 0:
                num.intValue();
                e3.d.d((String) this.f11304o, (String) this.f11306q, (Z.o) this.f11307r, c0372q, C0346d.c0(this.f11305p | 1));
                return o3.z.f13166a;
            case 1:
                num.intValue();
                w0.s((Song) this.f11306q, (String) this.f11304o, (B3.a) this.f11307r, c0372q, C0346d.c0(this.f11305p | 1));
                return o3.z.f13166a;
            case 2:
                num.getClass();
                int c02 = C0346d.c0(this.f11305p | 1);
                e3.g.i((PlaylistInfo) this.f11304o, (Z.o) this.f11307r, (B3.a) this.f11306q, c0372q, c02);
                return o3.z.f13166a;
            case 3:
                num.intValue();
                e4.l.a((C1025e) this.f11306q, (String) this.f11304o, (B3.a) this.f11307r, c0372q, C0346d.c0(this.f11305p | 1));
                return o3.z.f13166a;
            case 4:
                num.intValue();
                AbstractC1291E.d((List) this.f11304o, (List) this.f11306q, (B3.c) this.f11307r, c0372q, C0346d.c0(this.f11305p | 1));
                return o3.z.f13166a;
            default:
                num.intValue();
                e3.d.p((String) this.f11304o, (String) this.f11306q, (B3.a) this.f11307r, c0372q, C0346d.c0(this.f11305p | 1));
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0972n(PlaylistInfo playlistInfo, Z.o oVar, B3.a aVar, int i5) {
        this.f11303n = 2;
        this.f11304o = playlistInfo;
        this.f11307r = oVar;
        this.f11306q = aVar;
        this.f11305p = i5;
    }

    public /* synthetic */ C0972n(Object obj, String str, B3.a aVar, int i5, int i6) {
        this.f11303n = i6;
        this.f11306q = obj;
        this.f11304o = str;
        this.f11307r = aVar;
        this.f11305p = i5;
    }
}
