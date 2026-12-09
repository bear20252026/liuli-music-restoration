package C;

import H0.C0205f;
import N.C0374r0;
import N.C0381v;
import N0.C0390a;
import e0.InterfaceC0664g;
import java.util.List;
import p3.AbstractC1307o;
import w0.InterfaceC1650t;
import z0.C1823i0;

/* renamed from: C.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0107z extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1111o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f1112p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0107z(C0081j0 c0081j0, int i5) {
        super(1);
        this.f1111o = i5;
        this.f1112p = c0081j0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B3.c
    public final Object invoke(Object obj) {
        B3.c cVar;
        o3.z zVar;
        z0.K0 k02;
        boolean z4 = false;
        o3.z zVar2 = null;
        o3.z zVar3 = o3.z.f13166a;
        C0081j0 c0081j0 = this.f1112p;
        switch (this.f1111o) {
            case 0:
                InterfaceC1650t interfaceC1650t = (InterfaceC1650t) obj;
                R0 d5 = c0081j0.d();
                if (d5 != null) {
                    d5.f802c = interfaceC1650t;
                }
                return zVar3;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                c0081j0.f931q.setValue(bool);
                return zVar3;
            case 2:
                List list = (List) obj;
                if (c0081j0.d() != null) {
                    R0 d6 = c0081j0.d();
                    C3.l.c(d6);
                    list.add(d6.f800a);
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 3:
                C0205f c0205f = (C0205f) obj;
                N0.D d7 = c0081j0.f919e;
                C0107z c0107z = c0081j0.f934t;
                if (d7 != null) {
                    N0.y n5 = c0081j0.f918d.n(AbstractC1307o.W(new Object(), new C0390a(c0205f, 1)));
                    d7.a(null, n5);
                    c0107z.invoke(n5);
                    zVar2 = zVar3;
                }
                if (zVar2 == null) {
                    String str = c0205f.f2873a;
                    int length = str.length();
                    c0107z.invoke(new N0.y(str, J2.a.w(length, length), 4));
                }
                return Boolean.TRUE;
            case 4:
                int i5 = ((N0.l) obj).f5879a;
                C0075g0 c0075g0 = c0081j0.f932r;
                c0075g0.getClass();
                if (N0.l.a(i5, 7)) {
                    cVar = c0075g0.a().f883a;
                } else if (N0.l.a(i5, 2)) {
                    cVar = c0075g0.a().f884b;
                } else if (N0.l.a(i5, 6)) {
                    cVar = c0075g0.a().f885c;
                } else if (N0.l.a(i5, 5)) {
                    cVar = c0075g0.a().f886d;
                } else if (N0.l.a(i5, 3)) {
                    cVar = c0075g0.a().f887e;
                } else if (N0.l.a(i5, 4)) {
                    cVar = c0075g0.a().f888f;
                } else {
                    if (!(N0.l.a(i5, 1) ? true : N0.l.a(i5, 0))) {
                        throw new IllegalStateException("invalid ImeAction".toString());
                    }
                    cVar = null;
                }
                if (cVar != null) {
                    cVar.invoke(c0075g0);
                    zVar = zVar3;
                } else {
                    zVar = null;
                }
                if (zVar == null) {
                    if (N0.l.a(i5, 6)) {
                        InterfaceC0664g interfaceC0664g = c0075g0.f877c;
                        if (interfaceC0664g == null) {
                            C3.l.j("focusManager");
                            throw null;
                        }
                        ((androidx.compose.ui.focus.b) interfaceC0664g).e(1);
                    } else if (N0.l.a(i5, 5)) {
                        InterfaceC0664g interfaceC0664g2 = c0075g0.f877c;
                        if (interfaceC0664g2 == null) {
                            C3.l.j("focusManager");
                            throw null;
                        }
                        ((androidx.compose.ui.focus.b) interfaceC0664g2).e(2);
                    } else if (N0.l.a(i5, 7) && (k02 = c0075g0.f875a) != null) {
                        ((C1823i0) k02).a();
                    }
                }
                return zVar3;
            default:
                N0.y yVar = (N0.y) obj;
                String str2 = yVar.f5906a.f2873a;
                C0205f c0205f2 = c0081j0.f924j;
                if (!C3.l.a(str2, c0205f2 != null ? c0205f2.f2873a : null)) {
                    c0081j0.f925k.setValue(W.f824n);
                }
                long j5 = H0.I.f2846b;
                c0081j0.g(j5);
                c0081j0.f(j5);
                c0081j0.f933s.invoke(yVar);
                C0374r0 c0374r0 = c0081j0.f916b;
                C0381v c0381v = c0374r0.f5713b;
                if (c0381v != null) {
                    c0381v.q(c0374r0, null);
                }
                return zVar3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0107z(C0081j0 c0081j0, F0.i iVar) {
        super(1);
        this.f1111o = 3;
        this.f1112p = c0081j0;
    }
}
