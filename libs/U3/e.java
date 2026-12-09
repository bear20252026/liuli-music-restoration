package U3;

import N3.AbstractC0413s;
import S3.n;

/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: q, reason: collision with root package name */
    public static final e f7301q = new h(k.f7309c, k.f7310d, k.f7311e, k.f7307a);

    @Override // N3.AbstractC0413s
    public final AbstractC0413s V(int i5, String str) {
        S3.a.c(1);
        return 1 >= k.f7309c ? str != null ? new n(this, str) : this : super.V(1, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // N3.AbstractC0413s
    public final String toString() {
        return "Dispatchers.Default";
    }
}
