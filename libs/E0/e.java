package E0;

import F0.p;
import f0.C0699c;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class e extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public boolean f1881n;

    /* renamed from: o, reason: collision with root package name */
    public int f1882o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ float f1883p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ f f1884q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f1884q = fVar;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        e eVar = new e(this.f1884q, interfaceC1488d);
        eVar.f1883p = ((Number) obj).floatValue();
        return eVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create(Float.valueOf(((Number) obj).floatValue()), (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        boolean z4;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f1882o;
        if (i5 == 0) {
            e3.d.a0(obj);
            float f5 = this.f1883p;
            f fVar = this.f1884q;
            B3.e eVar = (B3.e) m4.l.x(fVar.f1885a.f2163d, F0.h.f2131e);
            if (eVar == null) {
                e3.d.Z("Required value was null.");
                throw null;
            }
            boolean z5 = ((F0.g) fVar.f1885a.f2163d.d(p.f2204p)).f2125c;
            if (z5) {
                f5 = -f5;
            }
            C0699c c0699c = new C0699c(e3.d.r(0.0f, f5));
            this.f1881n = z5;
            this.f1882o = 1;
            obj = eVar.invoke(c0699c, this);
            if (obj == aVar) {
                return aVar;
            }
            z4 = z5;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = this.f1881n;
            e3.d.a0(obj);
        }
        float e5 = C0699c.e(((C0699c) obj).f9515a);
        if (z4) {
            e5 = -e5;
        }
        return new Float(e5);
    }
}
