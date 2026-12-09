package u;

import N.InterfaceC0341a0;
import Q3.InterfaceC0445f;
import java.util.ArrayList;
import java.util.List;
import o3.z;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class d implements InterfaceC0445f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f14876n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f14877o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f14878p;

    public /* synthetic */ d(ArrayList arrayList, InterfaceC0341a0 interfaceC0341a0, int i5) {
        this.f14876n = i5;
        this.f14877o = arrayList;
        this.f14878p = interfaceC0341a0;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        switch (this.f14876n) {
            case 0:
                k kVar = (k) obj;
                boolean z4 = kVar instanceof C1510b;
                List list = this.f14877o;
                if (z4) {
                    list.add(kVar);
                } else if (kVar instanceof c) {
                    list.remove(((c) kVar).f14875a);
                } else if (kVar instanceof C1509a) {
                    list.remove(((C1509a) kVar).f14874a);
                }
                this.f14878p.setValue(Boolean.valueOf(!list.isEmpty()));
                return z.f13166a;
            case 1:
                k kVar2 = (k) obj;
                boolean z5 = kVar2 instanceof f;
                List list2 = this.f14877o;
                if (z5) {
                    list2.add(kVar2);
                } else if (kVar2 instanceof g) {
                    list2.remove(((g) kVar2).f14882a);
                }
                this.f14878p.setValue(Boolean.valueOf(!list2.isEmpty()));
                return z.f13166a;
            default:
                k kVar3 = (k) obj;
                boolean z6 = kVar3 instanceof n;
                List list3 = this.f14877o;
                if (z6) {
                    list3.add(kVar3);
                } else if (kVar3 instanceof o) {
                    list3.remove(((o) kVar3).f14890a);
                } else if (kVar3 instanceof m) {
                    list3.remove(((m) kVar3).f14888a);
                }
                this.f14878p.setValue(Boolean.valueOf(!list3.isEmpty()));
                return z.f13166a;
        }
    }
}
