package z0;

/* renamed from: z0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1808b {

    /* renamed from: a, reason: collision with root package name */
    public String f17486a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f17487b = new int[2];

    public abstract int[] a(int i5);

    public final int[] b(int i5, int i6) {
        if (i5 < 0 || i6 < 0 || i5 == i6) {
            return null;
        }
        int[] iArr = this.f17487b;
        iArr[0] = i5;
        iArr[1] = i6;
        return iArr;
    }

    public final String c() {
        String str = this.f17486a;
        if (str != null) {
            return str;
        }
        C3.l.j("text");
        throw null;
    }

    public abstract int[] d(int i5);
}
