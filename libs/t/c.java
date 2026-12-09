package t;

import C3.m;
import C3.t;
import o3.z;

/* loaded from: classes.dex */
public final class c extends m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14751o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ t f14752p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f14753q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(t tVar, B3.c cVar, int i5) {
        super(1);
        this.f14751o = i5;
        this.f14752p = tVar;
        this.f14753q = cVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f14751o) {
            case 0:
                float floatValue = ((Number) obj).floatValue();
                t tVar = this.f14752p;
                float f5 = tVar.f1298n - floatValue;
                tVar.f1298n = f5;
                this.f14753q.invoke(Float.valueOf(f5));
                return z.f13166a;
            default:
                float floatValue2 = ((Number) obj).floatValue();
                t tVar2 = this.f14752p;
                float f6 = tVar2.f1298n - floatValue2;
                tVar2.f1298n = f6;
                this.f14753q.invoke(Float.valueOf(f6));
                return z.f13166a;
        }
    }
}
