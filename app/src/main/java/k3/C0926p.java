/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】k3.C0926p
 */
package k3;

import N.InterfaceC0341a0;
import N.U0;
import N.V0;
import com.liuli.music.data.AppSettings;
import i3.ServiceLocator;
import java.util.List;
import l3.C0963e;
import m3.NowPlayingScreen;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import w.C1602i;

/* renamed from: k3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0926p implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10912n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ U0 f10913o;

    public /* synthetic */ C0926p(U0 u02, int i5) {
        this.f10912n = i5;
        this.f10913o = u02;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        int i5 = 1;
        o3.z zVar = o3.z.f13166a;
        U0 u02 = this.f10913o;
        switch (this.f10912n) {
            case 0:
                g0.O o5 = (g0.O) obj;
                C3.l.f(o5, "$this$graphicsLayer");
                o5.i(((Number) u02.getValue()).floatValue());
                o5.k(((Number) u02.getValue()).floatValue());
                return zVar;
            case 1:
                C3.l.f((T0.b) obj, "$this$offset");
                V0 v0 = MainScreen.f10702a;
                return new T0.h(m4.l.a(E3.a.g0(((Number) u02.getValue()).floatValue()), 0));
            case 2:
                g0.O o6 = (g0.O) obj;
                C3.l.f(o6, "$this$graphicsLayer");
                V0 v02 = MainScreen.f10702a;
                o6.b(1.0f - m4.d.p(Math.abs(((Number) u02.getValue()).floatValue()) / 300.0f, 0.0f, 0.7f));
                return zVar;
            case 3:
                C3.l.f((T0.b) obj, "$this$offset");
                return new T0.h(m4.l.a(E3.a.g0(((Number) u02.getValue()).floatValue() * 0.55f), 0));
            case 4:
                g0.O o7 = (g0.O) obj;
                C3.l.f(o7, "$this$graphicsLayer");
                o7.b(((Number) u02.getValue()).floatValue());
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                g0.O o8 = (g0.O) obj;
                C3.l.f(o8, "$this$graphicsLayer");
                o8.i(((Number) u02.getValue()).floatValue());
                o8.k(((Number) u02.getValue()).floatValue());
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                C1602i c1602i = (C1602i) obj;
                C3.l.f(c1602i, "$this$LazyRow");
                List W4 = AbstractC1307o.W(Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(0.9f), Float.valueOf(1.0f), Float.valueOf(1.1f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f));
                c1602i.U(W4.size(), null, new G.J(7, W4), new V.a(-632812321, new l3.s0(W4, (InterfaceC0341a0) u02, 0), true));
                return zVar;
            case 7:
                ServiceLocator.i().update(new C0963e(i5, (InterfaceC0341a0) u02, ((Boolean) obj).booleanValue()));
                return zVar;
            case 8:
                l3.w0.k((InterfaceC0341a0) u02, ((Boolean) obj).booleanValue(), null, null, 0.0f, 28);
                return zVar;
            case AbstractC1557c.f15654c /* 9 */:
                l3.w0.k((InterfaceC0341a0) u02, true, "custom", null, E3.a.g0(((Float) obj).floatValue() * 2) / 2.0f, 8);
                return zVar;
            case AbstractC1557c.f15656e /* 10 */:
                AppSettings appSettings = (AppSettings) obj;
                C3.l.f(appSettings, "it");
                return ((AppSettings) u02.getValue()).getUiPreset().applyTo(appSettings);
            case 11:
                g0.O o9 = (g0.O) obj;
                C3.l.f(o9, "$this$graphicsLayer");
                o9.h(((Number) u02.getValue()).floatValue());
                return zVar;
            case 12:
                g0.O o10 = (g0.O) obj;
                C3.l.f(o10, "$this$graphicsLayer");
                List list = NowPlayingScreen.f12327a;
                o10.i(((Number) u02.getValue()).floatValue());
                o10.k(((Number) u02.getValue()).floatValue());
                return zVar;
            case 13:
                g0.O o11 = (g0.O) obj;
                C3.l.f(o11, "$this$graphicsLayer");
                List list2 = NowPlayingScreen.f12327a;
                o11.i(((Number) u02.getValue()).floatValue());
                o11.k(((Number) u02.getValue()).floatValue());
                return zVar;
            case 14:
                g0.O o12 = (g0.O) obj;
                C3.l.f(o12, "$this$graphicsLayer");
                List list3 = NowPlayingScreen.f12327a;
                o12.i(((Number) u02.getValue()).floatValue());
                o12.k(((Number) u02.getValue()).floatValue());
                return zVar;
            case 15:
                g0.O o13 = (g0.O) obj;
                C3.l.f(o13, "$this$graphicsLayer");
                o13.q(g0.L.i(0.15f, 0.06f));
                List list4 = NowPlayingScreen.f12327a;
                o13.h(((Number) u02.getValue()).floatValue());
                return zVar;
            case 16:
                g0.O o14 = (g0.O) obj;
                C3.l.f(o14, "$this$graphicsLayer");
                o14.b(((Number) u02.getValue()).floatValue());
                return zVar;
            case 17:
                g0.O o15 = (g0.O) obj;
                C3.l.f(o15, "$this$graphicsLayer");
                o15.i((((Number) u02.getValue()).floatValue() * 0.04f) + 1.04f);
                o15.k((((Number) u02.getValue()).floatValue() * 0.04f) + 1.04f);
                o15.v((-((Number) u02.getValue()).floatValue()) * 42.0f);
                o15.b(m4.d.p(1.0f - ((Number) u02.getValue()).floatValue(), 0.0f, 1.0f));
                return zVar;
            case 18:
                g0.O o16 = (g0.O) obj;
                C3.l.f(o16, "$this$graphicsLayer");
                o16.i(1.08f - (((Number) u02.getValue()).floatValue() * 0.05f));
                o16.k(1.08f - (((Number) u02.getValue()).floatValue() * 0.05f));
                o16.v((1.0f - ((Number) u02.getValue()).floatValue()) * 28.0f);
                o16.b(m4.d.p(((Number) u02.getValue()).floatValue(), 0.0f, 1.0f));
                return zVar;
            case 19:
                g0.O o17 = (g0.O) obj;
                C3.l.f(o17, "$this$graphicsLayer");
                o17.b(m4.d.p(1.0f - (((Number) u02.getValue()).floatValue() * 0.7f), 0.2f, 1.0f));
                return zVar;
            default:
                g0.O o18 = (g0.O) obj;
                C3.l.f(o18, "$this$graphicsLayer");
                o18.h(((Number) u02.getValue()).floatValue());
                return zVar;
        }
    }
}
