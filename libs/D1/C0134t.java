package D1;

import z2.r1;

/* renamed from: D1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0134t implements x1.k, x1.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1729n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u1.J f1730o;

    public /* synthetic */ C0134t(u1.J j5, int i5) {
        this.f1729n = i5;
        this.f1730o = j5;
    }

    @Override // x1.e
    public void b(Object obj) {
        ((r1) obj).i0(this.f1730o);
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f1729n) {
            case 0:
                v4.s(this.f1730o);
                return;
            default:
                v4.P(this.f1730o);
                return;
        }
    }
}
