package v;

import java.io.Serializable;
import java.util.List;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;

/* loaded from: classes.dex */
public final class Q implements InterfaceC1616J, N {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1560f f15608a;

    /* renamed from: b, reason: collision with root package name */
    public final Z.f f15609b;

    public Q(InterfaceC1560f interfaceC1560f, Z.f fVar) {
        this.f15608a = interfaceC1560f;
        this.f15609b = fVar;
    }

    @Override // w0.InterfaceC1616J
    public final int a(InterfaceC1647q interfaceC1647q, List list, int i5) {
        int Q4 = interfaceC1647q.Q(this.f15608a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * Q4, i5);
        int size = list.size();
        int i6 = 0;
        float f5 = 0.0f;
        for (int i7 = 0; i7 < size; i7++) {
            InterfaceC1615I interfaceC1615I = (InterfaceC1615I) list.get(i7);
            float d5 = AbstractC1557c.d(AbstractC1557c.c(interfaceC1615I));
            if (d5 == 0.0f) {
                int min2 = Math.min(interfaceC1615I.e0(Integer.MAX_VALUE), i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i5 - min);
                min += min2;
                i6 = Math.max(i6, interfaceC1615I.c(min2));
            } else if (d5 > 0.0f) {
                f5 += d5;
            }
        }
        int round = f5 == 0.0f ? 0 : i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i5 - min, 0) / f5);
        int size2 = list.size();
        for (int i8 = 0; i8 < size2; i8++) {
            InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) list.get(i8);
            float d6 = AbstractC1557c.d(AbstractC1557c.c(interfaceC1615I2));
            if (d6 > 0.0f) {
                i6 = Math.max(i6, interfaceC1615I2.c(round != Integer.MAX_VALUE ? Math.round(round * d6) : Integer.MAX_VALUE));
            }
        }
        return i6;
    }

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        return AbstractC1557c.e(this, T0.a.j(j5), T0.a.i(j5), T0.a.h(j5), T0.a.g(j5), interfaceC1618L.Q(this.f15608a.a()), interfaceC1618L, list, new AbstractC1624S[list.size()], list.size());
    }

    @Override // v.N
    public final void c(int i5, int[] iArr, int[] iArr2, InterfaceC1618L interfaceC1618L) {
        this.f15608a.b(interfaceC1618L, i5, iArr, interfaceC1618L.getLayoutDirection(), iArr2);
    }

    @Override // w0.InterfaceC1616J
    public final int d(InterfaceC1647q interfaceC1647q, List list, int i5) {
        int Q4 = interfaceC1647q.Q(this.f15608a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i6 = 0;
        int i7 = 0;
        float f5 = 0.0f;
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC1615I interfaceC1615I = (InterfaceC1615I) list.get(i8);
            float d5 = AbstractC1557c.d(AbstractC1557c.c(interfaceC1615I));
            int e02 = interfaceC1615I.e0(i5);
            if (d5 == 0.0f) {
                i7 += e02;
            } else if (d5 > 0.0f) {
                f5 += d5;
                i6 = Math.max(i6, Math.round(e02 / d5));
            }
        }
        return ((list.size() - 1) * Q4) + Math.round(i6 * f5) + i7;
    }

    @Override // v.N
    public final long e(int i5, int i6, int i7, boolean z4) {
        if (!z4) {
            return J2.a.s(i5, i6, 0, i7);
        }
        int min = Math.min(i5, 262142);
        int min2 = i6 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i6, 262142);
        int A4 = J2.a.A(min2 == Integer.MAX_VALUE ? min : min2);
        return J2.a.s(min, min2, Math.min(A4, 0), i7 != Integer.MAX_VALUE ? Math.min(A4, i7) : Integer.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q5 = (Q) obj;
        return C3.l.a(this.f15608a, q5.f15608a) && C3.l.a(this.f15609b, q5.f15609b);
    }

    @Override // v.N
    public final int f(AbstractC1624S abstractC1624S) {
        return abstractC1624S.f16035o;
    }

    @Override // w0.InterfaceC1616J
    public final int g(InterfaceC1647q interfaceC1647q, List list, int i5) {
        int Q4 = interfaceC1647q.Q(this.f15608a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i6 = 0;
        int i7 = 0;
        float f5 = 0.0f;
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC1615I interfaceC1615I = (InterfaceC1615I) list.get(i8);
            float d5 = AbstractC1557c.d(AbstractC1557c.c(interfaceC1615I));
            int a02 = interfaceC1615I.a0(i5);
            if (d5 == 0.0f) {
                i7 += a02;
            } else if (d5 > 0.0f) {
                f5 += d5;
                i6 = Math.max(i6, Math.round(a02 / d5));
            }
        }
        return ((list.size() - 1) * Q4) + Math.round(i6 * f5) + i7;
    }

    @Override // w0.InterfaceC1616J
    public final int h(InterfaceC1647q interfaceC1647q, List list, int i5) {
        int Q4 = interfaceC1647q.Q(this.f15608a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * Q4, i5);
        int size = list.size();
        int i6 = 0;
        float f5 = 0.0f;
        for (int i7 = 0; i7 < size; i7++) {
            InterfaceC1615I interfaceC1615I = (InterfaceC1615I) list.get(i7);
            float d5 = AbstractC1557c.d(AbstractC1557c.c(interfaceC1615I));
            if (d5 == 0.0f) {
                int min2 = Math.min(interfaceC1615I.e0(Integer.MAX_VALUE), i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i5 - min);
                min += min2;
                i6 = Math.max(i6, interfaceC1615I.g0(min2));
            } else if (d5 > 0.0f) {
                f5 += d5;
            }
        }
        int round = f5 == 0.0f ? 0 : i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i5 - min, 0) / f5);
        int size2 = list.size();
        for (int i8 = 0; i8 < size2; i8++) {
            InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) list.get(i8);
            float d6 = AbstractC1557c.d(AbstractC1557c.c(interfaceC1615I2));
            if (d6 > 0.0f) {
                i6 = Math.max(i6, interfaceC1615I2.g0(round != Integer.MAX_VALUE ? Math.round(round * d6) : Integer.MAX_VALUE));
            }
        }
        return i6;
    }

    public final int hashCode() {
        return this.f15609b.hashCode() + (this.f15608a.hashCode() * 31);
    }

    @Override // v.N
    public final int i(AbstractC1624S abstractC1624S) {
        return abstractC1624S.f16034n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v.N
    public final InterfaceC1617K j(AbstractC1624S[] abstractC1624SArr, InterfaceC1618L interfaceC1618L, int[] iArr, int i5, int i6) {
        return interfaceC1618L.l(i5, i6, C1315w.f13648n, new C.Y((Object) abstractC1624SArr, (Object) this, i6, (Serializable) iArr, 5));
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f15608a + ", verticalAlignment=" + this.f15609b + ')';
    }
}
