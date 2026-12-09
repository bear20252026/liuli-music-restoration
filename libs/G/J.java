package G;

import java.util.List;
import p3.AbstractC1307o;
import v.AbstractC1557c;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* loaded from: classes.dex */
public final class J extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2534o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f2535p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(int i5, List list) {
        super(1);
        this.f2534o = i5;
        this.f2535p = list;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f2534o) {
            case 0:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                List list = this.f2535p;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    AbstractC1623Q.d(abstractC1623Q, (AbstractC1624S) list.get(i5), 0, 0);
                }
                return o3.z.f13166a;
            case 1:
                AbstractC1623Q abstractC1623Q2 = (AbstractC1623Q) obj;
                List list2 = this.f2535p;
                int size2 = list2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    AbstractC1623Q.f(abstractC1623Q2, (AbstractC1624S) list2.get(i6), 0, 0);
                }
                return o3.z.f13166a;
            case 2:
                AbstractC1623Q abstractC1623Q3 = (AbstractC1623Q) obj;
                List list3 = this.f2535p;
                int V4 = AbstractC1307o.V(list3);
                if (V4 >= 0) {
                    int i7 = 0;
                    while (true) {
                        AbstractC1623Q.f(abstractC1623Q3, (AbstractC1624S) list3.get(i7), 0, 0);
                        if (i7 != V4) {
                            i7++;
                        }
                    }
                }
                return o3.z.f13166a;
            case 3:
                List list4 = this.f2535p;
                int size3 = list4.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    ((B3.c) list4.get(i8)).invoke(obj);
                }
                return o3.z.f13166a;
            case 4:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case AbstractC1557c.f15657f /* 5 */:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case AbstractC1557c.f15655d /* 6 */:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 7:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 8:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case AbstractC1557c.f15654c /* 9 */:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case AbstractC1557c.f15656e /* 10 */:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 11:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 12:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 13:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 14:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 15:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 16:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 17:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 18:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 19:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 20:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 21:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 22:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 23:
                this.f2535p.get(((Number) obj).intValue());
                return null;
            case 24:
                AbstractC1623Q abstractC1623Q4 = (AbstractC1623Q) obj;
                List list5 = this.f2535p;
                int size4 = list5.size();
                for (int i9 = 0; i9 < size4; i9++) {
                    AbstractC1623Q.d(abstractC1623Q4, (AbstractC1624S) list5.get(i9), 0, 0);
                }
                return o3.z.f13166a;
            default:
                AbstractC1623Q abstractC1623Q5 = (AbstractC1623Q) obj;
                List list6 = this.f2535p;
                int size5 = list6.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    AbstractC1623Q.g(abstractC1623Q5, (AbstractC1624S) list6.get(i10), 0, 0);
                }
                return o3.z.f13166a;
        }
    }
}
