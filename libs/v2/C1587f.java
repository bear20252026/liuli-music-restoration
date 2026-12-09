package v2;

/* renamed from: v2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1587f implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final int f15808n;

    /* renamed from: o, reason: collision with root package name */
    public final C1583b f15809o;

    public C1587f(int i5, C1583b c1583b) {
        this.f15808n = i5;
        this.f15809o = c1583b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f15808n, ((C1587f) obj).f15808n);
    }
}
