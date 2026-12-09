package s;

import f0.C0699c;
import s0.AbstractC1480o;

/* renamed from: s.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1399D extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14233o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f14234p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1399D(B3.e eVar, int i5) {
        super(1);
        this.f14233o = i5;
        this.f14234p = eVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f14233o) {
            case 0:
                s0.q qVar = (s0.q) obj;
                this.f14234p.invoke(qVar, Float.valueOf(C0699c.d(AbstractC1480o.h(qVar, false))));
                qVar.a();
                return o3.z.f13166a;
            default:
                this.f14234p.invoke((g0.r) obj, null);
                return o3.z.f13166a;
        }
    }
}
