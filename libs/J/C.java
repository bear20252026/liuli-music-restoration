package J;

import N3.InterfaceC0417w;
import p.A0;
import p.C1242c;
import p.InterfaceC1260l;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class C extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3245n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ E f3246o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f3247p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1260l f3248q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(E e5, float f5, A0 a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3246o = e5;
        this.f3247p = f5;
        this.f3248q = a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C(this.f3246o, this.f3247p, (A0) this.f3248q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3245n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1242c c1242c = (C1242c) this.f3246o.f3254c;
            Float f5 = new Float(this.f3247p);
            this.f3245n = 1;
            if (C1242c.c(c1242c, f5, this.f3248q, null, this, 12) == aVar) {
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
