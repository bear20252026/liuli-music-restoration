package A1;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: A1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0001b extends AbstractC0002c {

    /* renamed from: r, reason: collision with root package name */
    public final AssetManager f39r;

    /* renamed from: s, reason: collision with root package name */
    public Uri f40s;

    /* renamed from: t, reason: collision with root package name */
    public InputStream f41t;

    /* renamed from: u, reason: collision with root package name */
    public long f42u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f43v;

    public C0001b(Context context) {
        super(false);
        this.f39r = context.getAssets();
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        this.f40s = null;
        try {
            try {
                InputStream inputStream = this.f41t;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e5) {
                throw new C0011l(e5, 2000);
            }
        } finally {
            this.f41t = null;
            if (this.f43v) {
                this.f43v = false;
                p();
            }
        }
    }

    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        try {
            Uri uri = oVar.f83a;
            long j5 = oVar.f88f;
            this.f40s = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            q();
            InputStream open = this.f39r.open(path, 1);
            this.f41t = open;
            if (open.skip(j5) < j5) {
                throw new C0011l((Throwable) null, 2008);
            }
            long j6 = oVar.f89g;
            if (j6 != -1) {
                this.f42u = j6;
            } else {
                long available = this.f41t.available();
                this.f42u = available;
                if (available == 2147483647L) {
                    this.f42u = -1L;
                }
            }
            this.f43v = true;
            r(oVar);
            return this.f42u;
        } catch (C0000a e5) {
            throw e5;
        } catch (IOException e6) {
            throw new C0011l(e6, e6 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        return this.f40s;
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        long j5 = this.f42u;
        if (j5 == 0) {
            return -1;
        }
        if (j5 != -1) {
            try {
                i6 = (int) Math.min(j5, i6);
            } catch (IOException e5) {
                throw new C0011l(e5, 2000);
            }
        }
        InputStream inputStream = this.f41t;
        int i7 = x1.y.f16720a;
        int read = inputStream.read(bArr, i5, i6);
        if (read == -1) {
            return -1;
        }
        long j6 = this.f42u;
        if (j6 != -1) {
            this.f42u = j6 - read;
        }
        k(read);
        return read;
    }
}
