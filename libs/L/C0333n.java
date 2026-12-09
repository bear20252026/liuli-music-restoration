package L;

import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: L.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0333n extends AbstractC1548i implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public int f4806n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f4807o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.f f4808p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0333n(s sVar, t tVar, InterfaceC1488d interfaceC1488d) {
        super(1, interfaceC1488d);
        this.f4807o = tVar;
        this.f4808p = sVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(InterfaceC1488d interfaceC1488d) {
        return new C0333n((s) this.f4808p, this.f4807o, interfaceC1488d);
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        return ((C0333n) create((InterfaceC1488d) obj)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f4806n;
        if (i5 == 0) {
            e3.d.a0(obj);
            t tVar = this.f4807o;
            C0331l c0331l = new C0331l(tVar, 0);
            C0332m c0332m = new C0332m((s) this.f4808p, tVar, null);
            this.f4806n = 1;
            if (androidx.compose.material3.internal.a.a(c0331l, c0332m, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
