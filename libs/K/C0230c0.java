package K;

import N3.InterfaceC0417w;
import p.C1242c;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: K.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0230c0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f3876n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1242c f3877o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0230c0(C1242c c1242c, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f3877o = c1242c;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0230c0(this.f3877o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0230c0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f3876n;
        if (i5 == 0) {
            e3.d.a0(obj);
            Float f5 = new Float(0.0f);
            this.f3876n = 1;
            if (C1242c.c(this.f3877o, f5, null, null, this, 14) == aVar) {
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
