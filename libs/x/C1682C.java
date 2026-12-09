package x;

import N.C0346d;
import N.C0357i0;
import N.U0;
import N.V;

/* renamed from: x.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1682C implements U0 {

    /* renamed from: n, reason: collision with root package name */
    public final C0357i0 f16526n;

    /* renamed from: o, reason: collision with root package name */
    public int f16527o;

    public C1682C(int i5) {
        int i6 = (i5 / 30) * 30;
        this.f16526n = C0346d.Q(m4.d.S(Math.max(i6 - 100, 0), i6 + 130), V.f5595s);
        this.f16527o = i5;
    }

    public final void a(int i5) {
        if (i5 != this.f16527o) {
            this.f16527o = i5;
            int i6 = (i5 / 30) * 30;
            this.f16526n.setValue(m4.d.S(Math.max(i6 - 100, 0), i6 + 130));
        }
    }

    @Override // N.U0
    public final Object getValue() {
        return (H3.d) this.f16526n.getValue();
    }
}
