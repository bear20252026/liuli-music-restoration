package I0;

import N.O;
import c3.AbstractC0572A;
import c3.C0621y;
import c3.d0;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import u1.C1530q;
import v.AbstractC1557c;
import v2.C1584c;
import v2.C1585d;
import y0.D;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements Comparator {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3056n;

    public /* synthetic */ o(int i5) {
        this.f3056n = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3056n) {
            case 0:
                o3.j jVar = (o3.j) obj;
                o3.j jVar2 = (o3.j) obj2;
                return (((Number) jVar.f13146o).intValue() - ((Number) jVar.f13145n).intValue()) - (((Number) jVar2.f13146o).intValue() - ((Number) jVar2.f13145n).intValue());
            case 1:
                return ((C1530q) obj2).f15473i - ((C1530q) obj).f15473i;
            case 2:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 3:
                return Integer.compare(((M1.f) ((List) obj).get(0)).f5313s, ((M1.f) ((List) obj2).get(0)).f5313s);
            case 4:
                return ((M1.e) Collections.max((List) obj)).compareTo((M1.e) Collections.max((List) obj2));
            case AbstractC1557c.f15657f /* 5 */:
                List list = (List) obj;
                List list2 = (List) obj2;
                return C0621y.f(M1.o.c((M1.o) Collections.max(list, new o(7)), (M1.o) Collections.max(list2, new o(7)))).a(list.size(), list2.size()).b((M1.o) Collections.max(list, new o(8)), (M1.o) Collections.max(list2, new o(8)), new o(8)).e();
            case AbstractC1557c.f15655d /* 6 */:
                return ((M1.l) ((List) obj).get(0)).compareTo((M1.l) ((List) obj2).get(0));
            case 7:
                return M1.o.c((M1.o) obj, (M1.o) obj2);
            case 8:
                M1.o oVar = (M1.o) obj;
                M1.o oVar2 = (M1.o) obj2;
                d0 a5 = (oVar.f5385r && oVar.f5388u) ? M1.p.f5394j : M1.p.f5394j.a();
                AbstractC0572A abstractC0572A = AbstractC0572A.f8790a;
                boolean z4 = oVar.f5386s.f15370y;
                int i5 = oVar.f5390w;
                if (z4) {
                    abstractC0572A = abstractC0572A.b(Integer.valueOf(i5), Integer.valueOf(oVar2.f5390w), M1.p.f5394j.a());
                }
                return abstractC0572A.b(Integer.valueOf(oVar.f5391x), Integer.valueOf(oVar2.f5391x), a5).b(Integer.valueOf(i5), Integer.valueOf(oVar2.f5390w), a5).e();
            case AbstractC1557c.f15654c /* 9 */:
                return C3.l.g(((O) obj).f5554b, ((O) obj2).f5554b);
            case AbstractC1557c.f15656e /* 10 */:
                return ((N1.o) obj).f5960a - ((N1.o) obj2).f5960a;
            case 11:
                return Float.compare(((N1.o) obj).f5962c, ((N1.o) obj2).f5962c);
            case 12:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i6 = 0; i6 < bArr.length; i6++) {
                    byte b5 = bArr[i6];
                    byte b6 = bArr2[i6];
                    if (b5 != b6) {
                        return b5 - b6;
                    }
                }
                return 0;
            case 13:
                return Integer.compare(((o2.d) obj2).f13082b, ((o2.d) obj).f13082b);
            case 14:
                return Integer.compare(((C1585d) obj).f15802a.f15805b, ((C1585d) obj2).f15802a.f15805b);
            case 15:
                return Long.compare(((C1584c) obj).f15799b, ((C1584c) obj2).f15799b);
            case 16:
                D d5 = (D) obj;
                D d6 = (D) obj2;
                float f5 = d5.f16955J.f17054r.f17020L;
                float f6 = d6.f16955J.f17054r.f17020L;
                return f5 == f6 ? C3.l.g(d5.t(), d6.t()) : Float.compare(f5, f6);
            default:
                F0.m mVar = (F0.m) obj2;
                F0.i iVar = ((F0.m) obj).f2163d;
                F0.t tVar = F0.p.f2202n;
                Object obj3 = iVar.f2153n.get(tVar);
                if (obj3 == null) {
                    obj3 = Float.valueOf(0.0f);
                }
                float floatValue = ((Number) obj3).floatValue();
                Object obj4 = mVar.f2163d.f2153n.get(tVar);
                if (obj4 == null) {
                    obj4 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(floatValue, ((Number) obj4).floatValue())).intValue();
        }
    }
}
