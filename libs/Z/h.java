package Z;

/* loaded from: classes.dex */
public final class h extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public static final h f7927o = new C3.m(2);

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        m mVar = (m) obj2;
        if (str.length() == 0) {
            return mVar.toString();
        }
        return str + ", " + mVar;
    }
}
