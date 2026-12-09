package H3;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f3022a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3023b;

    public a(float f5, float f6) {
        this.f3022a = f5;
        this.f3023b = f6;
    }

    public static boolean b(Float f5, Float f6) {
        return f5.floatValue() <= f6.floatValue();
    }

    public final boolean a() {
        return this.f3022a > this.f3023b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!a() || !((a) obj).a()) {
                a aVar = (a) obj;
                if (this.f3022a != aVar.f3022a || this.f3023b != aVar.f3023b) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return (Float.hashCode(this.f3022a) * 31) + Float.hashCode(this.f3023b);
    }

    public final String toString() {
        return this.f3022a + ".." + this.f3023b;
    }
}
