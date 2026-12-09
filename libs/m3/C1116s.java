package m3;

import N.C0346d;
import N.C0357i0;
import N3.AbstractC0419y;
import java.util.ArrayList;
import p3.C1314v;

/* renamed from: m3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1116s extends androidx.lifecycle.O {

    /* renamed from: b, reason: collision with root package name */
    public final String f12535b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f12536c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f12537d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f12538e;

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f12539f;

    public C1116s(String str) {
        this.f12535b = str;
        C1314v c1314v = C1314v.f13647n;
        N.V v4 = N.V.f5595s;
        this.f12536c = C0346d.Q(c1314v, v4);
        this.f12537d = C0346d.Q(Boolean.FALSE, v4);
        this.f12538e = C0346d.Q(Boolean.TRUE, v4);
        this.f12539f = C0346d.Q(null, v4);
        e();
    }

    public final void e() {
        C0357i0 c0357i0 = this.f12537d;
        if (((Boolean) c0357i0.getValue()).booleanValue() || !((Boolean) this.f12538e.getValue()).booleanValue()) {
            return;
        }
        c0357i0.setValue(Boolean.TRUE);
        AbstractC0419y.s(androidx.lifecycle.J.l(this), null, null, new r(this, null), 3);
    }

    public final void f(ArrayList arrayList) {
        this.f12536c.setValue(arrayList);
    }
}
