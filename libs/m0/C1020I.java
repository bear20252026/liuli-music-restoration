package m0;

import f1.AbstractC0703a;
import g0.AbstractC0739p;
import g0.L;
import java.util.List;
import p.AbstractC1254i;

/* renamed from: m0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1020I extends AbstractC1018G {

    /* renamed from: A, reason: collision with root package name */
    public final float f11684A;

    /* renamed from: n, reason: collision with root package name */
    public final String f11685n;

    /* renamed from: o, reason: collision with root package name */
    public final List f11686o;

    /* renamed from: p, reason: collision with root package name */
    public final int f11687p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0739p f11688q;

    /* renamed from: r, reason: collision with root package name */
    public final float f11689r;

    /* renamed from: s, reason: collision with root package name */
    public final AbstractC0739p f11690s;

    /* renamed from: t, reason: collision with root package name */
    public final float f11691t;

    /* renamed from: u, reason: collision with root package name */
    public final float f11692u;

    /* renamed from: v, reason: collision with root package name */
    public final int f11693v;

    /* renamed from: w, reason: collision with root package name */
    public final int f11694w;

    /* renamed from: x, reason: collision with root package name */
    public final float f11695x;

    /* renamed from: y, reason: collision with root package name */
    public final float f11696y;

    /* renamed from: z, reason: collision with root package name */
    public final float f11697z;

    public C1020I(String str, List list, int i5, AbstractC0739p abstractC0739p, float f5, AbstractC0739p abstractC0739p2, float f6, float f7, int i6, int i7, float f8, float f9, float f10, float f11) {
        this.f11685n = str;
        this.f11686o = list;
        this.f11687p = i5;
        this.f11688q = abstractC0739p;
        this.f11689r = f5;
        this.f11690s = abstractC0739p2;
        this.f11691t = f6;
        this.f11692u = f7;
        this.f11693v = i6;
        this.f11694w = i7;
        this.f11695x = f8;
        this.f11696y = f9;
        this.f11697z = f10;
        this.f11684A = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1020I.class == obj.getClass()) {
            C1020I c1020i = (C1020I) obj;
            return C3.l.a(this.f11685n, c1020i.f11685n) && C3.l.a(this.f11688q, c1020i.f11688q) && this.f11689r == c1020i.f11689r && C3.l.a(this.f11690s, c1020i.f11690s) && this.f11691t == c1020i.f11691t && this.f11692u == c1020i.f11692u && L.s(this.f11693v, c1020i.f11693v) && L.t(this.f11694w, c1020i.f11694w) && this.f11695x == c1020i.f11695x && this.f11696y == c1020i.f11696y && this.f11697z == c1020i.f11697z && this.f11684A == c1020i.f11684A && this.f11687p == c1020i.f11687p && C3.l.a(this.f11686o, c1020i.f11686o);
        }
        return false;
    }

    public final int hashCode() {
        int c5 = AbstractC0703a.c(this.f11685n.hashCode() * 31, 31, this.f11686o);
        AbstractC0739p abstractC0739p = this.f11688q;
        int a5 = AbstractC0703a.a(this.f11689r, (c5 + (abstractC0739p != null ? abstractC0739p.hashCode() : 0)) * 31, 31);
        AbstractC0739p abstractC0739p2 = this.f11690s;
        return Integer.hashCode(this.f11687p) + AbstractC0703a.a(this.f11684A, AbstractC0703a.a(this.f11697z, AbstractC0703a.a(this.f11696y, AbstractC0703a.a(this.f11695x, AbstractC1254i.a(this.f11694w, AbstractC1254i.a(this.f11693v, AbstractC0703a.a(this.f11692u, AbstractC0703a.a(this.f11691t, (a5 + (abstractC0739p2 != null ? abstractC0739p2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
