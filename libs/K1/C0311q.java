package K1;

import A1.InterfaceC0007h;
import android.net.Uri;
import java.util.Map;

/* renamed from: K1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0311q implements InterfaceC0007h {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0007h f4594n;

    /* renamed from: o, reason: collision with root package name */
    public final int f4595o;

    /* renamed from: p, reason: collision with root package name */
    public final K f4596p;

    /* renamed from: q, reason: collision with root package name */
    public final byte[] f4597q;

    /* renamed from: r, reason: collision with root package name */
    public int f4598r;

    public C0311q(InterfaceC0007h interfaceC0007h, int i5, K k5) {
        x1.c.d(i5 > 0);
        this.f4594n = interfaceC0007h;
        this.f4595o = i5;
        this.f4596p = k5;
        this.f4597q = new byte[1];
        this.f4598r = i5;
    }

    @Override // A1.InterfaceC0007h
    public final void c(A1.J j5) {
        j5.getClass();
        this.f4594n.c(j5);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // A1.InterfaceC0007h
    public final Map d() {
        return this.f4594n.d();
    }

    @Override // A1.InterfaceC0007h
    public final long g(A1.o oVar) {
        throw new UnsupportedOperationException();
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        return this.f4594n.h();
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        int i7 = this.f4598r;
        InterfaceC0007h interfaceC0007h = this.f4594n;
        if (i7 == 0) {
            byte[] bArr2 = this.f4597q;
            if (interfaceC0007h.n(bArr2, 0, 1) != -1) {
                int i8 = (bArr2[0] & 255) << 4;
                if (i8 != 0) {
                    byte[] bArr3 = new byte[i8];
                    int i9 = i8;
                    int i10 = 0;
                    while (i9 > 0) {
                        int n5 = interfaceC0007h.n(bArr3, i10, i9);
                        if (n5 != -1) {
                            i10 += n5;
                            i9 -= n5;
                        }
                    }
                    while (i8 > 0 && bArr3[i8 - 1] == 0) {
                        i8--;
                    }
                    if (i8 > 0) {
                        x1.r rVar = new x1.r(bArr3, i8);
                        K k5 = this.f4596p;
                        long max = !k5.f4377l ? k5.f4374i : Math.max(k5.f4378m.t(true), k5.f4374i);
                        int a5 = rVar.a();
                        Q1.I i11 = k5.f4376k;
                        i11.getClass();
                        i11.c(rVar, a5, 0);
                        i11.b(max, 1, a5, 0, null);
                        k5.f4377l = true;
                    }
                }
                this.f4598r = this.f4595o;
            }
            return -1;
        }
        int n6 = interfaceC0007h.n(bArr, i5, Math.min(this.f4598r, i6));
        if (n6 != -1) {
            this.f4598r -= n6;
        }
        return n6;
    }
}
