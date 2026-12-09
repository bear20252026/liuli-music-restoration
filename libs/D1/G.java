package D1;

import K1.C0316w;
import N.U0;
import Q1.InterfaceC0434f;
import android.os.RemoteException;
import android.view.Surface;
import b3.InterfaceC0546e;
import c3.AbstractC0582K;
import c3.C0579H;
import e4.C0690b;
import g.InterfaceC0714b;
import java.io.IOException;
import k2.C0887j;
import n2.C1146a;
import n2.C1152g;
import n2.C1153h;
import p3.AbstractC1306n;
import u1.C1530q;
import v.AbstractC1557c;
import w1.C1659c;
import z2.B0;
import z2.B1;
import z2.C1875b;
import z2.C1894j;
import z2.C1912s0;
import z2.C1925z;
import z2.InterfaceC1885e0;
import z2.InterfaceC1906p;
import z2.f1;
import z2.h1;
import z2.i1;
import z2.k1;
import z2.r1;
import z2.y1;
import z2.z1;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements x1.k, I1.B, M1.m, InterfaceC0434f, InterfaceC0714b, InterfaceC0546e, x1.e, InterfaceC1885e0, h1, f1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1336n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1337o;

    public /* synthetic */ G() {
        this.f1336n = 14;
        this.f1337o = C0690b.f9358d;
    }

    @Override // z2.f1
    public void a(r1 r1Var, C1912s0 c1912s0) {
        ((x1.e) this.f1337o).b(r1Var);
    }

    @Override // b3.InterfaceC0546e
    public Object apply(Object obj) {
        k2.q qVar = (k2.q) obj;
        ((C0887j) this.f1337o).getClass();
        return qVar;
    }

    @Override // x1.e
    public void b(Object obj) {
        switch (this.f1336n) {
            case 17:
                C1146a c1146a = (C1146a) obj;
                C1153h c1153h = (C1153h) this.f1337o;
                c1153h.getClass();
                long j5 = c1146a.f12719b;
                c1153h.f12730b.getClass();
                C1152g c1152g = new C1152g(j5, d.F.s(c1146a.f12720c, c1146a.f12718a));
                c1153h.f12732d.add(c1152g);
                long j6 = c1153h.f12739k;
                if (j6 == -9223372036854775807L || c1146a.f12719b >= j6) {
                    c1153h.c(c1152g);
                    return;
                }
                return;
            case 18:
                ((C0579H) this.f1337o).a((C1146a) obj);
                return;
            default:
                ((r1) obj).q((Surface) this.f1337o);
                return;
        }
    }

    @Override // I1.B
    public int c(Object obj) {
        I1.n nVar = (I1.n) obj;
        nVar.getClass();
        C1530q c1530q = (C1530q) this.f1337o;
        String str = c1530q.f15478n;
        String str2 = nVar.f3155b;
        return ((str2.equals(str) || str2.equals(I1.C.b(c1530q))) && nVar.c(c1530q, false)) ? 1 : 0;
    }

    @Override // g.InterfaceC0714b
    public void d(Object obj) {
        ((B3.c) ((U0) this.f1337o).getValue()).invoke(obj);
    }

    public void e() {
        B3.e eVar = (B3.e) this.f1337o;
        synchronized (X.n.f7749b) {
            X.n.f7754g = AbstractC1306n.w0(X.n.f7754g, eVar);
        }
    }

    @Override // z2.h1
    public Object f(B0 b02, C1912s0 c1912s0, int i5) {
        Object obj = this.f1337o;
        switch (this.f1336n) {
            case 22:
                return b02.k(c1912s0, (c3.f0) ((AbstractC0582K) obj));
            default:
                g3.t tVar = g3.t.f9780o;
                if (!b02.i()) {
                    ((f1) obj).a(b02.f17759s, c1912s0);
                    i1.v1(c1912s0, i5, new z1(0));
                }
                return g3.t.f9780o;
        }
    }

    @Override // z2.InterfaceC1885e0
    public void g(z2.V v4) {
        switch (this.f1336n) {
            case 20:
                InterfaceC1906p interfaceC1906p = v4.f17934w;
                C1925z c1925z = v4.f17912a;
                if (interfaceC1906p != null) {
                    x1.c.n("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
                    c1925z.R0();
                    return;
                }
                C1894j c1894j = (C1894j) this.f1337o;
                v4.f17934w = c1894j.f18098c;
                v4.f17928q = c1894j.f18100e;
                u1.T t4 = c1894j.f18101f;
                v4.f17929r = t4;
                u1.T t5 = c1894j.f18102g;
                v4.f17930s = t5;
                u1.T Q02 = z2.V.Q0(t4, t5);
                v4.f17931t = Q02;
                AbstractC0582K abstractC0582K = c1894j.f18106k;
                v4.f17926o = abstractC0582K;
                v4.f17927p = C1875b.a(abstractC0582K, v4.f17928q, Q02);
                v4.f17925n = c1894j.f18105j;
                try {
                    c1894j.f18098c.asBinder().linkToDeath(v4.f17918g, 0);
                    B1 b12 = v4.f17916e;
                    v4.f17922k = new B1(b12.f17769a.b(), c1894j.f18096a, c1894j.f18097b, b12.f17769a.n(), c1894j.f18098c, c1894j.f18103h);
                    c1925z.a();
                    return;
                } catch (RemoteException unused) {
                    c1925z.R0();
                    return;
                }
            default:
                if (v4.K0() && v4.f17921j.isEmpty()) {
                    y1 y1Var = v4.f17925n.f18175c;
                    long j5 = y1Var.f18306c;
                    y1 y1Var2 = (y1) this.f1337o;
                    if (j5 >= y1Var2.f18306c || !k1.e(y1Var2, y1Var)) {
                        return;
                    }
                    v4.f17925n = v4.f17925n.j(y1Var2);
                    return;
                }
                return;
        }
    }

    @Override // M1.m
    public c3.f0 h(int i5, u1.h0 h0Var, int[] iArr) {
        C0579H j5 = AbstractC0582K.j();
        for (int i6 = 0; i6 < h0Var.f15235a; i6++) {
            int i7 = i6;
            j5.a(new M1.f(i5, h0Var, i7, (M1.i) this.f1337o, iArr[i6]));
        }
        return j5.h();
    }

    @Override // x1.k
    public void invoke(Object obj) {
        switch (this.f1336n) {
            case 0:
                ((u1.V) obj).l((C1659c) this.f1337o);
                return;
            case 1:
                ((u1.V) obj).s(((J) this.f1337o).f1342a.f1356K);
                return;
            case 2:
                ((u1.V) obj).M((u1.L) this.f1337o);
                return;
            case 3:
            default:
                ((E1.j) obj).getClass();
                return;
            case 4:
                E1.j jVar = (E1.j) obj;
                int i5 = jVar.f1970x;
                C0121f c0121f = (C0121f) this.f1337o;
                jVar.f1970x = i5 + c0121f.f1560g;
                jVar.f1971y += c0121f.f1558e;
                return;
            case AbstractC1557c.f15657f /* 5 */:
                E1.j jVar2 = (E1.j) obj;
                jVar2.getClass();
                jVar2.f1968v = ((C0316w) this.f1337o).f4619a;
                return;
        }
    }

    @Override // Q1.InterfaceC0434f
    public long p(long j5) {
        return x1.y.j((j5 * r0.f6645e) / 1000000, 0L, ((Q1.u) this.f1337o).f6650j - 1);
    }

    public /* synthetic */ G(int i5, Object obj) {
        this.f1336n = i5;
        this.f1337o = obj;
    }

    public /* synthetic */ G(E1.a aVar, C0121f c0121f) {
        this.f1336n = 4;
        this.f1337o = c0121f;
    }

    public /* synthetic */ G(E1.a aVar, K1.r rVar, C0316w c0316w, IOException iOException, boolean z4) {
        this.f1336n = 5;
        this.f1337o = c0316w;
    }

    public /* synthetic */ G(E1.a aVar, Object obj, long j5) {
        this.f1336n = 6;
        this.f1337o = obj;
    }
}
