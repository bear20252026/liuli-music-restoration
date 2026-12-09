package E0;

import N3.InterfaceC0417w;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class a extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f1861n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ f f1862o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Runnable f1863p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f fVar, Runnable runnable, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1862o = fVar;
        this.f1863p = runnable;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new a(this.f1862o, this.f1863p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1861n;
        z zVar = z.f13166a;
        f fVar = this.f1862o;
        if (i5 == 0) {
            e3.d.a0(obj);
            i iVar = fVar.f1889e;
            this.f1861n = 1;
            Object b5 = iVar.b(0.0f - iVar.f1896b, this);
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
        k kVar = fVar.f1887c;
        kVar.f1898a.setValue(Boolean.FALSE);
        this.f1863p.run();
        return zVar;
    }
}
