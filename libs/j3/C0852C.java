package j3;

import A1.InterfaceC0007h;
import A1.J;
import android.net.Uri;
import java.util.Map;
import p3.C1315w;

/* renamed from: j3.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0852C implements InterfaceC0007h {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0007h f10390n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0007h f10391o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC0007h f10392p;

    public C0852C(InterfaceC0007h interfaceC0007h, InterfaceC0007h interfaceC0007h2) {
        this.f10390n = interfaceC0007h;
        this.f10391o = interfaceC0007h2;
    }

    @Override // A1.InterfaceC0007h
    public final void c(J j5) {
        C3.l.f(j5, "transferListener");
        this.f10390n.c(j5);
        this.f10391o.c(j5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        try {
            InterfaceC0007h interfaceC0007h = this.f10392p;
            if (interfaceC0007h != null) {
                interfaceC0007h.close();
            }
        } finally {
            this.f10392p = null;
        }
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        Map d5;
        InterfaceC0007h interfaceC0007h = this.f10392p;
        return (interfaceC0007h == null || (d5 = interfaceC0007h.d()) == null) ? C1315w.f13648n : d5;
    }

    @Override // A1.InterfaceC0007h
    public final long g(A1.o oVar) {
        C3.l.f(oVar, "dataSpec");
        InterfaceC0007h interfaceC0007h = C3.l.a(oVar.f83a.getScheme(), "lmusic") ? this.f10390n : this.f10391o;
        this.f10392p = interfaceC0007h;
        return interfaceC0007h.g(oVar);
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        InterfaceC0007h interfaceC0007h = this.f10392p;
        if (interfaceC0007h != null) {
            return interfaceC0007h.h();
        }
        return null;
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        C3.l.f(bArr, "buffer");
        InterfaceC0007h interfaceC0007h = this.f10392p;
        if (interfaceC0007h != null) {
            return interfaceC0007h.n(bArr, i5, i6);
        }
        return -1;
    }
}
