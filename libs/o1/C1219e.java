package o1;

/* renamed from: o1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1219e {

    /* renamed from: a, reason: collision with root package name */
    public final long f13003a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13004b;

    public C1219e(long j5, long j6) {
        if (j6 == 0) {
            this.f13003a = 0L;
            this.f13004b = 1L;
        } else {
            this.f13003a = j5;
            this.f13004b = j6;
        }
    }

    public final String toString() {
        return this.f13003a + "/" + this.f13004b;
    }
}
