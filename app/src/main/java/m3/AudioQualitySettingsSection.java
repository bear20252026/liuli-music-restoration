/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】播放音质设置（含均衡器入口）
 * 【判断依据】界面文案 "在线播放音质" "自定义" "关闭"
 * 【重命名】m3.a2 → m3.AudioQualitySettingsSection（语义推断，非原始命名）
 */
package m3;

import N.C0346d;
import N.C0351f0;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import android.content.Context;
import com.liuli.music.data.AppSettings;
import f1.AbstractC0703a;
import j3.AbstractC0864k;
import j3.C0863j;
import java.util.List;
import m0.C1025e;
import n3.C1159d;
import o.AbstractC1166E;
import v.AbstractC1557c;
import v.AbstractC1564j;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class AudioQualitySettingsSection implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12276n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12277o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12278p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1159d f12279q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Context f12280r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12281s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0351f0 f12282t;

    public AudioQualitySettingsSection(k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, C1159d c1159d, Context context, InterfaceC0341a0 interfaceC0341a03, C0351f0 c0351f0) {
        this.f12276n = w0Var;
        this.f12277o = interfaceC0341a0;
        this.f12278p = interfaceC0341a02;
        this.f12279q = c1159d;
        this.f12280r = context;
        this.f12281s = interfaceC0341a03;
        this.f12282t = c0351f0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            N.U0 u02 = this.f12278p;
            String t4 = B1.s.t(((AppSettings) u02.getValue()).getPlayQuality().getLabel(), " · ", ((AppSettings) u02.getValue()).getPlayQuality().getDesc());
            c0372q.X(-1641479432);
            k3.w0 w0Var = this.f12276n;
            boolean i5 = c0372q.i(w0Var);
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            if (i5 || N4 == v4) {
                N4 = new AboutSettingsSection(18, w0Var);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.d.p("在线播放音质", t4, (B3.a) N4, c0372q, 6);
            if (((AppSettings) u02.getValue()).getEqEnabled()) {
                List list = AbstractC0864k.f10446a;
                C0863j a5 = AbstractC0864k.a(((AppSettings) u02.getValue()).getEqPreset());
                if (a5 == null || (str = a5.f10441b) == null) {
                    str = "自定义";
                }
            } else {
                str = "关闭";
            }
            c0372q.X(-1641475142);
            boolean i6 = c0372q.i(w0Var);
            Object N5 = c0372q.N();
            if (i6 || N5 == v4) {
                N5 = new AboutSettingsSection(19, w0Var);
                c0372q.h0(N5);
            }
            c0372q.q(false);
            e3.d.p("均衡器", str, (B3.a) N5, c0372q, 6);
            Z.l lVar = Z.l.f7932b;
            Z.o d5 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
            c0372q.X(-1641471397);
            InterfaceC0341a0 interfaceC0341a0 = this.f12277o;
            boolean g5 = c0372q.g(interfaceC0341a0);
            Object N6 = c0372q.N();
            if (g5 || N6 == v4) {
                N6 = new l3.H(24, interfaceC0341a0);
                c0372q.h0(N6);
            }
            c0372q.q(false);
            Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(d5, true, (B3.a) N6), 20, 10);
            v.Q a6 = v.P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q, 48);
            int i7 = c0372q.f5679P;
            InterfaceC0365m0 n5 = c0372q.n();
            Z.o d6 = Z.a.d(c0372q, k5);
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
            C0346d.Y(C1756i.f17174e, c0372q, a6);
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            C0346d.Y(C1756i.f17172c, c0372q, d6);
            C1159d c1159d = this.f12279q;
            K.O1.b("更多播放与防杀保活", v.S.a(1.0f), c1159d.f12772e, E3.a.U(13.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3078, 0, 131056);
            K.O1.b(((Boolean) interfaceC0341a0.getValue()).booleanValue() ? "收起" : "后台防杀 · 淡入淡出 · 容错", null, c1159d.f12773f, E3.a.U(11.5d), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 3072, 0, 131058);
            AbstractC1557c.b(c0372q, androidx.compose.foundation.layout.d.n(lVar, 4));
            C1025e c02 = J2.a.c0();
            Z.o k6 = androidx.compose.foundation.layout.d.k(lVar, 18);
            c0372q.X(-415978712);
            boolean g6 = c0372q.g(interfaceC0341a0);
            Object N7 = c0372q.N();
            if (g6 || N7 == v4) {
                N7 = new l3.I(11, interfaceC0341a0);
                c0372q.h0(N7);
            }
            c0372q.q(false);
            K.L.a(c02, null, androidx.compose.ui.graphics.a.a(k6, (B3.c) N7), c1159d.f12773f, c0372q, 48, 0);
            c0372q.q(true);
            androidx.compose.animation.a.b(((Boolean) interfaceC0341a0.getValue()).booleanValue(), null, AbstractC1166E.a(null, null, 15).a(AbstractC1166E.b(null, 3)), AbstractC1166E.f(null, null, 15).a(AbstractC1166E.c(null, 3)), null, V.f.b(1580437629, new k3.X(this.f12276n, this.f12280r, (InterfaceC0341a0) u02, this.f12281s, this.f12282t, 3), c0372q), c0372q, 200064);
        }
        return o3.z.f13166a;
    }
}
