package c4;

import I1.A;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8942c;

    public g(A a5, boolean z4) {
        super(a5);
        this.f8942c = z4;
    }

    @Override // c4.e
    public final void h(byte b5) {
        if (this.f8942c) {
            n(String.valueOf(b5 & 255));
        } else {
            l(String.valueOf(b5 & 255));
        }
    }

    @Override // c4.e
    public final void j(int i5) {
        boolean z4 = this.f8942c;
        String unsignedString = Integer.toUnsignedString(i5);
        if (z4) {
            n(unsignedString);
        } else {
            l(unsignedString);
        }
    }

    @Override // c4.e
    public final void k(long j5) {
        boolean z4 = this.f8942c;
        String unsignedString = Long.toUnsignedString(j5);
        if (z4) {
            n(unsignedString);
        } else {
            l(unsignedString);
        }
    }

    @Override // c4.e
    public final void m(short s5) {
        if (this.f8942c) {
            n(String.valueOf(s5 & 65535));
        } else {
            l(String.valueOf(s5 & 65535));
        }
    }
}
