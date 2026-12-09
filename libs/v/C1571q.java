package v;

import K.C0272q0;
import java.util.List;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* renamed from: v.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1571q implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final Z.c f15701a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15702b;

    public C1571q(Z.c cVar, boolean z4) {
        this.f15701a = cVar;
        this.f15702b = z4;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [C3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [C3.u, java.lang.Object, java.io.Serializable] */
    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        int j6;
        int i5;
        AbstractC1624S b5;
        boolean isEmpty = list.isEmpty();
        C1315w c1315w = C1315w.f13648n;
        if (isEmpty) {
            return interfaceC1618L.l(T0.a.j(j5), T0.a.i(j5), c1315w, C1567m.f15686q);
        }
        long a5 = this.f15702b ? j5 : T0.a.a(j5, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            InterfaceC1615I interfaceC1615I = (InterfaceC1615I) list.get(0);
            Object h5 = interfaceC1615I.h();
            C1566l c1566l = h5 instanceof C1566l ? (C1566l) h5 : null;
            if (c1566l != null ? c1566l.f15684B : false) {
                j6 = T0.a.j(j5);
                i5 = T0.a.i(j5);
                int j7 = T0.a.j(j5);
                int i6 = T0.a.i(j5);
                if (!(j7 >= 0 && i6 >= 0)) {
                    m4.d.Q("width(" + j7 + ") and height(" + i6 + ") must be >= 0");
                    throw null;
                }
                b5 = interfaceC1615I.b(J2.a.O(j7, j7, i6, i6));
            } else {
                b5 = interfaceC1615I.b(a5);
                j6 = Math.max(T0.a.j(j5), b5.f16034n);
                i5 = Math.max(T0.a.i(j5), b5.f16035o);
            }
            int i7 = j6;
            int i8 = i5;
            return interfaceC1618L.l(i7, i8, c1315w, new C1570p(b5, interfaceC1615I, interfaceC1618L, i7, i8, this));
        }
        AbstractC1624S[] abstractC1624SArr = new AbstractC1624S[list.size()];
        ?? obj = new Object();
        obj.f1299n = T0.a.j(j5);
        ?? obj2 = new Object();
        obj2.f1299n = T0.a.i(j5);
        int size = list.size();
        boolean z4 = false;
        for (int i9 = 0; i9 < size; i9++) {
            InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) list.get(i9);
            Object h6 = interfaceC1615I2.h();
            C1566l c1566l2 = h6 instanceof C1566l ? (C1566l) h6 : null;
            if (c1566l2 != null ? c1566l2.f15684B : false) {
                z4 = true;
            } else {
                AbstractC1624S b6 = interfaceC1615I2.b(a5);
                abstractC1624SArr[i9] = b6;
                obj.f1299n = Math.max(obj.f1299n, b6.f16034n);
                obj2.f1299n = Math.max(obj2.f1299n, b6.f16035o);
            }
        }
        if (z4) {
            int i10 = obj.f1299n;
            int i11 = i10 != Integer.MAX_VALUE ? i10 : 0;
            int i12 = obj2.f1299n;
            long s5 = J2.a.s(i11, i10, i12 != Integer.MAX_VALUE ? i12 : 0, i12);
            int size2 = list.size();
            for (int i13 = 0; i13 < size2; i13++) {
                InterfaceC1615I interfaceC1615I3 = (InterfaceC1615I) list.get(i13);
                Object h7 = interfaceC1615I3.h();
                C1566l c1566l3 = h7 instanceof C1566l ? (C1566l) h7 : null;
                if (c1566l3 != null ? c1566l3.f15684B : false) {
                    abstractC1624SArr[i13] = interfaceC1615I3.b(s5);
                }
            }
        }
        return interfaceC1618L.l(obj.f1299n, obj2.f1299n, c1315w, new C0272q0(abstractC1624SArr, list, interfaceC1618L, obj, obj2, this, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1571q)) {
            return false;
        }
        C1571q c1571q = (C1571q) obj;
        return C3.l.a(this.f15701a, c1571q.f15701a) && this.f15702b == c1571q.f15702b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f15702b) + (this.f15701a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f15701a + ", propagateMinConstraints=" + this.f15702b + ')';
    }
}
