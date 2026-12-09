package k2;

import Q1.AbstractC0430b;

/* renamed from: k2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0880c {

    /* renamed from: a, reason: collision with root package name */
    public final int f10544a;

    /* renamed from: b, reason: collision with root package name */
    public int f10545b;

    /* renamed from: c, reason: collision with root package name */
    public int f10546c;

    /* renamed from: d, reason: collision with root package name */
    public long f10547d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f10548e;

    /* renamed from: f, reason: collision with root package name */
    public final x1.r f10549f;

    /* renamed from: g, reason: collision with root package name */
    public final x1.r f10550g;

    /* renamed from: h, reason: collision with root package name */
    public int f10551h;

    /* renamed from: i, reason: collision with root package name */
    public int f10552i;

    public C0880c(x1.r rVar, x1.r rVar2, boolean z4) {
        this.f10550g = rVar;
        this.f10549f = rVar2;
        this.f10548e = z4;
        rVar2.G(12);
        this.f10544a = rVar2.y();
        rVar.G(12);
        this.f10552i = rVar.y();
        AbstractC0430b.c("first_chunk must be 1", rVar.g() == 1);
        this.f10545b = -1;
    }

    public final boolean a() {
        int i5 = this.f10545b + 1;
        this.f10545b = i5;
        if (i5 == this.f10544a) {
            return false;
        }
        boolean z4 = this.f10548e;
        x1.r rVar = this.f10549f;
        this.f10547d = z4 ? rVar.z() : rVar.w();
        if (this.f10545b == this.f10551h) {
            x1.r rVar2 = this.f10550g;
            this.f10546c = rVar2.y();
            rVar2.H(4);
            int i6 = this.f10552i - 1;
            this.f10552i = i6;
            this.f10551h = i6 > 0 ? rVar2.y() - 1 : -1;
        }
        return true;
    }
}
