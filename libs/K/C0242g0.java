package K;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0242g0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3940n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f3941o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0242g0(C0240f1 c0240f1, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3941o = c0240f1;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0242g0(this.f3941o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0242g0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3940n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f3940n = 1;
            C0240f1 c0240f1 = this.f3941o;
            L.B d5 = c0240f1.f3936c.d();
            EnumC0243g1 enumC0243g1 = EnumC0243g1.f3944p;
            if (!d5.f4701a.containsKey(enumC0243g1)) {
                enumC0243g1 = EnumC0243g1.f3943o;
            }
            Object a5 = C0240f1.a(c0240f1, enumC0243g1, this);
            if (a5 != aVar) {
                a5 = zVar;
            }
            if (a5 == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return zVar;
    }
}
