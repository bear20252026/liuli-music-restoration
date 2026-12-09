package p;

/* renamed from: p.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1256j {

    /* renamed from: a, reason: collision with root package name */
    public final C1262m f13401a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13402b;

    public C1256j(int i5, C1262m c1262m) {
        this.f13401a = c1262m;
        this.f13402b = i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
        int i5 = this.f13402b;
        sb.append(i5 != 1 ? i5 != 2 ? "null" : "Finished" : "BoundReached");
        sb.append(", endState=");
        sb.append(this.f13401a);
        sb.append(')');
        return sb.toString();
    }
}
