package C1;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1128n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f1129o;

    public /* synthetic */ a() {
    }

    public static String b(int i5) {
        return "" + ((char) ((i5 >> 24) & 255)) + ((char) ((i5 >> 16) & 255)) + ((char) ((i5 >> 8) & 255)) + ((char) (i5 & 255));
    }

    public static int d(int i5) {
        return (i5 >> 24) & 255;
    }

    public void a(int i5) {
        this.f1129o = i5 | this.f1129o;
    }

    public boolean c(int i5) {
        return (this.f1129o & i5) == i5;
    }

    public String toString() {
        switch (this.f1128n) {
            case 1:
                return b(this.f1129o);
            default:
                return super.toString();
        }
    }

    public a(int i5) {
        this.f1129o = i5;
    }
}
