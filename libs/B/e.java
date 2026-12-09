package B;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final d f338a = a();

    public static final d a() {
        c cVar = new c(50);
        return new d(cVar, cVar, cVar, cVar);
    }

    public static final d b(float f5) {
        b bVar = new b(f5);
        return new d(bVar, bVar, bVar, bVar);
    }

    public static d c(float f5, float f6, float f7, float f8, int i5) {
        if ((i5 & 1) != 0) {
            f5 = 0;
        }
        if ((i5 & 2) != 0) {
            f6 = 0;
        }
        if ((i5 & 4) != 0) {
            f7 = 0;
        }
        if ((i5 & 8) != 0) {
            f8 = 0;
        }
        return new d(new b(f5), new b(f6), new b(f7), new b(f8));
    }

    public static final d d() {
        return f338a;
    }
}
