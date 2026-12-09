package N3;

/* loaded from: classes.dex */
public abstract class A {

    /* renamed from: a, reason: collision with root package name */
    public static final D f6017a;

    static {
        String str;
        O3.e eVar;
        int i5 = S3.t.f7178a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            U3.e eVar2 = G.f6020a;
            O3.e eVar3 = S3.m.f7169a;
            O3.e eVar4 = eVar3.f6357s;
            eVar = !(eVar3 instanceof D) ? RunnableC0420z.f6123w : eVar3;
        } else {
            eVar = RunnableC0420z.f6123w;
        }
        f6017a = eVar;
    }
}
