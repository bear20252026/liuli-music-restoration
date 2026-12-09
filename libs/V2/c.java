package V2;

import N3.AbstractC0413s;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import f1.AbstractC0703a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0413s f7356a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0413s f7357b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0413s f7358c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0413s f7359d;

    /* renamed from: e, reason: collision with root package name */
    public final Y2.e f7360e;

    /* renamed from: f, reason: collision with root package name */
    public final W2.d f7361f;

    /* renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f7362g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7363h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f7364i;

    /* renamed from: j, reason: collision with root package name */
    public final Drawable f7365j;

    /* renamed from: k, reason: collision with root package name */
    public final Drawable f7366k;

    /* renamed from: l, reason: collision with root package name */
    public final Drawable f7367l;

    /* renamed from: m, reason: collision with root package name */
    public final b f7368m;

    /* renamed from: n, reason: collision with root package name */
    public final b f7369n;

    /* renamed from: o, reason: collision with root package name */
    public final b f7370o;

    public c(AbstractC0413s abstractC0413s, AbstractC0413s abstractC0413s2, AbstractC0413s abstractC0413s3, AbstractC0413s abstractC0413s4, Y2.e eVar, W2.d dVar, Bitmap.Config config, boolean z4, boolean z5, Drawable drawable, Drawable drawable2, Drawable drawable3, b bVar, b bVar2, b bVar3) {
        this.f7356a = abstractC0413s;
        this.f7357b = abstractC0413s2;
        this.f7358c = abstractC0413s3;
        this.f7359d = abstractC0413s4;
        this.f7360e = eVar;
        this.f7361f = dVar;
        this.f7362g = config;
        this.f7363h = z4;
        this.f7364i = z5;
        this.f7365j = drawable;
        this.f7366k = drawable2;
        this.f7367l = drawable3;
        this.f7368m = bVar;
        this.f7369n = bVar2;
        this.f7370o = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (C3.l.a(this.f7356a, cVar.f7356a) && C3.l.a(this.f7357b, cVar.f7357b) && C3.l.a(this.f7358c, cVar.f7358c) && C3.l.a(this.f7359d, cVar.f7359d) && C3.l.a(this.f7360e, cVar.f7360e) && this.f7361f == cVar.f7361f && this.f7362g == cVar.f7362g && this.f7363h == cVar.f7363h && this.f7364i == cVar.f7364i && C3.l.a(this.f7365j, cVar.f7365j) && C3.l.a(this.f7366k, cVar.f7366k) && C3.l.a(this.f7367l, cVar.f7367l) && this.f7368m == cVar.f7368m && this.f7369n == cVar.f7369n && this.f7370o == cVar.f7370o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int d5 = AbstractC0703a.d(AbstractC0703a.d((this.f7362g.hashCode() + ((this.f7361f.hashCode() + ((this.f7360e.hashCode() + ((this.f7359d.hashCode() + ((this.f7358c.hashCode() + ((this.f7357b.hashCode() + (this.f7356a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f7363h), 31, this.f7364i);
        Drawable drawable = this.f7365j;
        int hashCode = (d5 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.f7366k;
        int hashCode2 = (hashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f7367l;
        return this.f7370o.hashCode() + ((this.f7369n.hashCode() + ((this.f7368m.hashCode() + ((hashCode2 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
