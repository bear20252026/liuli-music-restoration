package A1;

import Q1.C0439k;
import java.io.EOFException;
import l2.C0950e;

/* loaded from: classes.dex */
public final class q implements InterfaceC0006g {

    /* renamed from: n, reason: collision with root package name */
    public int f104n;

    /* renamed from: o, reason: collision with root package name */
    public int f105o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f106p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f107q;

    /* renamed from: r, reason: collision with root package name */
    public Object f108r;

    public q(int i5) {
        switch (i5) {
            case 1:
                this.f107q = new C0950e();
                this.f108r = new x1.r(new byte[65025], 0);
                this.f104n = -1;
                return;
            default:
                this.f107q = new E.v(2);
                this.f104n = 8000;
                this.f105o = 8000;
                return;
        }
    }

    public int a(int i5) {
        int i6;
        int i7 = 0;
        this.f105o = 0;
        do {
            int i8 = this.f105o;
            int i9 = i5 + i8;
            C0950e c0950e = (C0950e) this.f107q;
            if (i9 >= c0950e.f11046c) {
                break;
            }
            int[] iArr = c0950e.f11049f;
            this.f105o = i8 + 1;
            i6 = iArr[i8 + i5];
            i7 += i6;
        } while (i6 == 255);
        return i7;
    }

    public boolean b(C0439k c0439k) {
        int i5;
        x1.c.i(c0439k != null);
        boolean z4 = this.f106p;
        x1.r rVar = (x1.r) this.f108r;
        if (z4) {
            this.f106p = false;
            rVar.D(0);
        }
        while (!this.f106p) {
            int i6 = this.f104n;
            C0950e c0950e = (C0950e) this.f107q;
            if (i6 < 0) {
                if (c0950e.b(c0439k, -1L) && c0950e.a(c0439k, true)) {
                    int i7 = c0950e.f11047d;
                    if ((c0950e.f11044a & 1) == 1 && rVar.f16708c == 0) {
                        i7 += a(0);
                        i5 = this.f105o;
                    } else {
                        i5 = 0;
                    }
                    try {
                        c0439k.f(i7);
                        this.f104n = i5;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int a5 = a(this.f104n);
            int i8 = this.f104n + this.f105o;
            if (a5 > 0) {
                rVar.b(rVar.f16708c + a5);
                try {
                    c0439k.a(rVar.f16706a, rVar.f16708c, a5, false);
                    rVar.F(rVar.f16708c + a5);
                    this.f106p = c0950e.f11049f[i8 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i8 == c0950e.f11046c) {
                i8 = -1;
            }
            this.f104n = i8;
        }
        return true;
    }

    @Override // A1.InterfaceC0006g
    public InterfaceC0007h l() {
        return new t((String) this.f108r, this.f104n, this.f105o, this.f106p, (E.v) this.f107q);
    }
}
