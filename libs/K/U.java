package K;

import N3.InterfaceC0417w;
import android.window.BackEvent;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class U extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3812n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1242c f3813o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ BackEvent f3814p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(C1242c c1242c, BackEvent backEvent, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3813o = c1242c;
        this.f3814p = backEvent;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new U(this.f3813o, this.f3814p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3812n;
        if (i5 == 0) {
            e3.d.a0(obj);
            Float f5 = new Float(L.C.f4702a.f(this.f3814p.getProgress()));
            this.f3812n = 1;
            if (this.f3813o.e(f5, this) == aVar) {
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
