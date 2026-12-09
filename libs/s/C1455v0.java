package s;

import N3.InterfaceC0417w;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: s.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1455v0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f14553n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1459x0 f14554o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f14555p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f14556q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1455v0(C1459x0 c1459x0, float f5, float f6, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14554o = c1459x0;
        this.f14555p = f5;
        this.f14556q = f6;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1455v0(this.f14554o, this.f14555p, this.f14556q, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1455v0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f14553n;
        if (i5 == 0) {
            e3.d.a0(obj);
            F0 f02 = this.f14554o.f14569P;
            long r5 = e3.d.r(this.f14555p, this.f14556q);
            this.f14553n = 1;
            if (androidx.compose.foundation.gestures.a.a(f02, r5, this) == aVar) {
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
