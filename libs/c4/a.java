package c4;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f8933a;

    static {
        Object J4;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            C3.l.e(property, "getProperty(...)");
            J4 = K3.v.i0(property);
        } catch (Throwable th) {
            J4 = e3.d.J(th);
        }
        if (J4 instanceof o3.l) {
            J4 = null;
        }
        Integer num = (Integer) J4;
        f8933a = num != null ? num.intValue() : 2097152;
    }
}
