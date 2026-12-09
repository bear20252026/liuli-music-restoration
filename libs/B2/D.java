package B2;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class D implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final F f453n;

    /* renamed from: o, reason: collision with root package name */
    public final Bundle f454o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f455p;

    /* renamed from: q, reason: collision with root package name */
    public final int f456q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f457r;

    public D(F f5, Bundle bundle, boolean z4, int i5, boolean z5) {
        C3.l.f(f5, "destination");
        this.f453n = f5;
        this.f454o = bundle;
        this.f455p = z4;
        this.f456q = i5;
        this.f457r = z5;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(D d5) {
        C3.l.f(d5, "other");
        boolean z4 = d5.f455p;
        boolean z5 = this.f455p;
        if (z5 && !z4) {
            return 1;
        }
        if (!z5 && z4) {
            return -1;
        }
        int i5 = this.f456q - d5.f456q;
        if (i5 > 0) {
            return 1;
        }
        if (i5 < 0) {
            return -1;
        }
        Bundle bundle = d5.f454o;
        Bundle bundle2 = this.f454o;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            C3.l.c(bundle);
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z6 = d5.f457r;
        boolean z7 = this.f457r;
        if (!z7 || z6) {
            return (z7 || !z6) ? 0 : -1;
        }
        return 1;
    }
}
