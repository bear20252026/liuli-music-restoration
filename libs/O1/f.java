package O1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public long f6217a;

    /* renamed from: b, reason: collision with root package name */
    public long f6218b;

    /* renamed from: c, reason: collision with root package name */
    public long f6219c;

    /* renamed from: d, reason: collision with root package name */
    public long f6220d;

    /* renamed from: e, reason: collision with root package name */
    public long f6221e;

    /* renamed from: f, reason: collision with root package name */
    public long f6222f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f6223g = new boolean[15];

    /* renamed from: h, reason: collision with root package name */
    public int f6224h;

    public final boolean a() {
        return this.f6220d > 15 && this.f6224h == 0;
    }

    public final void b(long j5) {
        long j6 = this.f6220d;
        if (j6 == 0) {
            this.f6217a = j5;
        } else if (j6 == 1) {
            long j7 = j5 - this.f6217a;
            this.f6218b = j7;
            this.f6222f = j7;
            this.f6221e = 1L;
        } else {
            long j8 = j5 - this.f6219c;
            int i5 = (int) (j6 % 15);
            long abs = Math.abs(j8 - this.f6218b);
            boolean[] zArr = this.f6223g;
            if (abs <= 1000000) {
                this.f6221e++;
                this.f6222f += j8;
                if (zArr[i5]) {
                    zArr[i5] = false;
                    this.f6224h--;
                }
            } else if (!zArr[i5]) {
                zArr[i5] = true;
                this.f6224h++;
            }
        }
        this.f6220d++;
        this.f6219c = j5;
    }

    public final void c() {
        this.f6220d = 0L;
        this.f6221e = 0L;
        this.f6222f = 0L;
        this.f6224h = 0;
        Arrays.fill(this.f6223g, false);
    }
}
