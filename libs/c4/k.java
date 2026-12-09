package c4;

import e0.C0659b;
import f0.C0700d;
import z0.C1842s;

/* loaded from: classes.dex */
public final /* synthetic */ class k extends C3.j implements B3.e {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f8947v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i5, Object obj, Class cls, String str, String str2, int i6, int i7) {
        super(i5, i6, cls, obj, str, str2);
        this.f8947v = i7;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f8947v) {
            case 0:
                Y3.g gVar = (Y3.g) obj;
                int intValue = ((Number) obj2).intValue();
                C3.l.f(gVar, "p0");
                l lVar = (l) this.f1282o;
                lVar.getClass();
                boolean z4 = !gVar.l(intValue) && gVar.k(intValue).i();
                lVar.f8949b = z4;
                return Boolean.valueOf(z4);
            default:
                return Boolean.valueOf(C1842s.e((C1842s) this.f1282o, (C0659b) obj, (C0700d) obj2));
        }
    }
}
