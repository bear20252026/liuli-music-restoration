/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1131x
 */
package m3;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import com.liuli.music.data.PlaylistInfo;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.List;
import v.AbstractC1557c;
import v.AbstractC1564j;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: m3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1131x extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f12607o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f12608p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12609q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131x(ArrayList arrayList, int i5, k3.w0 w0Var) {
        super(4);
        this.f12607o = arrayList;
        this.f12608p = i5;
        this.f12609q = w0Var;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        C1597d c1597d = (C1597d) obj;
        int intValue = ((Number) obj2).intValue();
        C0372q c0372q = (C0372q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        int i5 = (intValue2 & 6) == 0 ? (c0372q.g(c1597d) ? 4 : 2) | intValue2 : intValue2;
        if ((intValue2 & 48) == 0) {
            i5 |= c0372q.e(intValue) ? 32 : 16;
        }
        if ((i5 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            List<PlaylistInfo> list = (List) this.f12607o.get(intValue);
            c0372q.X(-2093539505);
            Z.o k5 = androidx.compose.foundation.layout.a.k(Z.l.f7932b, 16, 6);
            v.Q a5 = v.P.a(AbstractC1564j.g(10), Z.b.f7917w, c0372q, 6);
            int i6 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d5 = Z.a.d(c0372q, k5);
            InterfaceC1757j.f17178l.getClass();
            C1761n c1761n = C1756i.f17171b;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(C1756i.f17174e, c0372q, a5);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i6))) {
                AbstractC0703a.l(i6, c0372q, i6, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            c0372q.X(2084194827);
            for (PlaylistInfo playlistInfo : list) {
                Z.o a6 = v.S.a(1.0f);
                c0372q.X(1935146068);
                k3.w0 w0Var = this.f12609q;
                boolean i7 = c0372q.i(w0Var) | c0372q.g(playlistInfo);
                Object N4 = c0372q.N();
                if (i7 || N4 == C0364m.f5651a) {
                    N4 = new C1128w(w0Var, playlistInfo, 0);
                    c0372q.h0(N4);
                }
                c0372q.q(false);
                e3.g.i(playlistInfo, a6, (B3.a) N4, c0372q, 0);
            }
            c0372q.q(false);
            c0372q.X(2084198747);
            int size = this.f12608p - list.size();
            for (int i8 = 0; i8 < size; i8++) {
                AbstractC1557c.b(c0372q, v.S.a(1.0f));
            }
            B1.s.q(c0372q, false, true, false);
        }
        return o3.z.f13166a;
    }
}
