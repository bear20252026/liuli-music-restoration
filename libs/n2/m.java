package n2;

import D1.G;
import c3.AbstractC0582K;
import c3.C0579H;

/* loaded from: classes.dex */
public interface m {
    default void a() {
    }

    default InterfaceC1149d h(byte[] bArr, int i5, int i6) {
        C0579H j5 = AbstractC0582K.j();
        k(bArr, i5, i6, l.f12744c, new G(18, j5));
        return new C1147b(j5.h());
    }

    void k(byte[] bArr, int i5, int i6, l lVar, x1.e eVar);

    int m();
}
