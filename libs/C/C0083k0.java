package C;

import N3.InterfaceC0417w;
import e4.AbstractC0691c;
import s0.C1465B;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: C.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0083k0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f951n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1465B f952o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f953p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0083k0(C1465B c1465b, InterfaceC0100t0 interfaceC0100t0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f952o = c1465b;
        this.f953p = interfaceC0100t0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0083k0(this.f952o, this.f953p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0083k0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f951n;
        o3.z zVar = o3.z.f13166a;
        if (i5 == 0) {
            e3.d.a0(obj);
            this.f951n = 1;
            Object n5 = AbstractC0691c.n(this.f952o, new C0095q0(this.f953p, null), this);
            if (n5 != aVar) {
                n5 = zVar;
            }
            if (n5 == aVar) {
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
