package K3;

/* loaded from: classes.dex */
public abstract class u extends t {
    public static Double X(String str) {
        C3.l.f(str, "<this>");
        try {
            m mVar = n.f4698a;
            mVar.getClass();
            if (mVar.f4697n.matcher(str).matches()) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
