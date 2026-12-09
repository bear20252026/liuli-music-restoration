package y;

import K1.C0307m;
import N.C0349e0;
import N.C0351f0;
import s.InterfaceC1426g0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import x.C1682C;

/* loaded from: classes.dex */
public final class C extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f16783n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D f16784o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f16785p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f16786q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C1739d c1739d, float f5, int i5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f16784o = c1739d;
        this.f16785p = f5;
        this.f16786q = i5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C((C1739d) this.f16784o, this.f16785p, this.f16786q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((InterfaceC1426g0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f16783n;
        o3.z zVar = o3.z.f13166a;
        D d5 = this.f16784o;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f16783n = 1;
            Object j5 = d5.f16814v.j(this);
            if (j5 != aVar) {
                j5 = zVar;
            }
            if (j5 == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        float f5 = this.f16785p;
        double d6 = f5;
        if (-0.5d > d6 || d6 > 0.5d) {
            throw new IllegalArgumentException(("pageOffsetFraction " + f5 + " is not within the range -0.5 to 0.5").toString());
        }
        int i6 = d5.i(this.f16786q);
        C0307m c0307m = d5.f16795c;
        ((C0351f0) c0307m.f4578c).k(i6);
        ((C1682C) c0307m.f4581f).a(i6);
        ((C0349e0) c0307m.f4579d).k(f5);
        c0307m.f4580e = null;
        y0.D d7 = (y0.D) d5.f16815w.getValue();
        if (d7 != null) {
            d7.k();
        }
        return zVar;
    }
}
