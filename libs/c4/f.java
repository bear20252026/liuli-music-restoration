package c4;

import I1.A;

/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8941c;

    public f(A a5, boolean z4) {
        super(a5);
        this.f8941c = z4;
    }

    @Override // c4.e
    public final void n(String str) {
        C3.l.f(str, "value");
        if (this.f8941c) {
            super.n(str);
        } else {
            l(str);
        }
    }
}
