/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.O1
 */
package m3;

import N.C0364m;
import N.C0372q;
import com.liuli.music.data.Song;
import java.util.List;
import java.util.Set;
import w.C1597d;

/* loaded from: classes.dex */
public final class O1 extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f12071o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ T1 f12072p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12073q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12074r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12075s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12076t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O1(List list, T1 t12, k3.w0 w0Var, N.U0 u02, N.U0 u03, N.U0 u04) {
        super(4);
        this.f12071o = list;
        this.f12072p = t12;
        this.f12073q = w0Var;
        this.f12074r = u02;
        this.f12075s = u03;
        this.f12076t = u04;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        Object obj5 = (C1597d) obj;
        int intValue = ((Number) obj2).intValue();
        C0372q c0372q = (C0372q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i5 = (c0372q.g(obj5) ? 4 : 2) | intValue2;
        } else {
            i5 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i5 |= c0372q.e(intValue) ? 32 : 16;
        }
        if ((i5 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            Song song = (Song) this.f12071o.get(intValue);
            c0372q.X(-1016339911);
            Integer valueOf = Integer.valueOf(((this.f12072p.f12176e.j() - 1) * 20) + intValue + 1);
            Song song2 = (Song) this.f12074r.getValue();
            boolean a5 = C3.l.a(song2 != null ? song2.getKey() : null, song.getKey());
            boolean booleanValue = ((Boolean) this.f12075s.getValue()).booleanValue();
            boolean contains = ((Set) this.f12076t.getValue()).contains(song.getKey());
            c0372q.X(521415330);
            Object obj6 = this.f12073q;
            boolean i6 = c0372q.i(obj6) | c0372q.i(song);
            Object N4 = c0372q.N();
            Object obj7 = C0364m.f5651a;
            if (i6 || N4 == obj7) {
                N4 = new l4.k(obj6, 8, song);
                c0372q.h0(N4);
            }
            B3.a aVar = (B3.a) N4;
            c0372q.q(false);
            c0372q.X(521417407);
            boolean i7 = c0372q.i(song);
            Object N5 = c0372q.N();
            if (i7 || N5 == obj7) {
                N5 = new N1(song);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            e3.f.g(song, null, valueOf, a5, booleanValue, contains, false, aVar, (B3.a) N5, c0372q, 0, 66);
            c0372q.q(false);
        }
        return o3.z.f13166a;
    }
}
