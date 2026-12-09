package q;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class j0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f13809n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ N3.Y f13810o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ m0 f13811p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(N3.Y y2, m0 m0Var, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f13810o = y2;
        this.f13811p = m0Var;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new j0(this.f13810o, this.f13811p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((j0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object B4;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f13809n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            N3.Y y2 = this.f13810o;
            if (y2 != null) {
                this.f13809n = 1;
                if (y2.Q(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i5 != 1) {
                if (i5 == 2) {
                    e3.d.a0(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        this.f13809n = 2;
        m0 m0Var = this.f13811p;
        if (m0Var.f13832A <= 0 || (B4 = AbstractC0419y.B(C1322F.f13684n, new l0(m0Var, null), this)) != aVar) {
            B4 = zVar;
        }
        return B4 == aVar ? aVar : zVar;
    }
}
