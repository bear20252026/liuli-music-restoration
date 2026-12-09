package D2;

import F1.H;
import G.C0182k;
import G1.l;
import G1.m;
import H3.c;
import K1.A;
import K1.AbstractC0303i;
import K1.C0316w;
import K1.E;
import K1.h0;
import android.graphics.Typeface;
import android.util.Base64;
import c3.AbstractC0582K;
import c4.e;
import h1.C0792h;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import m.C0993G;
import m.C1000e;
import m1.C1058s;
import m1.C1059t;
import m4.d;
import n1.C1143a;
import n1.C1144b;
import o.AbstractC1176O;
import o.AbstractC1188b;
import o.C1174M;
import o.C1175N;
import p.F0;
import p.InterfaceC1234C;
import p.InterfaceC1267s;
import p3.AbstractC1287A;
import q2.C1360a;
import u1.T;
import x1.r;
import x1.y;
import z2.B0;
import z2.C1888g;
import z2.C1912s0;
import z2.InterfaceC1886f;
import z2.RunnableC1878c;
import z2.v1;
import z2.w1;

/* loaded from: classes.dex */
public final class a implements E, m, F0, n2.m {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1759n;

    /* renamed from: o, reason: collision with root package name */
    public Object f1760o;

    /* renamed from: p, reason: collision with root package name */
    public Object f1761p;

    /* renamed from: q, reason: collision with root package name */
    public Object f1762q;

    /* renamed from: r, reason: collision with root package name */
    public Object f1763r;

    public a(int i5) {
        this.f1759n = i5;
        switch (i5) {
            case 8:
                this.f1760o = new r();
                this.f1761p = new r();
                this.f1762q = new C1360a();
                return;
            default:
                this.f1761p = new ArrayDeque();
                this.f1762q = new ArrayDeque();
                this.f1763r = new ArrayDeque();
                return;
        }
    }

    public boolean A(C1912s0 c1912s0) {
        boolean z4;
        synchronized (this.f1760o) {
            z4 = ((C1000e) this.f1762q).get(c1912s0) != null;
        }
        return z4;
    }

    public boolean B(C1912s0 c1912s0, int i5) {
        C1888g c1888g;
        synchronized (this.f1760o) {
            c1888g = (C1888g) ((C1000e) this.f1762q).get(c1912s0);
        }
        B0 b02 = (B0) ((WeakReference) this.f1763r).get();
        return c1888g != null && c1888g.f18044e.a(i5) && b02 != null && b02.f17759s.z().a(i5);
    }

    public boolean C(C1912s0 c1912s0, int i5) {
        C1888g c1888g;
        synchronized (this.f1760o) {
            c1888g = (C1888g) ((C1000e) this.f1762q).get(c1912s0);
        }
        return c1888g != null && c1888g.f18043d.a(i5);
    }

    @Override // G1.m
    public void D(int i5, A a5) {
        if (G(i5, a5)) {
            ((l) this.f1762q).f();
        }
    }

    public boolean E(C1912s0 c1912s0, v1 v1Var) {
        C1888g c1888g;
        synchronized (this.f1760o) {
            c1888g = (C1888g) ((C1000e) this.f1762q).get(c1912s0);
        }
        if (c1888g != null) {
            w1 w1Var = c1888g.f18043d;
            w1Var.getClass();
            v1Var.getClass();
            if (w1Var.f18282a.contains(v1Var)) {
                return true;
            }
        }
        return false;
    }

    @Override // K1.E
    public void F(int i5, A a5, K1.r rVar, C0316w c0316w) {
        if (G(i5, a5)) {
            ((C0182k) this.f1761p).s(rVar, H(c0316w, a5));
        }
    }

    public boolean G(int i5, A a5) {
        A a6;
        Object obj = this.f1760o;
        AbstractC0303i abstractC0303i = (AbstractC0303i) this.f1763r;
        if (a5 != null) {
            a6 = abstractC0303i.t(obj, a5);
            if (a6 == null) {
                return false;
            }
        } else {
            a6 = null;
        }
        int v4 = abstractC0303i.v(i5, obj);
        C0182k c0182k = (C0182k) this.f1761p;
        if (c0182k.f2630o != v4 || !y.a((A) c0182k.f2631p, a6)) {
            this.f1761p = new C0182k((CopyOnWriteArrayList) abstractC0303i.f4485c.f2632q, v4, a6);
        }
        l lVar = (l) this.f1762q;
        if (lVar.f2758a == v4 && y.a(lVar.f2759b, a6)) {
            return true;
        }
        this.f1762q = new l(abstractC0303i.f4486d.f2760c, v4, a6);
        return true;
    }

    public C0316w H(C0316w c0316w, A a5) {
        AbstractC0303i abstractC0303i = (AbstractC0303i) this.f1763r;
        Object obj = this.f1760o;
        long j5 = c0316w.f4623e;
        long u4 = abstractC0303i.u(j5, obj);
        long j6 = c0316w.f4624f;
        long u5 = abstractC0303i.u(j6, obj);
        return (u4 == j5 && u5 == j6) ? c0316w : new C0316w(c0316w.f4620b, c0316w.f4621c, u4, u5);
    }

    @Override // K1.E
    public void I(int i5, A a5, K1.r rVar, C0316w c0316w) {
        if (G(i5, a5)) {
            ((C0182k) this.f1761p).q(rVar, H(c0316w, a5));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J() {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.a.J():void");
    }

    public void K(C1912s0 c1912s0) {
        synchronized (this.f1760o) {
            try {
                C1888g c1888g = (C1888g) ((C1000e) this.f1762q).remove(c1912s0);
                if (c1888g == null) {
                    return;
                }
                ((C1000e) this.f1761p).remove(c1888g.f18040a);
                c1888g.f18041b.c();
                B0 b02 = (B0) ((WeakReference) this.f1763r).get();
                if (b02 == null || b02.i()) {
                    return;
                }
                y.I(b02.f17752l, new RunnableC1878c(b02, c1912s0, 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G1.m
    public void L(int i5, A a5, int i6) {
        if (G(i5, a5)) {
            ((l) this.f1762q).d(i6);
        }
    }

    @Override // K1.E
    public void N(int i5, A a5, C0316w c0316w) {
        if (G(i5, a5)) {
            ((C0182k) this.f1761p).i(H(c0316w, a5));
        }
    }

    @Override // G1.m
    public void O(int i5, A a5) {
        if (G(i5, a5)) {
            ((l) this.f1762q).b();
        }
    }

    @Override // G1.m
    public void S(int i5, A a5) {
        if (G(i5, a5)) {
            ((l) this.f1762q).a();
        }
    }

    @Override // K1.E
    public void T(int i5, A a5, K1.r rVar, C0316w c0316w, IOException iOException, boolean z4) {
        if (G(i5, a5)) {
            ((C0182k) this.f1761p).r(rVar, H(c0316w, a5), iOException, z4);
        }
    }

    @Override // p.D0
    public long c(p.r rVar, p.r rVar2, p.r rVar3) {
        Iterator it = d.S(0, rVar.b()).iterator();
        long j5 = 0;
        while (((c) it).f3029p) {
            int a5 = ((AbstractC1287A) it).a();
            j5 = Math.max(j5, ((InterfaceC1267s) this.f1760o).get(a5).d(rVar.a(a5), rVar2.a(a5), rVar3.a(a5)));
        }
        return j5;
    }

    public void d(Object obj, C1912s0 c1912s0, w1 w1Var, T t4) {
        synchronized (this.f1760o) {
            try {
                C1912s0 v4 = v(obj);
                if (v4 == null) {
                    ((C1000e) this.f1761p).put(obj, c1912s0);
                    ((C1000e) this.f1762q).put(c1912s0, new C1888g(obj, new y0.T(), w1Var, t4));
                } else {
                    C1888g c1888g = (C1888g) ((C1000e) this.f1762q).get(v4);
                    x1.c.j(c1888g);
                    c1888g.f18043d = w1Var;
                    c1888g.f18044e = t4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p.D0
    public p.r e(p.r rVar, p.r rVar2, p.r rVar3) {
        if (((p.r) this.f1763r) == null) {
            this.f1763r = rVar3.c();
        }
        p.r rVar4 = (p.r) this.f1763r;
        if (rVar4 == null) {
            C3.l.j("endVelocityVector");
            throw null;
        }
        int b5 = rVar4.b();
        for (int i5 = 0; i5 < b5; i5++) {
            p.r rVar5 = (p.r) this.f1763r;
            if (rVar5 == null) {
                C3.l.j("endVelocityVector");
                throw null;
            }
            rVar5.e(((InterfaceC1267s) this.f1760o).get(i5).e(rVar.a(i5), rVar2.a(i5), rVar3.a(i5)), i5);
        }
        p.r rVar6 = (p.r) this.f1763r;
        if (rVar6 != null) {
            return rVar6;
        }
        C3.l.j("endVelocityVector");
        throw null;
    }

    @Override // p.D0
    public p.r f(long j5, p.r rVar, p.r rVar2, p.r rVar3) {
        if (((p.r) this.f1762q) == null) {
            this.f1762q = rVar3.c();
        }
        p.r rVar4 = (p.r) this.f1762q;
        if (rVar4 == null) {
            C3.l.j("velocityVector");
            throw null;
        }
        int b5 = rVar4.b();
        for (int i5 = 0; i5 < b5; i5++) {
            p.r rVar5 = (p.r) this.f1762q;
            if (rVar5 == null) {
                C3.l.j("velocityVector");
                throw null;
            }
            rVar5.e(((InterfaceC1267s) this.f1760o).get(i5).c(j5, rVar.a(i5), rVar2.a(i5), rVar3.a(i5)), i5);
        }
        p.r rVar6 = (p.r) this.f1762q;
        if (rVar6 != null) {
            return rVar6;
        }
        C3.l.j("velocityVector");
        throw null;
    }

    @Override // p.D0
    public p.r g(long j5, p.r rVar, p.r rVar2, p.r rVar3) {
        if (((p.r) this.f1761p) == null) {
            this.f1761p = rVar.c();
        }
        p.r rVar4 = (p.r) this.f1761p;
        if (rVar4 == null) {
            C3.l.j("valueVector");
            throw null;
        }
        int b5 = rVar4.b();
        for (int i5 = 0; i5 < b5; i5++) {
            p.r rVar5 = (p.r) this.f1761p;
            if (rVar5 == null) {
                C3.l.j("valueVector");
                throw null;
            }
            rVar5.e(((InterfaceC1267s) this.f1760o).get(i5).b(j5, rVar.a(i5), rVar2.a(i5), rVar3.a(i5)), i5);
        }
        p.r rVar6 = (p.r) this.f1761p;
        if (rVar6 != null) {
            return rVar6;
        }
        C3.l.j("valueVector");
        throw null;
    }

    @Override // K1.E
    public void i(int i5, A a5, K1.r rVar, C0316w c0316w) {
        if (G(i5, a5)) {
            ((C0182k) this.f1761p).p(rVar, H(c0316w, a5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
    
        r9.F(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        r10.reset();
        r6.E(r9.f16706a, r9.f16708c);
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cf  */
    @Override // n2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(byte[] r35, int r36, int r37, n2.l r38, x1.e r39) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.a.k(byte[], int, int, n2.l, x1.e):void");
    }

    @Override // n2.m
    public int m() {
        return 2;
    }

    public void n(C1912s0 c1912s0, int i5, InterfaceC1886f interfaceC1886f) {
        synchronized (this.f1760o) {
            try {
                C1888g c1888g = (C1888g) ((C1000e) this.f1762q).get(c1912s0);
                if (c1888g != null) {
                    T t4 = c1888g.f18046g;
                    t4.getClass();
                    e eVar = new e();
                    eVar.b(t4.f15099a);
                    eVar.a(i5);
                    c1888g.f18046g = new T(eVar.d());
                    c1888g.f18042c.add(interfaceC1886f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        J();
    }

    public void p(i4.e eVar) {
        C3.l.f(eVar, "call");
        eVar.f10168o.decrementAndGet();
        o((ArrayDeque) this.f1762q, eVar);
    }

    public void q(C1888g c1888g) {
        B0 b02 = (B0) ((WeakReference) this.f1763r).get();
        if (b02 == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            InterfaceC1886f interfaceC1886f = (InterfaceC1886f) c1888g.f18042c.poll();
            if (interfaceC1886f == null) {
                c1888g.f18045f = false;
                return;
            }
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            y.I(b02.f17752l, new D1.A(b02, v(c1888g.f18040a), new H(this, interfaceC1886f, atomicBoolean2, c1888g, atomicBoolean, 1)));
            atomicBoolean2.set(false);
        }
    }

    public void r(final C1912s0 c1912s0) {
        synchronized (this.f1760o) {
            try {
                C1888g c1888g = (C1888g) ((C1000e) this.f1762q).get(c1912s0);
                if (c1888g == null) {
                    return;
                }
                final T t4 = c1888g.f18046g;
                c1888g.f18046g = T.f15097b;
                c1888g.f18042c.add(new InterfaceC1886f(c1912s0, t4) { // from class: z2.d

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ C1912s0 f18027b;

                    @Override // z2.InterfaceC1886f
                    public final g3.w run() {
                        B0 b02 = (B0) ((WeakReference) D2.a.this.f1763r).get();
                        if (b02 != null) {
                            b02.p(this.f18027b);
                        }
                        return g3.t.f9780o;
                    }
                });
                if (c1888g.f18045f) {
                    return;
                }
                c1888g.f18045f = true;
                q(c1888g);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public T s(C1912s0 c1912s0) {
        synchronized (this.f1760o) {
            try {
                C1888g c1888g = (C1888g) ((C1000e) this.f1762q).get(c1912s0);
                if (c1888g == null) {
                    return null;
                }
                return c1888g.f18044e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractC0582K t() {
        AbstractC0582K k5;
        synchronized (this.f1760o) {
            k5 = AbstractC0582K.k(((C1000e) this.f1761p).values());
        }
        return k5;
    }

    public String toString() {
        switch (this.f1759n) {
            case 4:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f1761p) + ", mProviderPackage: " + ((String) this.f1762q) + ", mQuery: " + ((String) this.f1763r) + ", mCertificates:");
                int i5 = 0;
                while (true) {
                    List list = (List) this.f1760o;
                    if (i5 >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i5);
                    for (int i6 = 0; i6 < list2.size(); i6++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i6), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i5++;
                }
            default:
                return super.toString();
        }
    }

    @Override // G1.m
    public void u(int i5, A a5, Exception exc) {
        if (G(i5, a5)) {
            ((l) this.f1762q).e(exc);
        }
    }

    public C1912s0 v(Object obj) {
        C1912s0 c1912s0;
        synchronized (this.f1760o) {
            c1912s0 = (C1912s0) ((C1000e) this.f1761p).get(obj);
        }
        return c1912s0;
    }

    @Override // G1.m
    public void w(int i5, A a5) {
        if (G(i5, a5)) {
            ((l) this.f1762q).c();
        }
    }

    public y0.T x(C1912s0 c1912s0) {
        C1888g c1888g;
        synchronized (this.f1760o) {
            c1888g = (C1888g) ((C1000e) this.f1762q).get(c1912s0);
        }
        if (c1888g != null) {
            return c1888g.f18041b;
        }
        return null;
    }

    public p.r y(p.r rVar, p.r rVar2) {
        if (((p.r) this.f1763r) == null) {
            this.f1763r = rVar.c();
        }
        p.r rVar3 = (p.r) this.f1763r;
        if (rVar3 == null) {
            C3.l.j("targetVector");
            throw null;
        }
        int i5 = 0;
        for (int b5 = rVar3.b(); i5 < b5; b5 = b5) {
            p.r rVar4 = (p.r) this.f1763r;
            if (rVar4 == null) {
                C3.l.j("targetVector");
                throw null;
            }
            float a5 = rVar.a(i5);
            float a6 = rVar2.a(i5);
            C1175N c1175n = (C1175N) ((C0792h) this.f1760o).f9926o;
            double b6 = c1175n.b(a6);
            double d5 = AbstractC1176O.f12851a;
            float f5 = c1175n.f12849a * c1175n.f12850b;
            rVar4.e((Math.signum(a6) * ((float) (Math.exp((d5 / (d5 - 1.0d)) * b6) * f5))) + a5, i5);
            i5++;
        }
        p.r rVar5 = (p.r) this.f1763r;
        if (rVar5 != null) {
            return rVar5;
        }
        C3.l.j("targetVector");
        throw null;
    }

    public p.r z(long j5, p.r rVar, p.r rVar2) {
        if (((p.r) this.f1762q) == null) {
            this.f1762q = rVar.c();
        }
        p.r rVar3 = (p.r) this.f1762q;
        if (rVar3 == null) {
            C3.l.j("velocityVector");
            throw null;
        }
        int b5 = rVar3.b();
        for (int i5 = 0; i5 < b5; i5++) {
            p.r rVar4 = (p.r) this.f1762q;
            if (rVar4 == null) {
                C3.l.j("velocityVector");
                throw null;
            }
            rVar.getClass();
            long j6 = j5 / 1000000;
            C1174M a5 = ((C1175N) ((C0792h) this.f1760o).f9926o).a(rVar2.a(i5));
            long j7 = a5.f12848c;
            rVar4.e((((Math.signum(a5.f12846a) * AbstractC1188b.a(j7 > 0 ? ((float) j6) / ((float) j7) : 1.0f).f12881b) * a5.f12847b) / ((float) j7)) * 1000.0f, i5);
        }
        p.r rVar5 = (p.r) this.f1762q;
        if (rVar5 != null) {
            return rVar5;
        }
        C3.l.j("velocityVector");
        throw null;
    }

    public a(W3.a aVar) {
        this.f1759n = 0;
        this.f1762q = "";
        this.f1763r = "";
        this.f1760o = aVar;
        this.f1761p = aVar.getDescriptor().b();
    }

    public a(String str, String str2, String str3, List list) {
        this.f1759n = 4;
        str.getClass();
        this.f1761p = str;
        str2.getClass();
        this.f1762q = str2;
        this.f1763r = str3;
        list.getClass();
        this.f1760o = list;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
    }

    public a(B0 b02) {
        this.f1759n = 9;
        this.f1761p = new C0993G(0);
        this.f1762q = new C0993G(0);
        this.f1760o = new Object();
        this.f1763r = new WeakReference(b02);
    }

    public a(Typeface typeface, C1144b c1144b) {
        int i5;
        int i6;
        this.f1759n = 5;
        this.f1763r = typeface;
        this.f1760o = c1144b;
        this.f1762q = new C1058s(1024);
        int a5 = c1144b.a(6);
        if (a5 != 0) {
            int i7 = a5 + c1144b.f12714n;
            i5 = ((ByteBuffer) c1144b.f12717q).getInt(((ByteBuffer) c1144b.f12717q).getInt(i7) + i7);
        } else {
            i5 = 0;
        }
        this.f1761p = new char[i5 * 2];
        int a6 = c1144b.a(6);
        if (a6 != 0) {
            int i8 = a6 + c1144b.f12714n;
            i6 = ((ByteBuffer) c1144b.f12717q).getInt(((ByteBuffer) c1144b.f12717q).getInt(i8) + i8);
        } else {
            i6 = 0;
        }
        for (int i9 = 0; i9 < i6; i9++) {
            C1059t c1059t = new C1059t(this, i9);
            C1143a c5 = c1059t.c();
            int a7 = c5.a(4);
            Character.toChars(a7 != 0 ? ((ByteBuffer) c5.f12717q).getInt(a7 + c5.f12714n) : 0, (char[]) this.f1761p, i9 * 2);
            if (c1059t.b() > 0) {
                ((C1058s) this.f1762q).a(c1059t, 0, c1059t.b() - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    public a(C0792h c0792h) {
        this.f1759n = 7;
        this.f1760o = c0792h;
        c0792h.getClass();
    }

    public a(AbstractC0303i abstractC0303i, Object obj) {
        this.f1759n = 1;
        this.f1763r = abstractC0303i;
        this.f1761p = new C0182k((CopyOnWriteArrayList) abstractC0303i.f4485c.f2632q, 0, (A) null);
        this.f1762q = new l(abstractC0303i.f4486d.f2760c, 0, null);
        this.f1760o = obj;
    }

    public a(InterfaceC1267s interfaceC1267s) {
        this.f1759n = 6;
        this.f1760o = interfaceC1267s;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC1234C interfaceC1234C) {
        this((InterfaceC1267s) new C0792h(10, interfaceC1234C));
        this.f1759n = 6;
    }

    public a(h0 h0Var, boolean[] zArr) {
        this.f1759n = 2;
        this.f1760o = h0Var;
        this.f1761p = zArr;
        int i5 = h0Var.f4562a;
        this.f1762q = new boolean[i5];
        this.f1763r = new boolean[i5];
    }
}
