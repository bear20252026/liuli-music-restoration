package u1;

import D1.C0131p;
import N.C0367n0;
import android.os.Looper;
import b3.InterfaceC0546e;
import c3.AbstractC0582K;
import c3.C0580I;
import f1.AbstractC0703a;
import java.util.Objects;
import v.AbstractC1557c;
import w2.C1666E;
import w2.C1670a;
import w2.C1672c;
import w2.C1673d;
import z2.A0;
import z2.B0;
import z2.C1912s0;
import z2.C1925z;
import z2.InterfaceC1885e0;
import z2.InterfaceC1910r0;
import z2.h1;

/* renamed from: u1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1528o implements InterfaceC0546e, Q1.r, x1.k, InterfaceC1885e0, A0, h1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f15382n;

    public /* synthetic */ C1528o(int i5) {
        this.f15382n = i5;
    }

    @Override // z2.A0
    public void a(InterfaceC1910r0 interfaceC1910r0, int i5) {
        switch (this.f15382n) {
            case 26:
                interfaceC1910r0.getClass();
                return;
            case 27:
                interfaceC1910r0.getClass();
                return;
            default:
                interfaceC1910r0.c(i5);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v2, types: [u1.E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [u1.w, u1.x] */
    @Override // b3.InterfaceC0546e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r64) {
        /*
            Method dump skipped, instructions count: 1518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.C1528o.apply(java.lang.Object):java.lang.Object");
    }

    @Override // Q1.r
    public Q1.o[] e() {
        switch (this.f15382n) {
            case AbstractC1557c.f15656e /* 10 */:
                return new Q1.o[]{new C1670a()};
            case 11:
                return new Q1.o[]{new C1672c()};
            case 12:
                return new Q1.o[]{new C1673d()};
            case 13:
                return new Q1.o[]{new w2.z()};
            case 14:
                d.F f5 = n2.k.f12743j;
                x1.w wVar = new x1.w(0L);
                C0580I c0580i = AbstractC0582K.f8806o;
                return new Q1.o[]{new C1666E(1, f5, wVar, new C0367n0(c3.f0.f8859r))};
            default:
                return new Q1.o[]{new x2.d()};
        }
    }

    @Override // z2.h1
    public Object f(B0 b02, C1912s0 c1912s0, int i5) {
        AbstractC0703a.p(b02);
        throw null;
    }

    @Override // z2.InterfaceC1885e0
    public void g(z2.V v4) {
        switch (this.f15382n) {
            case 19:
                if (v4.K0()) {
                    C1925z c1925z = v4.f17912a;
                    c1925z.getClass();
                    x1.c.i(Looper.myLooper() == c1925z.f18318e.getLooper());
                    c1925z.f18317d.getClass();
                    return;
                }
                return;
            case 20:
                AbstractC0703a.r(v4);
                throw null;
            case 21:
                v4.f17919h.f(26, new C0131p(1));
                return;
            case 22:
                C1925z c1925z2 = v4.f17912a;
                Objects.requireNonNull(c1925z2);
                c1925z2.S0(new F1.I(16, c1925z2));
                return;
            case 23:
                AbstractC0703a.r(v4);
                throw null;
            case 24:
                if (v4.K0()) {
                    C1925z c1925z3 = v4.f17912a;
                    c1925z3.getClass();
                    x1.c.i(Looper.myLooper() == c1925z3.f18318e.getLooper());
                    c1925z3.f18317d.getClass();
                    return;
                }
                return;
            default:
                if (v4.K0()) {
                    C1925z c1925z4 = v4.f17912a;
                    c1925z4.getClass();
                    x1.c.i(Looper.myLooper() == c1925z4.f18318e.getLooper());
                    c1925z4.f18317d.getClass();
                    return;
                }
                return;
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        ((V) obj).A(1);
    }

    public /* synthetic */ C1528o(String str) {
        this.f15382n = 29;
    }
}
