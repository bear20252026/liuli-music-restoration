package D1;

import G.C0182k;
import android.text.TextUtils;
import c3.AbstractC0582K;
import c3.C0579H;
import java.util.List;
import u1.BinderC1520g;
import z2.AbstractC1913t;
import z2.B1;
import z2.BinderC1887f0;
import z2.C1912s0;
import z2.InterfaceC1906p;
import z2.K0;
import z2.L0;

/* loaded from: classes.dex */
public final /* synthetic */ class D implements x1.k, z2.T, K0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1332n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1333o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1334p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1335q;

    public /* synthetic */ D(int i5, u1.W w4, u1.W w5) {
        this.f1332n = 0;
        this.f1333o = i5;
        this.f1334p = w4;
        this.f1335q = w5;
    }

    @Override // z2.K0
    public void a(C1912s0 c1912s0) {
        L0 l02 = (L0) this.f1334p;
        l02.getClass();
        A2.Q q5 = (A2.Q) this.f1335q;
        if (TextUtils.isEmpty(q5.f167n)) {
            x1.c.x("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        g3.w k5 = l02.f17852g.k(c1912s0, AbstractC0582K.p(AbstractC1913t.h(q5)));
        C0182k c0182k = new C0182k(l02, c1912s0, this.f1333o);
        k5.a(new g3.r(k5, 0, c0182k), g3.p.f9775n);
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f1332n) {
            case 1:
                z2.V v4 = (z2.V) this.f1334p;
                v4.getClass();
                C0579H j5 = AbstractC0582K.j();
                int i6 = 0;
                while (true) {
                    List list = (List) this.f1335q;
                    if (i6 >= list.size()) {
                        interfaceC1906p.F(v4.f17914c, i5, this.f1333o, new BinderC1520g(j5.h()));
                        return;
                    } else {
                        j5.a(((u1.G) list.get(i6)).b(true));
                        i6++;
                    }
                }
            default:
                z2.V v5 = (z2.V) this.f1334p;
                B1 b12 = v5.f17922k;
                b12.getClass();
                int g5 = b12.f17769a.g();
                int i7 = this.f1333o;
                u1.G g6 = (u1.G) this.f1335q;
                BinderC1887f0 binderC1887f0 = v5.f17914c;
                if (g5 >= 2) {
                    interfaceC1906p.K(binderC1887f0, i5, i7, g6.b(true));
                    return;
                } else {
                    interfaceC1906p.k1(binderC1887f0, i5, i7 + 1, g6.b(true));
                    interfaceC1906p.X(binderC1887f0, i5, i7);
                    return;
                }
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        int i5 = this.f1333o;
        v4.g(i5);
        v4.j(i5, (u1.W) this.f1334p, (u1.W) this.f1335q);
    }

    public /* synthetic */ D(Object obj, int i5, Object obj2, int i6) {
        this.f1332n = i6;
        this.f1334p = obj;
        this.f1333o = i5;
        this.f1335q = obj2;
    }

    public /* synthetic */ D(L0 l02, A2.Q q5, int i5) {
        this.f1332n = 4;
        this.f1334p = l02;
        this.f1335q = q5;
        this.f1333o = i5;
    }
}
