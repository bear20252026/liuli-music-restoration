package N3;

import p3.C1303k;

/* loaded from: classes.dex */
public abstract class P extends AbstractC0413s {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f6033s = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f6034p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6035q;

    /* renamed from: r, reason: collision with root package name */
    public C1303k f6036r;

    @Override // N3.AbstractC0413s
    public final AbstractC0413s V(int i5, String str) {
        S3.a.c(1);
        return str != null ? new S3.n(this, str) : this;
    }

    public final void W(boolean z4) {
        long j5 = this.f6034p - (z4 ? 4294967296L : 1L);
        this.f6034p = j5;
        if (j5 <= 0 && this.f6035q) {
            shutdown();
        }
    }

    public final void X(F f5) {
        C1303k c1303k = this.f6036r;
        if (c1303k == null) {
            c1303k = new C1303k();
            this.f6036r = c1303k;
        }
        c1303k.g(f5);
    }

    public abstract Thread Y();

    public final void Z(boolean z4) {
        this.f6034p = (z4 ? 4294967296L : 1L) + this.f6034p;
        if (z4) {
            return;
        }
        this.f6035q = true;
    }

    public final boolean a0() {
        return this.f6034p >= 4294967296L;
    }

    public abstract long b0();

    public final boolean c0() {
        C1303k c1303k = this.f6036r;
        if (c1303k == null) {
            return false;
        }
        F f5 = (F) (c1303k.isEmpty() ? null : c1303k.p());
        if (f5 == null) {
            return false;
        }
        f5.run();
        return true;
    }

    public void d0(long j5, M m2) {
        RunnableC0420z.f6123w.i0(j5, m2);
    }

    public abstract void shutdown();
}
