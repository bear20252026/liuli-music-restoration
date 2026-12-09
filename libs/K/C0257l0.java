package K;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0257l0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f4037n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0240f1 f4038o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f4039p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0257l0(C0240f1 c0240f1, float f5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f4038o = c0240f1;
        this.f4039p = f5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0257l0(this.f4038o, this.f4039p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0257l0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        Object b5;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4037n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f4037n = 1;
            L.t tVar = this.f4038o.f3936c;
            Object value = tVar.f4831g.getValue();
            float g5 = tVar.g();
            float f5 = this.f4039p;
            Object c5 = tVar.c(g5, f5, value);
            if (!((Boolean) tVar.f4828d.invoke(c5)).booleanValue() ? (b5 = androidx.compose.material3.internal.a.b(tVar, value, f5, this)) != aVar : (b5 = androidx.compose.material3.internal.a.b(tVar, c5, f5, this)) != aVar) {
                b5 = zVar;
            }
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
