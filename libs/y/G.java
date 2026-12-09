package y;

import C.C0093p0;
import h1.C0792h;
import p.AbstractC1244d;
import p.InterfaceC1260l;
import s.InterfaceC1426g0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import x.InterfaceC1711l;

/* loaded from: classes.dex */
public final class G extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f16819n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f16820o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f16821p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f16822q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1711l f16823r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f16824s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1260l f16825t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(C0093p0 c0093p0, int i5, C0792h c0792h, float f5, InterfaceC1260l interfaceC1260l, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16821p = c0093p0;
        this.f16822q = i5;
        this.f16823r = c0792h;
        this.f16824s = f5;
        this.f16825t = interfaceC1260l;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        G g5 = new G((C0093p0) this.f16821p, this.f16822q, (C0792h) this.f16823r, this.f16824s, this.f16825t, interfaceC1488d);
        g5.f16820o = obj;
        return g5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((G) create((InterfaceC1426g0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        int i5;
        t3.a aVar = t3.a.f14864n;
        int i6 = this.f16819n;
        if (i6 == 0) {
            e3.d.a0(obj);
            InterfaceC1426g0 interfaceC1426g0 = (InterfaceC1426g0) this.f16820o;
            int i7 = this.f16822q;
            this.f16821p.invoke(interfaceC1426g0, new Integer(i7));
            InterfaceC1711l interfaceC1711l = this.f16823r;
            boolean z4 = i7 > interfaceC1711l.m();
            int i8 = (interfaceC1711l.i() - interfaceC1711l.m()) + 1;
            if (((z4 && i7 > interfaceC1711l.i()) || (!z4 && i7 < interfaceC1711l.m())) && Math.abs(i7 - interfaceC1711l.m()) >= 3) {
                if (z4) {
                    int m2 = i5;
                    interfaceC1711l.d(m2, 0);
                } else {
                    int m22 = i5;
                    interfaceC1711l.d(m22, 0);
                }
            }
            float k5 = interfaceC1711l.k(i7) + this.f16824s;
            C2.l lVar = new C2.l(new Object(), 15, interfaceC1426g0);
            this.f16819n = 1;
            if (AbstractC1244d.e(0.0f, k5, this.f16825t, lVar, this, 4) == aVar) {
                return aVar;
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
