package K;

import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1307o;
import v.AbstractC1564j;
import v.C1556b;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1618L;

/* renamed from: K.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0238f extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f3914o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1618L f3915p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f3916q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f3917r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ List f3918s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0238f(ArrayList arrayList, InterfaceC1618L interfaceC1618L, float f5, int i5, ArrayList arrayList2) {
        super(1);
        this.f3914o = arrayList;
        this.f3915p = interfaceC1618L;
        this.f3916q = f5;
        this.f3917r = i5;
        this.f3918s = arrayList2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        InterfaceC1618L interfaceC1618L;
        AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
        List list = this.f3914o;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            List list2 = (List) list.get(i5);
            int size2 = list2.size();
            int[] iArr = new int[size2];
            int i6 = 0;
            while (true) {
                interfaceC1618L = this.f3915p;
                if (i6 >= size2) {
                    break;
                }
                iArr[i6] = ((AbstractC1624S) list2.get(i6)).f16034n + (i6 < AbstractC1307o.V(list2) ? interfaceC1618L.Q(this.f3916q) : 0);
                i6++;
            }
            C1556b c1556b = AbstractC1564j.f15675b;
            int[] iArr2 = new int[size2];
            for (int i7 = 0; i7 < size2; i7++) {
                iArr2[i7] = 0;
            }
            c1556b.b(interfaceC1618L, this.f3917r, iArr, interfaceC1618L.getLayoutDirection(), iArr2);
            int size3 = list2.size();
            for (int i8 = 0; i8 < size3; i8++) {
                AbstractC1623Q.d(abstractC1623Q, (AbstractC1624S) list2.get(i8), iArr2[i8], ((Number) this.f3918s.get(i5)).intValue());
            }
        }
        return o3.z.f13166a;
    }
}
