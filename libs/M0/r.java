package M0;

import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final q f5275a;

    /* renamed from: b, reason: collision with root package name */
    public final k f5276b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5277c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5278d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f5279e;

    public r(q qVar, k kVar, int i5, int i6, Object obj) {
        this.f5275a = qVar;
        this.f5276b = kVar;
        this.f5277c = i5;
        this.f5278d = i6;
        this.f5279e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return C3.l.a(this.f5275a, rVar.f5275a) && C3.l.a(this.f5276b, rVar.f5276b) && i.a(this.f5277c, rVar.f5277c) && j.a(this.f5278d, rVar.f5278d) && C3.l.a(this.f5279e, rVar.f5279e);
    }

    public final int hashCode() {
        q qVar = this.f5275a;
        int a5 = AbstractC1254i.a(this.f5278d, AbstractC1254i.a(this.f5277c, (((qVar == null ? 0 : qVar.hashCode()) * 31) + this.f5276b.f5266n) * 31, 31), 31);
        Object obj = this.f5279e;
        return a5 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f5275a);
        sb.append(", fontWeight=");
        sb.append(this.f5276b);
        sb.append(", fontStyle=");
        int i5 = this.f5277c;
        sb.append((Object) (i.a(i5, 0) ? "Normal" : i.a(i5, 1) ? "Italic" : "Invalid"));
        sb.append(", fontSynthesis=");
        sb.append((Object) j.b(this.f5278d));
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f5279e);
        sb.append(')');
        return sb.toString();
    }
}
