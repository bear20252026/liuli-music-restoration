package K;

import N3.InterfaceC0417w;
import p.C1242c;
import p.InterfaceC1260l;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class P1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3764n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S1 f3765o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f3766p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1(S1 s12, float f5, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3765o = s12;
        this.f3766p = f5;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new P1(this.f3765o, this.f3766p, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((P1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3764n;
        if (i5 == 0) {
            e3.d.a0(obj);
            S1 s12 = this.f3765o;
            C1242c c1242c = s12.f3786E;
            if (c1242c != null) {
                Float f5 = new Float(this.f3766p);
                InterfaceC1260l interfaceC1260l = s12.f3784C ? androidx.compose.material3.a.f8423f : androidx.compose.material3.a.f8424g;
                this.f3764n = 1;
                obj = C1242c.c(c1242c, f5, interfaceC1260l, null, this, 12);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return o3.z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        e3.d.a0(obj);
        return o3.z.f13166a;
    }
}
