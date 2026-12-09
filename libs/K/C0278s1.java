package K;

import N.C0349e0;
import f0.C0699c;

/* renamed from: K.s1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0278s1 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4165o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D1 f4166p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0278s1(D1 d12, int i5) {
        super(1);
        this.f4165o = i5;
        this.f4166p = d12;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        int i5;
        switch (this.f4165o) {
            case 0:
                this.f4166p.f3502w.k((int) (((T0.j) obj).f7204a >> 32));
                return o3.z.f13166a;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                D1 d12 = this.f4166p;
                H3.a aVar = d12.f3495p;
                float p4 = m4.d.p(floatValue, aVar.f3022a, aVar.f3023b);
                boolean z4 = true;
                int i6 = d12.f3493n;
                if (i6 > 0 && (i5 = i6 + 1) >= 0) {
                    float f5 = p4;
                    float f6 = f5;
                    int i7 = 0;
                    while (true) {
                        float Z4 = E3.a.Z(aVar.f3022a, aVar.f3023b, i7 / i5);
                        float f7 = Z4 - p4;
                        if (Math.abs(f7) <= f5) {
                            f5 = Math.abs(f7);
                            f6 = Z4;
                        }
                        if (i7 != i5) {
                            i7++;
                        } else {
                            p4 = f6;
                        }
                    }
                }
                C0349e0 c0349e0 = d12.f3496q;
                if (p4 == c0349e0.j()) {
                    z4 = false;
                } else {
                    if (p4 != c0349e0.j()) {
                        B3.c cVar = d12.f3497r;
                        if (cVar != null) {
                            cVar.invoke(Float.valueOf(p4));
                        } else {
                            d12.d(p4);
                        }
                    }
                    B3.a aVar2 = d12.f3494o;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                }
                return Boolean.valueOf(z4);
            default:
                long j5 = ((C0699c) obj).f9515a;
                D1 d13 = this.f4166p;
                d13.b(0.0f);
                d13.f3504y.a();
                return o3.z.f13166a;
        }
    }
}
