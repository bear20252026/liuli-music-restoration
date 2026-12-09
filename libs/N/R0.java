package N;

import N3.AbstractC0419y;
import Q3.InterfaceC0444e;
import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class R0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f5571n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f5572o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1493i f5573p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0444e f5574q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(InterfaceC1493i interfaceC1493i, InterfaceC0444e interfaceC0444e, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5573p = interfaceC1493i;
        this.f5574q = interfaceC0444e;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        R0 r02 = new R0(this.f5573p, this.f5574q, interfaceC1488d);
        r02.f5572o = obj;
        return r02;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((R0) create((C0369o0) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f5571n;
        if (i5 == 0) {
            e3.d.a0(obj);
            C0369o0 c0369o0 = (C0369o0) this.f5572o;
            C1494j c1494j = C1494j.f14697n;
            InterfaceC1493i interfaceC1493i = this.f5573p;
            boolean a5 = C3.l.a(interfaceC1493i, c1494j);
            InterfaceC0444e interfaceC0444e = this.f5574q;
            if (a5) {
                P0 p02 = new P0(c0369o0, 0);
                this.f5571n = 1;
                if (interfaceC0444e.a(p02, this) == aVar) {
                    return aVar;
                }
            } else {
                Q0 q02 = new Q0(interfaceC0444e, c0369o0, null);
                this.f5571n = 2;
                if (AbstractC0419y.B(interfaceC1493i, q02, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i5 != 1 && i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        return o3.z.f13166a;
    }
}
