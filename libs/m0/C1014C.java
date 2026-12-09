package m0;

import f1.AbstractC0703a;
import h1.C0792h;
import i0.InterfaceC0811d;

/* renamed from: m0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1014C extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11652o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1015D f11653p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1014C(C1015D c1015d, int i5) {
        super(1);
        this.f11652o = i5;
        this.f11653p = c1015d;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f11652o) {
            case 0:
                C1015D c1015d = this.f11653p;
                c1015d.f11656d = true;
                c1015d.f11658f.a();
                return o3.z.f13166a;
            default:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C1015D c1015d2 = this.f11653p;
                C1022b c1022b = c1015d2.f11654b;
                float f5 = c1015d2.f11663k;
                float f6 = c1015d2.f11664l;
                B2.C H = interfaceC0811d.H();
                long P4 = H.P();
                H.I().n();
                try {
                    ((C0792h) H.f450o).v(f5, f6, 0L);
                    c1022b.a(interfaceC0811d);
                    AbstractC0703a.o(H, P4);
                    return o3.z.f13166a;
                } catch (Throwable th) {
                    AbstractC0703a.o(H, P4);
                    throw th;
                }
        }
    }
}
