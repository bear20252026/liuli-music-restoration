package t;

import C3.m;
import C3.t;
import N.C0357i0;
import o3.z;
import p.C1258k;
import s.A0;
import s.InterfaceC1426g0;

/* loaded from: classes.dex */
public final class i extends m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14775o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f14776p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ t f14777q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1426g0 f14778r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f14779s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(float f5, t tVar, A0 a02, B3.c cVar, int i5) {
        super(1);
        this.f14775o = i5;
        this.f14776p = f5;
        this.f14777q = tVar;
        this.f14778r = a02;
        this.f14779s = cVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f14775o) {
            case 0:
                C1258k c1258k = (C1258k) obj;
                float abs = Math.abs(((Number) c1258k.f13413e.getValue()).floatValue());
                float f5 = this.f14776p;
                float abs2 = Math.abs(f5);
                C0357i0 c0357i0 = c1258k.f13413e;
                B3.c cVar = this.f14779s;
                InterfaceC1426g0 interfaceC1426g0 = this.f14778r;
                t tVar = this.f14777q;
                if (abs >= abs2) {
                    float c5 = k.c(((Number) c0357i0.getValue()).floatValue(), f5);
                    float f6 = c5 - tVar.f1298n;
                    float a5 = ((A0) interfaceC1426g0).a(f6);
                    ((c) cVar).invoke(Float.valueOf(a5));
                    if (Math.abs(f6 - a5) > 0.5f) {
                        c1258k.a();
                    }
                    c1258k.a();
                    tVar.f1298n = c5;
                } else {
                    float floatValue = ((Number) c0357i0.getValue()).floatValue() - tVar.f1298n;
                    float a6 = ((A0) interfaceC1426g0).a(floatValue);
                    ((c) cVar).invoke(Float.valueOf(a6));
                    if (Math.abs(floatValue - a6) > 0.5f) {
                        c1258k.a();
                    }
                    tVar.f1298n = ((Number) c0357i0.getValue()).floatValue();
                }
                return z.f13166a;
            default:
                C1258k c1258k2 = (C1258k) obj;
                float c6 = k.c(((Number) c1258k2.f13413e.getValue()).floatValue(), this.f14776p);
                t tVar2 = this.f14777q;
                float f7 = c6 - tVar2.f1298n;
                float a7 = this.f14778r.a(f7);
                this.f14779s.invoke(Float.valueOf(a7));
                if (Math.abs(f7 - a7) > 0.5f || c6 != ((Number) c1258k2.f13413e.getValue()).floatValue()) {
                    c1258k2.a();
                }
                tVar2.f1298n += a7;
                return z.f13166a;
        }
    }
}
