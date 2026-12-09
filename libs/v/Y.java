package v;

import X.C0467b;
import android.os.Build;
import android.view.View;
import c1.C0563c;
import com.liuli.music.R;
import h1.AbstractC0788d;
import h1.C0789e;
import java.util.WeakHashMap;
import m.C0987A;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: v, reason: collision with root package name */
    public static final WeakHashMap f15622v = new WeakHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C1555a f15623a = C1556b.c(4, "captionBar");

    /* renamed from: b, reason: collision with root package name */
    public final C1555a f15624b;

    /* renamed from: c, reason: collision with root package name */
    public final C1555a f15625c;

    /* renamed from: d, reason: collision with root package name */
    public final C1555a f15626d;

    /* renamed from: e, reason: collision with root package name */
    public final C1555a f15627e;

    /* renamed from: f, reason: collision with root package name */
    public final C1555a f15628f;

    /* renamed from: g, reason: collision with root package name */
    public final C1555a f15629g;

    /* renamed from: h, reason: collision with root package name */
    public final C1555a f15630h;

    /* renamed from: i, reason: collision with root package name */
    public final C1555a f15631i;

    /* renamed from: j, reason: collision with root package name */
    public final W f15632j;

    /* renamed from: k, reason: collision with root package name */
    public final U f15633k;

    /* renamed from: l, reason: collision with root package name */
    public final W f15634l;

    /* renamed from: m, reason: collision with root package name */
    public final W f15635m;

    /* renamed from: n, reason: collision with root package name */
    public final W f15636n;

    /* renamed from: o, reason: collision with root package name */
    public final W f15637o;

    /* renamed from: p, reason: collision with root package name */
    public final W f15638p;

    /* renamed from: q, reason: collision with root package name */
    public final W f15639q;

    /* renamed from: r, reason: collision with root package name */
    public final W f15640r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f15641s;

    /* renamed from: t, reason: collision with root package name */
    public int f15642t;

    /* renamed from: u, reason: collision with root package name */
    public final RunnableC1551C f15643u;

    public Y(View view) {
        C1555a c5 = C1556b.c(128, "displayCutout");
        this.f15624b = c5;
        C1555a c6 = C1556b.c(8, "ime");
        this.f15625c = c6;
        C1555a c7 = C1556b.c(32, "mandatorySystemGestures");
        this.f15626d = c7;
        this.f15627e = C1556b.c(2, "navigationBars");
        this.f15628f = C1556b.c(1, "statusBars");
        C1555a c8 = C1556b.c(7, "systemBars");
        this.f15629g = c8;
        C1555a c9 = C1556b.c(16, "systemGestures");
        this.f15630h = c9;
        C1555a c10 = C1556b.c(64, "tappableElement");
        this.f15631i = c10;
        W w4 = new W(new C1553E(0, 0, 0, 0), "waterfall");
        this.f15632j = w4;
        this.f15633k = new U(new U(c8, c6), c5);
        new U(new U(new U(c10, c7), c9), w4);
        this.f15634l = C1556b.d(4, "captionBarIgnoringVisibility");
        this.f15635m = C1556b.d(2, "navigationBarsIgnoringVisibility");
        this.f15636n = C1556b.d(1, "statusBarsIgnoringVisibility");
        this.f15637o = C1556b.d(7, "systemBarsIgnoringVisibility");
        this.f15638p = C1556b.d(64, "tappableElementIgnoringVisibility");
        this.f15639q = C1556b.d(8, "imeAnimationTarget");
        this.f15640r = C1556b.d(8, "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f15641s = bool != null ? bool.booleanValue() : true;
        this.f15643u = new RunnableC1551C(this);
    }

    public static void a(Y y2, h1.U u4) {
        boolean z4 = false;
        y2.f15623a.f(u4, 0);
        y2.f15625c.f(u4, 0);
        y2.f15624b.f(u4, 0);
        y2.f15627e.f(u4, 0);
        y2.f15628f.f(u4, 0);
        y2.f15629g.f(u4, 0);
        y2.f15630h.f(u4, 0);
        y2.f15631i.f(u4, 0);
        y2.f15626d.f(u4, 0);
        y2.f15634l.f(AbstractC1557c.g(u4.f9913a.g(4)));
        y2.f15635m.f(AbstractC1557c.g(u4.f9913a.g(2)));
        y2.f15636n.f(AbstractC1557c.g(u4.f9913a.g(1)));
        y2.f15637o.f(AbstractC1557c.g(u4.f9913a.g(7)));
        y2.f15638p.f(AbstractC1557c.g(u4.f9913a.g(64)));
        C0789e e5 = u4.f9913a.e();
        if (e5 != null) {
            y2.f15632j.f(AbstractC1557c.g(Build.VERSION.SDK_INT >= 30 ? C0563c.c(AbstractC0788d.b(e5.f9921a)) : C0563c.f8766e));
        }
        synchronized (X.n.f7749b) {
            C0987A c0987a = ((C0467b) X.n.f7756i.get()).f7712h;
            if (c0987a != null) {
                if (c0987a.h()) {
                    z4 = true;
                }
            }
        }
        if (z4) {
            X.n.a();
        }
    }
}
