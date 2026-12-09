package V2;

import N3.AbstractC0413s;
import android.graphics.Bitmap;
import androidx.lifecycle.J;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final J f7371a;

    /* renamed from: b, reason: collision with root package name */
    public final W2.h f7372b;

    /* renamed from: c, reason: collision with root package name */
    public final W2.f f7373c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0413s f7374d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0413s f7375e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0413s f7376f;

    /* renamed from: g, reason: collision with root package name */
    public final AbstractC0413s f7377g;

    /* renamed from: h, reason: collision with root package name */
    public final Y2.e f7378h;

    /* renamed from: i, reason: collision with root package name */
    public final W2.d f7379i;

    /* renamed from: j, reason: collision with root package name */
    public final Bitmap.Config f7380j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f7381k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f7382l;

    /* renamed from: m, reason: collision with root package name */
    public final b f7383m;

    /* renamed from: n, reason: collision with root package name */
    public final b f7384n;

    /* renamed from: o, reason: collision with root package name */
    public final b f7385o;

    public d(J j5, W2.h hVar, W2.f fVar, AbstractC0413s abstractC0413s, AbstractC0413s abstractC0413s2, AbstractC0413s abstractC0413s3, AbstractC0413s abstractC0413s4, Y2.e eVar, W2.d dVar, Bitmap.Config config, Boolean bool, Boolean bool2, b bVar, b bVar2, b bVar3) {
        this.f7371a = j5;
        this.f7372b = hVar;
        this.f7373c = fVar;
        this.f7374d = abstractC0413s;
        this.f7375e = abstractC0413s2;
        this.f7376f = abstractC0413s3;
        this.f7377g = abstractC0413s4;
        this.f7378h = eVar;
        this.f7379i = dVar;
        this.f7380j = config;
        this.f7381k = bool;
        this.f7382l = bool2;
        this.f7383m = bVar;
        this.f7384n = bVar2;
        this.f7385o = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (C3.l.a(this.f7371a, dVar.f7371a) && C3.l.a(this.f7372b, dVar.f7372b) && this.f7373c == dVar.f7373c && C3.l.a(this.f7374d, dVar.f7374d) && C3.l.a(this.f7375e, dVar.f7375e) && C3.l.a(this.f7376f, dVar.f7376f) && C3.l.a(this.f7377g, dVar.f7377g) && C3.l.a(this.f7378h, dVar.f7378h) && this.f7379i == dVar.f7379i && this.f7380j == dVar.f7380j && C3.l.a(this.f7381k, dVar.f7381k) && C3.l.a(this.f7382l, dVar.f7382l) && this.f7383m == dVar.f7383m && this.f7384n == dVar.f7384n && this.f7385o == dVar.f7385o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        J j5 = this.f7371a;
        int hashCode = (j5 != null ? j5.hashCode() : 0) * 31;
        W2.h hVar = this.f7372b;
        int hashCode2 = (hashCode + (hVar != null ? hVar.hashCode() : 0)) * 31;
        W2.f fVar = this.f7373c;
        int hashCode3 = (hashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 31;
        AbstractC0413s abstractC0413s = this.f7374d;
        int hashCode4 = (hashCode3 + (abstractC0413s != null ? abstractC0413s.hashCode() : 0)) * 31;
        AbstractC0413s abstractC0413s2 = this.f7375e;
        int hashCode5 = (hashCode4 + (abstractC0413s2 != null ? abstractC0413s2.hashCode() : 0)) * 31;
        AbstractC0413s abstractC0413s3 = this.f7376f;
        int hashCode6 = (hashCode5 + (abstractC0413s3 != null ? abstractC0413s3.hashCode() : 0)) * 31;
        AbstractC0413s abstractC0413s4 = this.f7377g;
        int hashCode7 = (hashCode6 + (abstractC0413s4 != null ? abstractC0413s4.hashCode() : 0)) * 31;
        Y2.e eVar = this.f7378h;
        int hashCode8 = (hashCode7 + (eVar != null ? eVar.hashCode() : 0)) * 31;
        W2.d dVar = this.f7379i;
        int hashCode9 = (hashCode8 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        Bitmap.Config config = this.f7380j;
        int hashCode10 = (hashCode9 + (config != null ? config.hashCode() : 0)) * 31;
        Boolean bool = this.f7381k;
        int hashCode11 = (hashCode10 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f7382l;
        int hashCode12 = (hashCode11 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        b bVar = this.f7383m;
        int hashCode13 = (hashCode12 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        b bVar2 = this.f7384n;
        int hashCode14 = (hashCode13 + (bVar2 != null ? bVar2.hashCode() : 0)) * 31;
        b bVar3 = this.f7385o;
        return hashCode14 + (bVar3 != null ? bVar3.hashCode() : 0);
    }
}
