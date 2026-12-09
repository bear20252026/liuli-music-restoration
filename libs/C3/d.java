package C3;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class d implements I3.a, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public transient I3.a f1281n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f1282o;

    /* renamed from: p, reason: collision with root package name */
    public final Class f1283p;

    /* renamed from: q, reason: collision with root package name */
    public final String f1284q;

    /* renamed from: r, reason: collision with root package name */
    public final String f1285r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f1286s;

    public d(Object obj, Class cls, String str, String str2, boolean z4) {
        this.f1282o = obj;
        this.f1283p = cls;
        this.f1284q = str;
        this.f1285r = str2;
        this.f1286s = z4;
    }

    public abstract I3.a b();

    public final e d() {
        Class cls = this.f1283p;
        if (cls == null) {
            return null;
        }
        if (!this.f1286s) {
            return x.a(cls);
        }
        x.f1302a.getClass();
        return new p(cls);
    }
}
