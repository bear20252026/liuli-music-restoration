package w2;

import D1.Q;
import Q1.I;

/* loaded from: classes.dex */
public final class m implements InterfaceC1677h {

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f16335l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final C1664C f16336a;

    /* renamed from: b, reason: collision with root package name */
    public final x1.r f16337b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f16338c = new boolean[4];

    /* renamed from: d, reason: collision with root package name */
    public final k f16339d;

    /* renamed from: e, reason: collision with root package name */
    public final Q f16340e;

    /* renamed from: f, reason: collision with root package name */
    public l f16341f;

    /* renamed from: g, reason: collision with root package name */
    public long f16342g;

    /* renamed from: h, reason: collision with root package name */
    public String f16343h;

    /* renamed from: i, reason: collision with root package name */
    public I f16344i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f16345j;

    /* renamed from: k, reason: collision with root package name */
    public long f16346k;

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, w2.k] */
    public m(C1664C c1664c) {
        this.f16336a = c1664c;
        ?? obj = new Object();
        obj.f16326e = new byte[128];
        this.f16339d = obj;
        this.f16346k = -9223372036854775807L;
        this.f16340e = new Q(178);
        this.f16337b = new x1.r();
    }

    @Override // w2.InterfaceC1677h
    public final void a() {
        y1.g.a(this.f16338c);
        k kVar = this.f16339d;
        kVar.f16322a = false;
        kVar.f16324c = 0;
        kVar.f16323b = 0;
        l lVar = this.f16341f;
        if (lVar != null) {
            lVar.f16328b = false;
            lVar.f16329c = false;
            lVar.f16330d = false;
            lVar.f16331e = -1;
        }
        Q q5 = this.f16340e;
        if (q5 != null) {
            q5.d();
        }
        this.f16342g = 0L;
        this.f16346k = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0139  */
    @Override // w2.InterfaceC1677h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.r r19) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.m.c(x1.r):void");
    }

    @Override // w2.InterfaceC1677h
    public final void d(boolean z4) {
        x1.c.j(this.f16341f);
        if (z4) {
            this.f16341f.b(0, this.f16342g, this.f16345j);
            l lVar = this.f16341f;
            lVar.f16328b = false;
            lVar.f16329c = false;
            lVar.f16330d = false;
            lVar.f16331e = -1;
        }
    }

    @Override // w2.InterfaceC1677h
    public final void e(Q1.q qVar, C1668G c1668g) {
        c1668g.a();
        c1668g.b();
        this.f16343h = c1668g.f16220e;
        c1668g.b();
        I z4 = qVar.z(c1668g.f16219d, 2);
        this.f16344i = z4;
        this.f16341f = new l(z4);
        C1664C c1664c = this.f16336a;
        if (c1664c != null) {
            c1664c.b(qVar, c1668g);
        }
    }

    @Override // w2.InterfaceC1677h
    public final void f(long j5, int i5) {
        this.f16346k = j5;
    }
}
