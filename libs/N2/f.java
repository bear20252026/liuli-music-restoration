package N2;

import N3.InterfaceC0417w;
import java.io.IOException;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class f extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f5994n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f5994n = gVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new f(this.f5994n, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, r4.F] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        e3.d.a0(obj);
        g gVar = this.f5994n;
        synchronized (gVar) {
            if (!gVar.f6010y || gVar.f6011z) {
                return z.f13166a;
            }
            try {
                gVar.B();
            } catch (IOException unused) {
                gVar.f5996A = true;
            }
            try {
                if (gVar.f6007v >= 2000) {
                    gVar.F();
                }
            } catch (IOException unused2) {
                gVar.f5997B = true;
                gVar.f6008w = e3.f.m(new Object());
            }
            return z.f13166a;
        }
    }
}
