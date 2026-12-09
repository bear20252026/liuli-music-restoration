package n2;

/* renamed from: n2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1152g implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final long f12727n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f12728o;

    public C1152g(long j5, byte[] bArr) {
        this.f12727n = j5;
        this.f12728o = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f12727n, ((C1152g) obj).f12727n);
    }
}
