package K;

import Q3.InterfaceC0445f;
import s3.InterfaceC1488d;
import u.C1509a;
import u.C1510b;

/* renamed from: K.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0271q implements InterfaceC0445f {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4100n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ X.s f4101o;

    public /* synthetic */ C0271q(X.s sVar, int i5) {
        this.f4100n = i5;
        this.f4101o = sVar;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        switch (this.f4100n) {
            case 0:
                u.k kVar = (u.k) obj;
                boolean z4 = kVar instanceof u.i;
                X.s sVar = this.f4101o;
                if (z4) {
                    sVar.add(kVar);
                } else if (kVar instanceof u.j) {
                    sVar.remove(((u.j) kVar).f14886a);
                } else if (kVar instanceof u.f) {
                    sVar.add(kVar);
                } else if (kVar instanceof u.g) {
                    sVar.remove(((u.g) kVar).f14882a);
                } else if (kVar instanceof u.n) {
                    sVar.add(kVar);
                } else if (kVar instanceof u.o) {
                    sVar.remove(((u.o) kVar).f14890a);
                } else if (kVar instanceof u.m) {
                    sVar.remove(((u.m) kVar).f14888a);
                }
                return o3.z.f13166a;
            default:
                u.k kVar2 = (u.k) obj;
                boolean z5 = kVar2 instanceof u.n;
                X.s sVar2 = this.f4101o;
                if (z5) {
                    sVar2.add(kVar2);
                } else if (kVar2 instanceof u.o) {
                    sVar2.remove(((u.o) kVar2).f14890a);
                } else if (kVar2 instanceof u.m) {
                    sVar2.remove(((u.m) kVar2).f14888a);
                } else if (kVar2 instanceof C1510b) {
                    sVar2.add(kVar2);
                } else if (kVar2 instanceof u.c) {
                    sVar2.remove(((u.c) kVar2).f14875a);
                } else if (kVar2 instanceof C1509a) {
                    sVar2.remove(((C1509a) kVar2).f14874a);
                }
                return o3.z.f13166a;
        }
    }
}
