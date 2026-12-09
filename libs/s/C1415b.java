package s;

import N3.InterfaceC0401f;
import j3.C0853D;
import java.util.concurrent.CancellationException;
import m.C1007l;
import s0.C1472g;
import w0.InterfaceC1650t;
import x.C1712m;

/* renamed from: s.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1415b {

    /* renamed from: a, reason: collision with root package name */
    public final P.d f14401a;

    public C1415b(int i5) {
        switch (i5) {
            case 1:
                this.f14401a = new P.d(new C1472g[16]);
                return;
            case 2:
                this.f14401a = new P.d(new C1712m[16]);
                return;
            default:
                this.f14401a = new P.d(new C1429i[16]);
                return;
        }
    }

    public boolean a(C1007l c1007l, InterfaceC1650t interfaceC1650t, C0853D c0853d, boolean z4) {
        P.d dVar = this.f14401a;
        int i5 = dVar.f6367p;
        if (i5 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f6365n;
        int i6 = 0;
        boolean z5 = false;
        do {
            z5 = ((C1472g) objArr[i6]).a(c1007l, interfaceC1650t, c0853d, z4) || z5;
            i6++;
        } while (i6 < i5);
        return z5;
    }

    public void b(CancellationException cancellationException) {
        P.d dVar = this.f14401a;
        int i5 = dVar.f6367p;
        InterfaceC0401f[] interfaceC0401fArr = new InterfaceC0401f[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            interfaceC0401fArr[i6] = ((C1429i) dVar.f6365n[i6]).f14474b;
        }
        for (int i7 = 0; i7 < i5; i7++) {
            interfaceC0401fArr[i7].m(cancellationException);
        }
        if (!dVar.k()) {
            throw new IllegalStateException("uncancelled requests present".toString());
        }
    }

    public void c(C0853D c0853d) {
        P.d dVar = this.f14401a;
        int i5 = dVar.f6367p;
        while (true) {
            i5--;
            if (-1 >= i5) {
                return;
            }
            if (((C1472g) dVar.f6365n[i5]).f14616c.f14790a == 0) {
                dVar.n(i5);
            }
        }
    }

    public void d() {
        int i5 = 0;
        while (true) {
            P.d dVar = this.f14401a;
            if (i5 >= dVar.f6367p) {
                return;
            }
            C1472g c1472g = (C1472g) dVar.f6365n[i5];
            if (c1472g.f14615b.f7945z) {
                i5++;
                c1472g.d();
            } else {
                c1472g.f();
                dVar.n(i5);
            }
        }
    }

    public void e() {
        P.d dVar = this.f14401a;
        int i5 = 0;
        int i6 = new H3.b(0, dVar.f6367p - 1, 1).f3025o;
        if (i6 >= 0) {
            while (true) {
                ((C1429i) dVar.f6365n[i5]).f14474b.resumeWith(o3.z.f13166a);
                if (i5 == i6) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        dVar.g();
    }
}
