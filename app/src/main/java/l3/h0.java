/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】定时停止与自动轮换
 * 【判断依据】界面文案 "取消定时" "自动轮换"
 * 【原始类名】l3.h0
 */
package l3;

import K.O1;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import com.liuli.music.data.AppSettings;
import com.liuli.music.data.Quality;
import com.liuli.music.ui.LockScreenActivity;
import k3.C0926p;
import m3.C1104n1;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class h0 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11257n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ U0 f11258o;

    public /* synthetic */ h0(int i5, InterfaceC0341a0 interfaceC0341a0) {
        this.f11257n = i5;
        this.f11258o = interfaceC0341a0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11257n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    U0 u02 = this.f11258o;
                    boolean eqEnabled = ((AppSettings) u02.getValue()).getEqEnabled();
                    c0372q.X(1922887087);
                    boolean g5 = c0372q.g(u02);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new C0926p((InterfaceC0341a0) u02, 8);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    w0.a(eqEnabled, (B3.c) N4, c0372q, 0);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else if (((Long) this.f11258o.getValue()) != null) {
                    long d5 = g0.L.d(4294929259L);
                    long V4 = E3.a.V(13);
                    Z.l lVar = Z.l.f7932b;
                    c0372q2.X(-1834538987);
                    Object N5 = c0372q2.N();
                    if (N5 == C0364m.f5651a) {
                        N5 = new K2.e(18);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    O1.b("取消定时", androidx.compose.foundation.layout.a.j(e3.d.F(lVar, true, (B3.a) N5), 8), d5, V4, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q2, 3462, 0, 131056);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    for (Quality quality : Quality.getEntries()) {
                        String label = quality.getLabel();
                        boolean z4 = quality == ((AppSettings) this.f11258o.getValue()).getDownloadQuality();
                        c0372q3.X(1593992662);
                        boolean g6 = c0372q3.g(quality);
                        Object N6 = c0372q3.N();
                        if (g6 || N6 == C0364m.f5651a) {
                            N6 = new L2.j(12, quality);
                            c0372q3.h0(N6);
                        }
                        c0372q3.q(false);
                        w0.f(label, z4, null, (B3.a) N6, c0372q3, 0);
                    }
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q4 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    U0 u03 = this.f11258o;
                    int lockScreenStyle = ((AppSettings) u03.getValue()).getLockScreenStyle();
                    boolean z5 = !(lockScreenStyle >= 0 && lockScreenStyle < 4);
                    c0372q4.X(-415674252);
                    Object N7 = c0372q4.N();
                    N.V v4 = C0364m.f5651a;
                    if (N7 == v4) {
                        N7 = new C1104n1(3);
                        c0372q4.h0(N7);
                    }
                    c0372q4.q(false);
                    w0.f("自动轮换", z5, null, (B3.a) N7, c0372q4, 3078);
                    int i5 = 0;
                    for (Object obj3 : LockScreenActivity.f9048J) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            AbstractC1307o.b0();
                            throw null;
                        }
                        String str = (String) obj3;
                        boolean z6 = ((AppSettings) u03.getValue()).getLockScreenStyle() == i5;
                        c0372q4.X(1594056412);
                        boolean e5 = c0372q4.e(i5);
                        Object N8 = c0372q4.N();
                        if (e5 || N8 == v4) {
                            N8 = new M(i5, 1);
                            c0372q4.h0(N8);
                        }
                        c0372q4.q(false);
                        w0.f(str, z6, null, (B3.a) N8, c0372q4, 0);
                        i5 = i6;
                    }
                }
                return o3.z.f13166a;
        }
    }
}
