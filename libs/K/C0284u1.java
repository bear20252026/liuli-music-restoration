package K;

import java.util.List;
import java.util.NoSuchElementException;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* renamed from: K.u1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0284u1 implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D1 f4193a;

    public C0284u1(D1 d12) {
        this.f4193a = d12;
    }

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            InterfaceC1615I interfaceC1615I = (InterfaceC1615I) list.get(i5);
            if (androidx.compose.ui.layout.a.a(interfaceC1615I) == EnumC0249i1.f4001n) {
                AbstractC1624S b5 = interfaceC1615I.b(j5);
                int size2 = list.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) list.get(i6);
                    if (androidx.compose.ui.layout.a.a(interfaceC1615I2) == EnumC0249i1.f4002o) {
                        AbstractC1624S b6 = interfaceC1615I2.b(T0.a.a(J2.a.l0(-b5.f16034n, 0, 2, j5), 0, 0, 0, 0, 11));
                        int i7 = b5.f16034n + b6.f16034n;
                        int max = Math.max(b6.f16035o, b5.f16035o);
                        float f5 = b6.f16035o;
                        D1 d12 = this.f4193a;
                        d12.f3501v.k(f5);
                        d12.f3499t.k(i7);
                        return interfaceC1618L.l(i7, max, C1315w.f13648n, new C0281t1(b6, b5.f16034n / 2, (max - b6.f16035o) / 2, b5, E3.a.g0(d12.c() * b6.f16034n), (max - b5.f16035o) / 2));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
