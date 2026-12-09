package Q1;

import java.io.EOFException;
import u1.C1530q;
import u1.InterfaceC1523j;

/* loaded from: classes.dex */
public final class m implements I {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6633a = new byte[4096];

    @Override // Q1.I
    public final int a(InterfaceC1523j interfaceC1523j, int i5, boolean z4) {
        byte[] bArr = this.f6633a;
        int n5 = interfaceC1523j.n(bArr, 0, Math.min(bArr.length, i5));
        if (n5 != -1) {
            return n5;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // Q1.I
    public final void b(long j5, int i5, int i6, int i7, H h5) {
    }

    @Override // Q1.I
    public final void c(x1.r rVar, int i5, int i6) {
        rVar.H(i5);
    }

    @Override // Q1.I
    public final void d(C1530q c1530q) {
    }
}
