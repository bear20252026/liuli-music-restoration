package m0;

import f1.AbstractC0703a;
import java.util.Iterator;
import java.util.List;

/* renamed from: m0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1016E extends AbstractC1018G implements Iterable, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final String f11666n;

    /* renamed from: o, reason: collision with root package name */
    public final float f11667o;

    /* renamed from: p, reason: collision with root package name */
    public final float f11668p;

    /* renamed from: q, reason: collision with root package name */
    public final float f11669q;

    /* renamed from: r, reason: collision with root package name */
    public final float f11670r;

    /* renamed from: s, reason: collision with root package name */
    public final float f11671s;

    /* renamed from: t, reason: collision with root package name */
    public final float f11672t;

    /* renamed from: u, reason: collision with root package name */
    public final float f11673u;

    /* renamed from: v, reason: collision with root package name */
    public final List f11674v;

    /* renamed from: w, reason: collision with root package name */
    public final List f11675w;

    public C1016E(String str, float f5, float f6, float f7, float f8, float f9, float f10, float f11, List list, List list2) {
        this.f11666n = str;
        this.f11667o = f5;
        this.f11668p = f6;
        this.f11669q = f7;
        this.f11670r = f8;
        this.f11671s = f9;
        this.f11672t = f10;
        this.f11673u = f11;
        this.f11674v = list;
        this.f11675w = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C1016E)) {
            C1016E c1016e = (C1016E) obj;
            return C3.l.a(this.f11666n, c1016e.f11666n) && this.f11667o == c1016e.f11667o && this.f11668p == c1016e.f11668p && this.f11669q == c1016e.f11669q && this.f11670r == c1016e.f11670r && this.f11671s == c1016e.f11671s && this.f11672t == c1016e.f11672t && this.f11673u == c1016e.f11673u && C3.l.a(this.f11674v, c1016e.f11674v) && C3.l.a(this.f11675w, c1016e.f11675w);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11675w.hashCode() + AbstractC0703a.c(AbstractC0703a.a(this.f11673u, AbstractC0703a.a(this.f11672t, AbstractC0703a.a(this.f11671s, AbstractC0703a.a(this.f11670r, AbstractC0703a.a(this.f11669q, AbstractC0703a.a(this.f11668p, AbstractC0703a.a(this.f11667o, this.f11666n.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f11674v);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new S.h(this);
    }
}
