package N1;

import java.util.Arrays;
import x1.y;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public int f5919c;

    /* renamed from: d, reason: collision with root package name */
    public int f5920d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5917a = true;

    /* renamed from: b, reason: collision with root package name */
    public final int f5918b = 65536;

    /* renamed from: e, reason: collision with root package name */
    public int f5921e = 0;

    /* renamed from: f, reason: collision with root package name */
    public a[] f5922f = new a[100];

    public final synchronized void a(int i5) {
        boolean z4 = i5 < this.f5919c;
        this.f5919c = i5;
        if (z4) {
            b();
        }
    }

    public final synchronized void b() {
        int max = Math.max(0, y.f(this.f5919c, this.f5918b) - this.f5920d);
        int i5 = this.f5921e;
        if (max >= i5) {
            return;
        }
        Arrays.fill(this.f5922f, max, i5, (Object) null);
        this.f5921e = max;
    }
}
