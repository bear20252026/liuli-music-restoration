package m3;

import N.C0346d;
import N.C0357i0;
import N3.AbstractC0419y;
import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public final class D1 extends androidx.lifecycle.O {

    /* renamed from: b, reason: collision with root package name */
    public final String f11940b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11941c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f11942d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f11943e;

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f11944f;

    /* renamed from: g, reason: collision with root package name */
    public final C0357i0 f11945g;

    /* renamed from: h, reason: collision with root package name */
    public final C0357i0 f11946h;

    /* renamed from: i, reason: collision with root package name */
    public final C0357i0 f11947i;

    /* renamed from: j, reason: collision with root package name */
    public final C0357i0 f11948j;

    /* renamed from: k, reason: collision with root package name */
    public List f11949k;

    public D1(String str, String str2) {
        this.f11940b = str;
        this.f11941c = str2;
        N.V v4 = N.V.f5595s;
        this.f11942d = C0346d.Q("", v4);
        this.f11943e = C0346d.Q("", v4);
        this.f11944f = C0346d.Q(null, v4);
        C1314v c1314v = C1314v.f13647n;
        this.f11945g = C0346d.Q(c1314v, v4);
        this.f11946h = C0346d.Q(0, v4);
        this.f11947i = C0346d.Q(Boolean.FALSE, v4);
        this.f11948j = C0346d.Q(null, v4);
        this.f11949k = c1314v;
        g(false);
    }

    public final boolean e() {
        return C3.l.a(this.f11940b, "netease") && f().size() < this.f11949k.size();
    }

    public final List f() {
        return (List) this.f11945g.getValue();
    }

    public final void g(boolean z4) {
        if (((Boolean) this.f11947i.getValue()).booleanValue()) {
            return;
        }
        i(true);
        this.f11948j.setValue(null);
        AbstractC0419y.s(androidx.lifecycle.J.l(this), null, null, new A1(this, z4, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(s3.InterfaceC1488d r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof m3.C1
            if (r0 == 0) goto L13
            r0 = r8
            m3.C1 r0 = (m3.C1) r0
            int r1 = r0.f11930s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11930s = r1
            goto L18
        L13:
            m3.C1 r0 = new m3.C1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f11928q
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f11930s
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.util.List r1 = r0.f11927p
            m3.D1 r2 = r0.f11926o
            m3.D1 r0 = r0.f11925n
            e3.d.a0(r8)
            goto L6b
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L35:
            e3.d.a0(r8)
            boolean r8 = r7.e()
            if (r8 == 0) goto L75
            java.util.List r8 = r7.f()
            com.liuli.music.data.source.SourceManager r2 = i3.ServiceLocator.j()
            com.liuli.music.data.source.NeteaseSource r2 = r2.getNetease()
            java.util.List r4 = r7.f11949k
            java.util.List r5 = r7.f()
            int r5 = r5.size()
            java.util.List r4 = p3.AbstractC1306n.k0(r4, r5)
            r0.f11925n = r7
            r0.f11926o = r7
            r0.f11927p = r8
            r0.f11930s = r3
            java.lang.Object r0 = r2.songDetails(r4, r0)
            if (r0 != r1) goto L67
            return r1
        L67:
            r2 = r7
            r1 = r8
            r8 = r0
            r0 = r2
        L6b:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r8 = p3.AbstractC1306n.x0(r1, r8)
            r2.j(r8)
            goto L76
        L75:
            r0 = r7
        L76:
            com.liuli.music.data.LibraryRepo r1 = i3.ServiceLocator.f()
            N.i0 r8 = r0.f11942d
            java.lang.Object r8 = r8.getValue()
            r2 = r8
            java.lang.String r2 = (java.lang.String) r2
            N.i0 r8 = r0.f11943e
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            r3 = 80
            java.lang.String r3 = K3.o.M0(r3, r8)
            java.util.List r4 = r0.f()
            N.i0 r8 = r0.f11944f
            java.lang.Object r8 = r8.getValue()
            r5 = r8
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = "网易云歌单"
            r1.createPlaylist(r2, r3, r4, r5, r6)
            java.util.List r8 = r0.f()
            int r8 = r8.size()
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.D1.h(s3.d):java.lang.Object");
    }

    public final void i(boolean z4) {
        this.f11947i.setValue(Boolean.valueOf(z4));
    }

    public final void j(List list) {
        C3.l.f(list, "<set-?>");
        this.f11945g.setValue(list);
    }
}
