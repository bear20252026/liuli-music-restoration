package e;

import B2.C0042f;
import C3.s;
import K.w1;
import N3.InterfaceC0417w;
import Q3.C0441b;
import Q3.C0451l;
import d.t;
import o3.z;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: e.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0655h extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public s f9186n;

    /* renamed from: o, reason: collision with root package name */
    public int f9187o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ t f9188p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f9189q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0042f f9190r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0655h(t tVar, B3.e eVar, C0042f c0042f, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f9188p = tVar;
        this.f9189q = eVar;
        this.f9190r = c0042f;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C0655h(this.f9188p, this.f9189q, this.f9190r, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0655h) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, C3.s] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        s sVar;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f9187o;
        boolean z4 = true;
        if (i5 == 0) {
            e3.d.a0(obj);
            if (this.f9188p.f9126a) {
                ?? obj2 = new Object();
                C0451l c0451l = new C0451l(new C0441b((P3.g) this.f9190r.f582p, z4), new w1(obj2, null, 1));
                this.f9186n = obj2;
                this.f9187o = 1;
                if (this.f9189q.invoke(c0451l, this) == aVar) {
                    return aVar;
                }
                sVar = obj2;
            }
            return z.f13166a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        sVar = this.f9186n;
        e3.d.a0(obj);
        if (!sVar.f1297n) {
            throw new IllegalStateException("You must collect the progress flow".toString());
        }
        return z.f13166a;
    }
}
