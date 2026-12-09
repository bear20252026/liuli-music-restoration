package A1;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Callable;

/* renamed from: A1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0009j implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0010k f60b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f61c;

    public /* synthetic */ CallableC0009j(C0010k c0010k, Object obj, int i5) {
        this.f59a = i5;
        this.f60b = c0010k;
        this.f61c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        InterfaceC0007h interfaceC0007h;
        switch (this.f59a) {
            case 0:
                this.f60b.getClass();
                byte[] bArr = (byte[]) this.f61c;
                return J2.a.P(bArr, bArr.length, null);
            default:
                Uri uri = (Uri) this.f61c;
                InterfaceC0007h l5 = this.f60b.f64o.l();
                try {
                    interfaceC0007h = l5;
                    try {
                        interfaceC0007h.g(new o(uri, 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 0, null));
                        byte[] bArr2 = new byte[1024];
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 != -1) {
                            if (i6 == bArr2.length) {
                                bArr2 = Arrays.copyOf(bArr2, bArr2.length * 2);
                            }
                            i5 = interfaceC0007h.n(bArr2, i6, bArr2.length - i6);
                            if (i5 != -1) {
                                i6 += i5;
                            }
                        }
                        byte[] copyOf = Arrays.copyOf(bArr2, i6);
                        Bitmap P4 = J2.a.P(copyOf, copyOf.length, null);
                        interfaceC0007h.close();
                        return P4;
                    } catch (Throwable th) {
                        th = th;
                        interfaceC0007h.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC0007h = l5;
                }
        }
    }
}
