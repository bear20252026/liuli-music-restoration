package s;

import p.AbstractC1244d;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1438m0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14504n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f14505o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ F0 f14506p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f14507q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C3.t f14508r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1438m0(F0 f02, long j5, C3.t tVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14506p = f02;
        this.f14507q = j5;
        this.f14508r = tVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1438m0 c1438m0 = new C1438m0(this.f14506p, this.f14507q, this.f14508r, interfaceC1488d);
        c1438m0.f14505o = obj;
        return c1438m0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1438m0) create((C0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14504n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0 c02 = (C0) this.f14505o;
            F0 f02 = this.f14506p;
            float f5 = f02.f(this.f14507q);
            C2.z zVar = new C2.z(this.f14508r, f02, c02, 3);
            this.f14504n = 1;
            if (AbstractC1244d.e(0.0f, f5, null, zVar, this, 12) == aVar) {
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
