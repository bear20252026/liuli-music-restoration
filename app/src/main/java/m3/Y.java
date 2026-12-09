/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】加载中/排队中占位
 * 【判断依据】界面文案 "正在加载…" "排队加载中，稍等一下就来"
 * 【原始类名】m3.Y
 */
package m3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import com.liuli.music.data.UiLayout;
import java.util.List;
import java.util.Map;
import k3.C0919i;
import n3.C1158c;
import o.C1197k;
import p3.AbstractC1306n;
import p3.C1314v;

/* loaded from: classes.dex */
public final class Y implements B3.g {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1158c f12239n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ UiLayout f12240o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f12241p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12242q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ N.U0 f12243r;

    public Y(C1158c c1158c, UiLayout uiLayout, k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02) {
        this.f12239n = c1158c;
        this.f12240o = uiLayout;
        this.f12241p = w0Var;
        this.f12242q = interfaceC0341a0;
        this.f12243r = interfaceC0341a02;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = (String) obj2;
        C0372q c0372q = (C0372q) obj3;
        ((Number) obj4).intValue();
        C3.l.f((C1197k) obj, "$this$AnimatedContent");
        C3.l.f(str, "c");
        List list = (List) ((Map) this.f12242q.getValue()).get(str);
        if (list == null) {
            list = C1314v.f13647n;
        }
        int q5 = m4.d.q(this.f12240o.getGridColumns(), 1, 4);
        C1158c c1158c = this.f12239n;
        int c5 = c1158c.f12764b ? c1158c.c(q5) * 2 : 9;
        if (list.isEmpty()) {
            c0372q.X(959711354);
            e3.d.h(C3.l.a((String) this.f12243r.getValue(), "cat_".concat(str)) ? "正在加载…" : "排队加载中，稍等一下就来", null, c0372q, 0);
            c0372q.q(false);
        } else {
            c0372q.X(959714577);
            List B02 = AbstractC1306n.B0(list, c5);
            c0372q.X(959715662);
            k3.w0 w0Var = this.f12241p;
            boolean i5 = c0372q.i(w0Var);
            Object N4 = c0372q.N();
            if (i5 || N4 == C0364m.f5651a) {
                N4 = new C0919i(3, w0Var);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            e3.g.j(B02, (B3.c) N4, c0372q, 0);
            c0372q.q(false);
        }
        return o3.z.f13166a;
    }
}
