package A1;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes.dex */
public final class G implements InterfaceC0007h {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0007h f20n;

    /* renamed from: o, reason: collision with root package name */
    public final D1.G f21o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f22p;

    public G(InterfaceC0007h interfaceC0007h, D1.G g5) {
        this.f20n = interfaceC0007h;
        this.f21o = g5;
    }

    @Override // A1.InterfaceC0007h
    public final void c(J j5) {
        j5.getClass();
        this.f20n.c(j5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        if (this.f22p) {
            this.f22p = false;
            this.f20n.close();
        }
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        return this.f20n.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    @Override // A1.InterfaceC0007h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long g(A1.o r17) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.G.g(A1.o):long");
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        Uri h5 = this.f20n.h();
        if (h5 == null) {
            return null;
        }
        this.f21o.getClass();
        return h5;
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        return this.f20n.n(bArr, i5, i6);
    }
}
