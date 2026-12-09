package D1;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class K implements p0 {

    /* renamed from: n, reason: collision with root package name */
    public K f1343n;

    /* renamed from: o, reason: collision with root package name */
    public K f1344o;

    @Override // D1.p0
    public final void a(int i5, Object obj) {
        if (i5 == 7) {
            this.f1343n = (K) obj;
        } else if (i5 == 8) {
            this.f1344o = (K) obj;
        } else {
            if (i5 != 10000) {
                return;
            }
            AbstractC0703a.p(obj);
        }
    }

    public final void b(long j5, float[] fArr) {
        K k5 = this.f1344o;
        if (k5 != null) {
            k5.b(j5, fArr);
        }
    }

    public final void c() {
        K k5 = this.f1344o;
        if (k5 != null) {
            k5.c();
        }
    }

    public final void d(long j5, long j6) {
        K k5 = this.f1343n;
        if (k5 != null) {
            k5.d(j5, j6);
        }
    }
}
