package m0;

import N.C0346d;
import N.C0357i0;
import N.V;
import f0.C0702f;
import g0.C0735l;
import i0.InterfaceC0811d;

/* renamed from: m0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1015D extends AbstractC1013B {

    /* renamed from: b, reason: collision with root package name */
    public final C1022b f11654b;

    /* renamed from: c, reason: collision with root package name */
    public String f11655c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11656d;

    /* renamed from: e, reason: collision with root package name */
    public final i4.k f11657e;

    /* renamed from: f, reason: collision with root package name */
    public B3.a f11658f;

    /* renamed from: g, reason: collision with root package name */
    public final C0357i0 f11659g;

    /* renamed from: h, reason: collision with root package name */
    public C0735l f11660h;

    /* renamed from: i, reason: collision with root package name */
    public final C0357i0 f11661i;

    /* renamed from: j, reason: collision with root package name */
    public long f11662j;

    /* renamed from: k, reason: collision with root package name */
    public float f11663k;

    /* renamed from: l, reason: collision with root package name */
    public float f11664l;

    /* renamed from: m, reason: collision with root package name */
    public final C1014C f11665m;

    public C1015D(C1022b c1022b) {
        this.f11654b = c1022b;
        c1022b.f11707i = new C1014C(this, 0);
        this.f11655c = "";
        this.f11656d = true;
        this.f11657e = new i4.k();
        this.f11658f = C1026f.f11752q;
        V v4 = V.f5595s;
        this.f11659g = C0346d.Q(null, v4);
        this.f11661i = C0346d.Q(new C0702f(0L), v4);
        this.f11662j = 9205357640488583168L;
        this.f11663k = 1.0f;
        this.f11664l = 1.0f;
        this.f11665m = new C1014C(this, 1);
    }

    @Override // m0.AbstractC1013B
    public final void a(InterfaceC0811d interfaceC0811d) {
        e(interfaceC0811d, 1.0f, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(i0.InterfaceC0811d r29, float r30, g0.C0735l r31) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.C1015D.e(i0.d, float, g0.l):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f11655c);
        sb.append("\n\tviewportWidth: ");
        C0357i0 c0357i0 = this.f11661i;
        sb.append(C0702f.d(((C0702f) c0357i0.getValue()).f9529a));
        sb.append("\n\tviewportHeight: ");
        sb.append(C0702f.b(((C0702f) c0357i0.getValue()).f9529a));
        sb.append("\n");
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
