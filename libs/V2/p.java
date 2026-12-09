package V2;

import android.graphics.drawable.Drawable;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class p extends j {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f7486a;

    /* renamed from: b, reason: collision with root package name */
    public final i f7487b;

    /* renamed from: c, reason: collision with root package name */
    public final M2.f f7488c;

    /* renamed from: d, reason: collision with root package name */
    public final T2.b f7489d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7490e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7491f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7492g;

    public p(Drawable drawable, i iVar, M2.f fVar, T2.b bVar, String str, boolean z4, boolean z5) {
        this.f7486a = drawable;
        this.f7487b = iVar;
        this.f7488c = fVar;
        this.f7489d = bVar;
        this.f7490e = str;
        this.f7491f = z4;
        this.f7492g = z5;
    }

    @Override // V2.j
    public final Drawable a() {
        return this.f7486a;
    }

    @Override // V2.j
    public final i b() {
        return this.f7487b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (C3.l.a(this.f7486a, pVar.f7486a)) {
                if (C3.l.a(this.f7487b, pVar.f7487b) && this.f7488c == pVar.f7488c && C3.l.a(this.f7489d, pVar.f7489d) && C3.l.a(this.f7490e, pVar.f7490e) && this.f7491f == pVar.f7491f && this.f7492g == pVar.f7492g) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f7488c.hashCode() + ((this.f7487b.hashCode() + (this.f7486a.hashCode() * 31)) * 31)) * 31;
        T2.b bVar = this.f7489d;
        int hashCode2 = (hashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f7490e;
        return Boolean.hashCode(this.f7492g) + AbstractC0703a.d((hashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f7491f);
    }
}
