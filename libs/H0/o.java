package H0;

import java.util.ArrayList;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class o extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2904o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p f2905p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i5) {
        super(0);
        this.f2904o = i5;
        this.f2905p = pVar;
    }

    @Override // B3.a
    public final Object a() {
        Object obj;
        s sVar;
        Object obj2;
        s sVar2;
        switch (this.f2904o) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f2905p.f2906n;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float c5 = ((r) obj3).f2918a.c();
                    int V4 = AbstractC1307o.V(arrayList);
                    int i5 = 1;
                    if (1 <= V4) {
                        while (true) {
                            Object obj4 = arrayList.get(i5);
                            float c6 = ((r) obj4).f2918a.c();
                            if (Float.compare(c5, c6) < 0) {
                                obj3 = obj4;
                                c5 = c6;
                            }
                            if (i5 != V4) {
                                i5++;
                            }
                        }
                    }
                    obj = obj3;
                }
                r rVar = (r) obj;
                return Float.valueOf((rVar == null || (sVar = rVar.f2918a) == null) ? 0.0f : sVar.c());
            default:
                ArrayList arrayList2 = (ArrayList) this.f2905p.f2906n;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float a5 = ((r) obj5).f2918a.a();
                    int V5 = AbstractC1307o.V(arrayList2);
                    int i6 = 1;
                    if (1 <= V5) {
                        while (true) {
                            Object obj6 = arrayList2.get(i6);
                            float a6 = ((r) obj6).f2918a.a();
                            if (Float.compare(a5, a6) < 0) {
                                obj5 = obj6;
                                a5 = a6;
                            }
                            if (i6 != V5) {
                                i6++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                r rVar2 = (r) obj2;
                return Float.valueOf((rVar2 == null || (sVar2 = rVar2.f2918a) == null) ? 0.0f : sVar2.a());
        }
    }
}
