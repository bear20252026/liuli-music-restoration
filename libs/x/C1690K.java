package x;

import N3.AbstractC0419y;
import f1.AbstractC0703a;

/* renamed from: x.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1690K extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16545o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1692M f16546p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1690K(C1692M c1692m, int i5) {
        super(1);
        this.f16545o = i5;
        this.f16546p = c1692m;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f16545o) {
            case 0:
                InterfaceC1725z interfaceC1725z = (InterfaceC1725z) this.f16546p.f16550A.a();
                int a5 = interfaceC1725z.a();
                int i5 = 0;
                while (true) {
                    if (i5 >= a5) {
                        i5 = -1;
                    } else if (!interfaceC1725z.b(i5).equals(obj)) {
                        i5++;
                    }
                }
                return Integer.valueOf(i5);
            default:
                int intValue = ((Number) obj).intValue();
                C1692M c1692m = this.f16546p;
                InterfaceC1725z interfaceC1725z2 = (InterfaceC1725z) c1692m.f16550A.a();
                if (intValue >= 0 && intValue < interfaceC1725z2.a()) {
                    AbstractC0419y.s(c1692m.D0(), null, null, new C1691L(c1692m, intValue, null), 3);
                    return Boolean.TRUE;
                }
                StringBuilder j5 = AbstractC0703a.j("Can't scroll to index ", intValue, ", it is out of bounds [0, ");
                j5.append(interfaceC1725z2.a());
                j5.append(')');
                throw new IllegalArgumentException(j5.toString().toString());
        }
    }
}
