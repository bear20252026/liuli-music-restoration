package K;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0266o0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4080n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f4081o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0266o0(C0240f1 c0240f1, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4081o = c0240f1;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0266o0(this.f4081o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0266o0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4080n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f4080n = 1;
            EnumC0243g1 enumC0243g1 = EnumC0243g1.f3943o;
            L.t tVar = this.f4081o.f3936c;
            Object b5 = androidx.compose.material3.internal.a.b(tVar, enumC0243g1, tVar.f4835k.j(), this);
            if (b5 != aVar) {
                b5 = zVar;
            }
            if (b5 == aVar) {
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
