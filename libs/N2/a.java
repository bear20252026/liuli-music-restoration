package N2;

import N3.G;
import android.os.StatFs;
import java.io.File;
import r4.n;
import r4.u;
import r4.y;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public y f5972a;

    /* renamed from: b, reason: collision with root package name */
    public final u f5973b = n.f14170a;

    /* renamed from: c, reason: collision with root package name */
    public double f5974c = 0.02d;

    /* renamed from: d, reason: collision with root package name */
    public final long f5975d = 10485760;

    /* renamed from: e, reason: collision with root package name */
    public final long f5976e = 262144000;

    /* renamed from: f, reason: collision with root package name */
    public long f5977f;

    /* renamed from: g, reason: collision with root package name */
    public final U3.d f5978g;

    public a() {
        U3.e eVar = G.f6020a;
        this.f5978g = U3.d.f7299p;
    }

    public final j a() {
        long j5;
        y yVar = this.f5972a;
        if (yVar == null) {
            throw new IllegalStateException("directory == null".toString());
        }
        if (this.f5974c > 0.0d) {
            try {
                File e5 = yVar.e();
                e5.mkdir();
                StatFs statFs = new StatFs(e5.getAbsolutePath());
                j5 = m4.d.r((long) (this.f5974c * statFs.getBlockCountLong() * statFs.getBlockSizeLong()), this.f5975d, this.f5976e);
            } catch (Exception unused) {
                j5 = this.f5975d;
            }
        } else {
            j5 = this.f5977f;
        }
        return new j(j5, this.f5978g, this.f5973b, yVar);
    }
}
