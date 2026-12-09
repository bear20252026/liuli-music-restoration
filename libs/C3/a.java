package C3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class a implements i, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Object f1270n;

    /* renamed from: o, reason: collision with root package name */
    public final Class f1271o;

    /* renamed from: p, reason: collision with root package name */
    public final String f1272p;

    /* renamed from: q, reason: collision with root package name */
    public final String f1273q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f1274r = false;

    /* renamed from: s, reason: collision with root package name */
    public final int f1275s;

    /* renamed from: t, reason: collision with root package name */
    public final int f1276t;

    public a(int i5, int i6, Class cls, Object obj, String str, String str2) {
        this.f1270n = obj;
        this.f1271o = cls;
        this.f1272p = str;
        this.f1273q = str2;
        this.f1275s = i5;
        this.f1276t = i6 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1274r == aVar.f1274r && this.f1275s == aVar.f1275s && this.f1276t == aVar.f1276t && l.a(this.f1270n, aVar.f1270n) && l.a(this.f1271o, aVar.f1271o) && this.f1272p.equals(aVar.f1272p) && this.f1273q.equals(aVar.f1273q);
    }

    @Override // C3.i
    public final int getArity() {
        return this.f1275s;
    }

    public final int hashCode() {
        Object obj = this.f1270n;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f1271o;
        return ((((B1.s.a(B1.s.a((hashCode + (cls != null ? cls.hashCode() : 0)) * 31, 31, this.f1272p), 31, this.f1273q) + (this.f1274r ? 1231 : 1237)) * 31) + this.f1275s) * 31) + this.f1276t;
    }

    public final String toString() {
        x.f1302a.getClass();
        return y.a(this);
    }
}
