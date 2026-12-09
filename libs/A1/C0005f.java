package A1;

import android.net.Uri;
import android.util.Base64;
import b3.AbstractC0545d;
import f1.AbstractC0703a;
import java.net.URLDecoder;
import u1.N;

/* renamed from: A1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0005f extends AbstractC0002c {

    /* renamed from: r, reason: collision with root package name */
    public o f54r;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f55s;

    /* renamed from: t, reason: collision with root package name */
    public int f56t;

    /* renamed from: u, reason: collision with root package name */
    public int f57u;

    @Override // A1.InterfaceC0007h
    public final void close() {
        if (this.f55s != null) {
            this.f55s = null;
            p();
        }
        this.f54r = null;
    }

    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        q();
        this.f54r = oVar;
        Uri normalizeScheme = oVar.f83a.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        x1.c.c("Unsupported scheme: " + scheme, "data".equals(scheme));
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        int i5 = x1.y.f16720a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length != 2) {
            throw new N("Unexpected URI format: " + normalizeScheme, null, true, 0);
        }
        String str = split[1];
        if (split[0].contains(";base64")) {
            try {
                this.f55s = Base64.decode(str, 0);
            } catch (IllegalArgumentException e5) {
                throw new N(AbstractC0703a.h("Error while parsing Base64 encoded string: ", str), e5, true, 0);
            }
        } else {
            this.f55s = URLDecoder.decode(str, AbstractC0545d.f8668a.name()).getBytes(AbstractC0545d.f8670c);
        }
        byte[] bArr = this.f55s;
        long length = bArr.length;
        long j5 = oVar.f88f;
        if (j5 > length) {
            this.f55s = null;
            throw new C0011l(2008);
        }
        int i6 = (int) j5;
        this.f56t = i6;
        int length2 = bArr.length - i6;
        this.f57u = length2;
        long j6 = oVar.f89g;
        if (j6 != -1) {
            this.f57u = (int) Math.min(length2, j6);
        }
        r(oVar);
        return j6 != -1 ? j6 : this.f57u;
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        o oVar = this.f54r;
        if (oVar != null) {
            return oVar.f83a;
        }
        return null;
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        int i7 = this.f57u;
        if (i7 == 0) {
            return -1;
        }
        int min = Math.min(i6, i7);
        byte[] bArr2 = this.f55s;
        int i8 = x1.y.f16720a;
        System.arraycopy(bArr2, this.f56t, bArr, i5, min);
        this.f56t += min;
        this.f57u -= min;
        k(min);
        return min;
    }
}
