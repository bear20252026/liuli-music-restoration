package F0;

import o3.z;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class k extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2157o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f2158p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(String str, int i5) {
        super(1);
        this.f2157o = i5;
        this.f2158p = str;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        z zVar = z.f13166a;
        String str = this.f2158p;
        switch (this.f2157o) {
            case 0:
                s.d((i) obj, str);
                return zVar;
            case 1:
                I3.d[] dVarArr = s.f2218a;
                t tVar = p.f2192d;
                I3.d dVar = s.f2218a[2];
                tVar.a((i) obj, str);
                return zVar;
            case 2:
                s.d((i) obj, str);
                return zVar;
            case 3:
                i iVar = (i) obj;
                s.d(iVar, str);
                s.f(iVar, 5);
                return zVar;
            case 4:
                i iVar2 = (i) obj;
                I3.d[] dVarArr2 = s.f2218a;
                t tVar2 = p.f2192d;
                I3.d[] dVarArr3 = s.f2218a;
                I3.d dVar2 = dVarArr3[2];
                tVar2.a(iVar2, str);
                t tVar3 = p.f2202n;
                I3.d dVar3 = dVarArr3[9];
                tVar3.a(iVar2, Float.valueOf(0.0f));
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                I3.d[] dVarArr4 = s.f2218a;
                ((i) obj).e(p.f2185D, str);
                return zVar;
            default:
                i iVar3 = (i) obj;
                s.d(iVar3, str);
                s.f(iVar3, 5);
                return zVar;
        }
    }
}
