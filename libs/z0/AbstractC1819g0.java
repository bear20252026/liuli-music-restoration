package z0;

import N.AbstractC0371p0;
import N.C0346d;
import N.C0372q;
import N.C0373q0;
import N.C0374r0;
import N.C0389z;

/* renamed from: z0.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1819g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final N.V0 f17530a = new AbstractC0371p0(C1799L.f17407w);

    /* renamed from: b, reason: collision with root package name */
    public static final N.V0 f17531b = new AbstractC0371p0(C1799L.f17408x);

    /* renamed from: c, reason: collision with root package name */
    public static final N.V0 f17532c = new AbstractC0371p0(C1799L.f17409y);

    /* renamed from: d, reason: collision with root package name */
    public static final N.V0 f17533d = new AbstractC0371p0(C1799L.f17410z);

    /* renamed from: e, reason: collision with root package name */
    public static final N.V0 f17534e = new AbstractC0371p0(C1799L.f17388E);

    /* renamed from: f, reason: collision with root package name */
    public static final N.V0 f17535f = new AbstractC0371p0(C1799L.f17384A);

    /* renamed from: g, reason: collision with root package name */
    public static final N.V0 f17536g = new AbstractC0371p0(C1799L.f17385B);

    /* renamed from: h, reason: collision with root package name */
    public static final N.V0 f17537h = new AbstractC0371p0(C1799L.f17387D);

    /* renamed from: i, reason: collision with root package name */
    public static final N.V0 f17538i = new AbstractC0371p0(C1799L.f17386C);

    /* renamed from: j, reason: collision with root package name */
    public static final N.V0 f17539j = new AbstractC0371p0(C1799L.f17389F);

    /* renamed from: k, reason: collision with root package name */
    public static final N.V0 f17540k = new AbstractC0371p0(C1799L.f17390G);

    /* renamed from: l, reason: collision with root package name */
    public static final N.V0 f17541l = new AbstractC0371p0(C1799L.H);

    /* renamed from: m, reason: collision with root package name */
    public static final N.V0 f17542m = new AbstractC0371p0(C1799L.f17393L);

    /* renamed from: n, reason: collision with root package name */
    public static final N.V0 f17543n = new AbstractC0371p0(C1799L.f17392K);

    /* renamed from: o, reason: collision with root package name */
    public static final N.V0 f17544o = new AbstractC0371p0(C1799L.f17394M);

    /* renamed from: p, reason: collision with root package name */
    public static final N.V0 f17545p = new AbstractC0371p0(C1799L.f17395N);

    /* renamed from: q, reason: collision with root package name */
    public static final N.V0 f17546q = new AbstractC0371p0(C1799L.f17396O);

    /* renamed from: r, reason: collision with root package name */
    public static final N.V0 f17547r = new AbstractC0371p0(C1799L.f17397P);

    /* renamed from: s, reason: collision with root package name */
    public static final N.V0 f17548s = new AbstractC0371p0(C1799L.I);

    /* renamed from: t, reason: collision with root package name */
    public static final C0389z f17549t = new C0389z(C1799L.f17391J, N.V.f5595s);

    public static final void a(y0.e0 e0Var, W w4, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(874662829);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(e0Var) : c0372q.i(e0Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= (i5 & 64) == 0 ? c0372q.g(w4) : c0372q.i(w4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(eVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C1842s c1842s = (C1842s) e0Var;
            C0373q0 a5 = f17530a.a(c1842s.getAccessibilityManager());
            C0373q0 a6 = f17531b.a(c1842s.getAutofill());
            C0373q0 a7 = f17532c.a(c1842s.getAutofillTree());
            C0373q0 a8 = f17533d.a(c1842s.getClipboardManager());
            C0373q0 a9 = f17535f.a(c1842s.getDensity());
            C0373q0 a10 = f17536g.a(c1842s.getFocusOwner());
            C0373q0 a11 = f17537h.a(c1842s.getFontLoader());
            a11.f5711f = false;
            C0373q0 a12 = f17538i.a(c1842s.getFontFamilyResolver());
            a12.f5711f = false;
            C0346d.b(new C0373q0[]{a5, a6, a7, a8, a9, a10, a11, a12, f17539j.a(c1842s.getHapticFeedBack()), f17540k.a(c1842s.getInputModeManager()), f17541l.a(c1842s.getLayoutDirection()), f17542m.a(c1842s.getTextInputService()), f17543n.a(c1842s.getSoftwareKeyboardController()), f17544o.a(c1842s.getTextToolbar()), f17545p.a(w4), f17546q.a(c1842s.getViewConfiguration()), f17547r.a(c1842s.getWindowInfo()), f17548s.a(c1842s.getPointerIconService()), f17534e.a(c1842s.getGraphicsContext())}, eVar, c0372q, ((i6 >> 3) & 112) | 8);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.K(i5, 9, e0Var, w4, eVar);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
