package x;

import java.util.Comparator;
import p3.AbstractC1291E;

/* renamed from: x.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1721v implements Comparator {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f16637n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1680A f16638o;

    public /* synthetic */ C1721v(InterfaceC1680A interfaceC1680A, int i5) {
        this.f16637n = i5;
        this.f16638o = interfaceC1680A;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f16637n) {
            case 0:
                Object obj3 = ((w.q) obj).f15944j;
                InterfaceC1680A interfaceC1680A = this.f16638o;
                return AbstractC1291E.k(Integer.valueOf(interfaceC1680A.c(obj3)), Integer.valueOf(interfaceC1680A.c(((w.q) obj2).f15944j)));
            case 1:
                Object obj4 = ((w.q) obj).f15944j;
                InterfaceC1680A interfaceC1680A2 = this.f16638o;
                return AbstractC1291E.k(Integer.valueOf(interfaceC1680A2.c(obj4)), Integer.valueOf(interfaceC1680A2.c(((w.q) obj2).f15944j)));
            case 2:
                Object obj5 = ((w.q) obj2).f15944j;
                InterfaceC1680A interfaceC1680A3 = this.f16638o;
                return AbstractC1291E.k(Integer.valueOf(interfaceC1680A3.c(obj5)), Integer.valueOf(interfaceC1680A3.c(((w.q) obj).f15944j)));
            default:
                Object obj6 = ((w.q) obj2).f15944j;
                InterfaceC1680A interfaceC1680A4 = this.f16638o;
                return AbstractC1291E.k(Integer.valueOf(interfaceC1680A4.c(obj6)), Integer.valueOf(interfaceC1680A4.c(((w.q) obj).f15944j)));
        }
    }
}
