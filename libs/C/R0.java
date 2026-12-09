package C;

import f0.C0699c;
import f0.C0700d;
import w0.InterfaceC1650t;

/* loaded from: classes.dex */
public final class R0 {

    /* renamed from: a, reason: collision with root package name */
    public final H0.G f800a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1650t f801b = null;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1650t f802c;

    public R0(H0.G g5, InterfaceC1650t interfaceC1650t) {
        this.f800a = g5;
        this.f802c = interfaceC1650t;
    }

    public final long a(long j5) {
        C0700d c0700d;
        InterfaceC1650t interfaceC1650t = this.f801b;
        C0700d c0700d2 = C0700d.f9516e;
        if (interfaceC1650t != null) {
            if (interfaceC1650t.J()) {
                InterfaceC1650t interfaceC1650t2 = this.f802c;
                c0700d = interfaceC1650t2 != null ? interfaceC1650t2.N(interfaceC1650t, true) : null;
            } else {
                c0700d = c0700d2;
            }
            if (c0700d != null) {
                c0700d2 = c0700d;
            }
        }
        float d5 = C0699c.d(j5);
        float f5 = c0700d2.f9517a;
        if (d5 >= f5) {
            float d6 = C0699c.d(j5);
            f5 = c0700d2.f9519c;
            if (d6 <= f5) {
                f5 = C0699c.d(j5);
            }
        }
        float e5 = C0699c.e(j5);
        float f6 = c0700d2.f9518b;
        if (e5 >= f6) {
            float e6 = C0699c.e(j5);
            f6 = c0700d2.f9520d;
            if (e6 <= f6) {
                f6 = C0699c.e(j5);
            }
        }
        return e3.d.r(f5, f6);
    }

    public final int b(long j5, boolean z4) {
        if (z4) {
            j5 = a(j5);
        }
        return this.f800a.f2837b.e(d(j5));
    }

    public final boolean c(long j5) {
        long d5 = d(a(j5));
        float e5 = C0699c.e(d5);
        H0.G g5 = this.f800a;
        int c5 = g5.f2837b.c(e5);
        return C0699c.d(d5) >= g5.f(c5) && C0699c.d(d5) <= g5.g(c5);
    }

    public final long d(long j5) {
        InterfaceC1650t interfaceC1650t;
        InterfaceC1650t interfaceC1650t2 = this.f801b;
        if (interfaceC1650t2 == null) {
            return j5;
        }
        if (!interfaceC1650t2.J()) {
            interfaceC1650t2 = null;
        }
        if (interfaceC1650t2 == null || (interfaceC1650t = this.f802c) == null) {
            return j5;
        }
        InterfaceC1650t interfaceC1650t3 = interfaceC1650t.J() ? interfaceC1650t : null;
        return interfaceC1650t3 == null ? j5 : interfaceC1650t2.o(interfaceC1650t3, j5);
    }

    public final long e(long j5) {
        InterfaceC1650t interfaceC1650t;
        InterfaceC1650t interfaceC1650t2 = this.f801b;
        if (interfaceC1650t2 == null) {
            return j5;
        }
        if (!interfaceC1650t2.J()) {
            interfaceC1650t2 = null;
        }
        if (interfaceC1650t2 == null || (interfaceC1650t = this.f802c) == null) {
            return j5;
        }
        InterfaceC1650t interfaceC1650t3 = interfaceC1650t.J() ? interfaceC1650t : null;
        return interfaceC1650t3 == null ? j5 : interfaceC1650t3.o(interfaceC1650t2, j5);
    }
}
