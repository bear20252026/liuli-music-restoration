package s;

import f0.C0699c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1457w0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14557n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ long f14558o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1459x0 f14559p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1457w0(C1459x0 c1459x0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14559p = c1459x0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1457w0 c1457w0 = new C1457w0(this.f14559p, interfaceC1488d);
        c1457w0.f14558o = ((C0699c) obj).f9515a;
        return c1457w0;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        long j5 = ((C0699c) obj).f9515a;
        C1457w0 c1457w0 = new C1457w0(this.f14559p, (InterfaceC1488d) obj2);
        c1457w0.f14558o = j5;
        return c1457w0.invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14557n;
        if (i5 == 0) {
            e3.d.a0(obj);
            long j5 = this.f14558o;
            F0 f02 = this.f14559p.f14569P;
            this.f14557n = 1;
            obj = androidx.compose.foundation.gestures.a.a(f02, j5, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return obj;
    }
}
