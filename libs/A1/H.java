package A1;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class H implements InterfaceC0007h {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0007h f23n;

    /* renamed from: o, reason: collision with root package name */
    public long f24o;

    /* renamed from: p, reason: collision with root package name */
    public Uri f25p;

    public H(InterfaceC0007h interfaceC0007h) {
        interfaceC0007h.getClass();
        this.f23n = interfaceC0007h;
        this.f25p = Uri.EMPTY;
        Collections.emptyMap();
    }

    @Override // A1.InterfaceC0007h
    public final void c(J j5) {
        j5.getClass();
        this.f23n.c(j5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        this.f23n.close();
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        return this.f23n.d();
    }

    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        this.f25p = oVar.f83a;
        Collections.emptyMap();
        InterfaceC0007h interfaceC0007h = this.f23n;
        long g5 = interfaceC0007h.g(oVar);
        Uri h5 = interfaceC0007h.h();
        h5.getClass();
        this.f25p = h5;
        interfaceC0007h.d();
        return g5;
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        return this.f23n.h();
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        int n5 = this.f23n.n(bArr, i5, i6);
        if (n5 != -1) {
            this.f24o += n5;
        }
        return n5;
    }
}
