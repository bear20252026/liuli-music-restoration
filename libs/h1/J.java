package h1;

import c1.C0563c;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public final U f9893a;

    /* renamed from: b, reason: collision with root package name */
    public C0563c[] f9894b;

    public J() {
        this(new U());
    }

    public final void a() {
        C0563c[] c0563cArr = this.f9894b;
        if (c0563cArr != null) {
            C0563c c0563c = c0563cArr[0];
            C0563c c0563c2 = c0563cArr[1];
            U u4 = this.f9893a;
            if (c0563c2 == null) {
                c0563c2 = u4.f9913a.f(2);
            }
            if (c0563c == null) {
                c0563c = u4.f9913a.f(1);
            }
            g(C0563c.a(c0563c, c0563c2));
            C0563c c0563c3 = this.f9894b[4];
            if (c0563c3 != null) {
                f(c0563c3);
            }
            C0563c c0563c4 = this.f9894b[5];
            if (c0563c4 != null) {
                d(c0563c4);
            }
            C0563c c0563c5 = this.f9894b[6];
            if (c0563c5 != null) {
                h(c0563c5);
            }
        }
    }

    public abstract U b();

    public void c(int i5, C0563c c0563c) {
        char c5;
        if (this.f9894b == null) {
            this.f9894b = new C0563c[9];
        }
        for (int i6 = 1; i6 <= 256; i6 <<= 1) {
            if ((i5 & i6) != 0) {
                C0563c[] c0563cArr = this.f9894b;
                if (i6 != 1) {
                    c5 = 2;
                    if (i6 == 2) {
                        c5 = 1;
                    } else if (i6 != 4) {
                        c5 = '\b';
                        if (i6 == 8) {
                            c5 = 3;
                        } else if (i6 == 16) {
                            c5 = 4;
                        } else if (i6 == 32) {
                            c5 = 5;
                        } else if (i6 == 64) {
                            c5 = 6;
                        } else if (i6 == 128) {
                            c5 = 7;
                        } else if (i6 != 256) {
                            throw new IllegalArgumentException(AbstractC0703a.g("type needs to be >= FIRST and <= LAST, type=", i6));
                        }
                    }
                } else {
                    c5 = 0;
                }
                c0563cArr[c5] = c0563c;
            }
        }
    }

    public void d(C0563c c0563c) {
    }

    public abstract void e(C0563c c0563c);

    public void f(C0563c c0563c) {
    }

    public abstract void g(C0563c c0563c);

    public void h(C0563c c0563c) {
    }

    public J(U u4) {
        this.f9893a = u4;
    }
}
