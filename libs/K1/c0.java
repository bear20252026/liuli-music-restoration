package K1;

import A1.InterfaceC0007h;
import a.AbstractC0474a;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class c0 implements N1.k {

    /* renamed from: a, reason: collision with root package name */
    public final A1.o f4509a;

    /* renamed from: b, reason: collision with root package name */
    public final A1.H f4510b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f4511c;

    public c0(A1.o oVar, InterfaceC0007h interfaceC0007h) {
        r.f4599a.getAndIncrement();
        this.f4509a = oVar;
        this.f4510b = new A1.H(interfaceC0007h);
    }

    @Override // N1.k
    public final void a() {
        A1.H h5 = this.f4510b;
        h5.f24o = 0L;
        try {
            h5.g(this.f4509a);
            int i5 = 0;
            while (i5 != -1) {
                int i6 = (int) h5.f24o;
                byte[] bArr = this.f4511c;
                if (bArr == null) {
                    this.f4511c = new byte[1024];
                } else if (i6 == bArr.length) {
                    this.f4511c = Arrays.copyOf(bArr, bArr.length * 2);
                }
                byte[] bArr2 = this.f4511c;
                i5 = h5.n(bArr2, i6, bArr2.length - i6);
            }
            AbstractC0474a.p(h5);
        } catch (Throwable th) {
            AbstractC0474a.p(h5);
            throw th;
        }
    }

    @Override // N1.k
    public final void b() {
    }
}
