package Q3;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class M extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f6790n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f6791o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Q f6792p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(R3.D d5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f6792p = d5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        M m2 = new M((R3.D) this.f6792p, interfaceC1488d);
        m2.f6791o = obj;
        return m2;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((M) create((InterfaceC0445f) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f6790n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C2.u uVar = new C2.u(new Object(), 6, (InterfaceC0445f) this.f6791o);
            this.f6790n = 1;
            if (this.f6792p.a(uVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        throw new RuntimeException();
    }
}
