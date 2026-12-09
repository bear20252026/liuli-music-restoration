package z2;

import B2.C0042f;
import c3.AbstractC0582K;
import c3.C0579H;
import java.util.List;
import u1.BinderC1520g;
import u1.C1518e;

/* renamed from: z2.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1871M implements T, K0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17863n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f17864o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f17865p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f17866q;

    public /* synthetic */ C1871M(int i5, Object obj, Object obj2, boolean z4) {
        this.f17863n = i5;
        this.f17864o = obj;
        this.f17866q = obj2;
        this.f17865p = z4;
    }

    @Override // z2.K0
    public void a(C1912s0 c1912s0) {
        L0 l02 = (L0) this.f17864o;
        l02.getClass();
        g3.C q5 = l02.f17852g.q(c1912s0, AbstractC0582K.p((u1.G) this.f17866q), -1, -9223372036854775807L);
        C0042f c0042f = new C0042f(l02, c1912s0, this.f17865p);
        q5.a(new g3.r(q5, 0, c0042f), g3.p.f9775n);
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f17863n) {
            case 0:
                V v4 = (V) this.f17864o;
                v4.getClass();
                interfaceC1906p.X0(v4.f17914c, i5, ((C1518e) this.f17866q).c(), this.f17865p);
                return;
            case 1:
                V v5 = (V) this.f17864o;
                v5.getClass();
                C0579H j5 = AbstractC0582K.j();
                int i6 = 0;
                while (true) {
                    List list = (List) this.f17866q;
                    if (i6 >= list.size()) {
                        interfaceC1906p.U0(v5.f17914c, i5, new BinderC1520g(j5.h()), this.f17865p);
                        return;
                    } else {
                        j5.a(((u1.G) list.get(i6)).b(true));
                        i6++;
                    }
                }
            default:
                V v6 = (V) this.f17864o;
                v6.getClass();
                interfaceC1906p.n0(v6.f17914c, i5, ((u1.G) this.f17866q).b(true), this.f17865p);
                return;
        }
    }

    public /* synthetic */ C1871M(V v4, Object obj, int i5) {
        this.f17863n = i5;
        this.f17864o = v4;
        this.f17866q = obj;
        this.f17865p = true;
    }
}
