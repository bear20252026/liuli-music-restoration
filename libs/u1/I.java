package u1;

import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f14971A;

    /* renamed from: B, reason: collision with root package name */
    public Integer f14972B;

    /* renamed from: C, reason: collision with root package name */
    public Integer f14973C;

    /* renamed from: D, reason: collision with root package name */
    public CharSequence f14974D;

    /* renamed from: E, reason: collision with root package name */
    public CharSequence f14975E;

    /* renamed from: F, reason: collision with root package name */
    public CharSequence f14976F;

    /* renamed from: G, reason: collision with root package name */
    public Integer f14977G;
    public Bundle H;

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f14978a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f14979b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f14980c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f14981d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f14982e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f14983f;

    /* renamed from: g, reason: collision with root package name */
    public CharSequence f14984g;

    /* renamed from: h, reason: collision with root package name */
    public Long f14985h;

    /* renamed from: i, reason: collision with root package name */
    public Y f14986i;

    /* renamed from: j, reason: collision with root package name */
    public Y f14987j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f14988k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f14989l;

    /* renamed from: m, reason: collision with root package name */
    public Uri f14990m;

    /* renamed from: n, reason: collision with root package name */
    public Integer f14991n;

    /* renamed from: o, reason: collision with root package name */
    public Integer f14992o;

    /* renamed from: p, reason: collision with root package name */
    public Integer f14993p;

    /* renamed from: q, reason: collision with root package name */
    public Boolean f14994q;

    /* renamed from: r, reason: collision with root package name */
    public Boolean f14995r;

    /* renamed from: s, reason: collision with root package name */
    public Integer f14996s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f14997t;

    /* renamed from: u, reason: collision with root package name */
    public Integer f14998u;

    /* renamed from: v, reason: collision with root package name */
    public Integer f14999v;

    /* renamed from: w, reason: collision with root package name */
    public Integer f15000w;

    /* renamed from: x, reason: collision with root package name */
    public Integer f15001x;

    /* renamed from: y, reason: collision with root package name */
    public CharSequence f15002y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f15003z;

    public final J a() {
        return new J(this);
    }

    public final void b(byte[] bArr, int i5) {
        if (this.f14988k != null) {
            Integer valueOf = Integer.valueOf(i5);
            int i6 = x1.y.f16720a;
            if (!valueOf.equals(3) && x1.y.a(this.f14989l, 3)) {
                return;
            }
        }
        this.f14988k = (byte[]) bArr.clone();
        this.f14989l = Integer.valueOf(i5);
    }

    public final void c(CharSequence charSequence) {
        this.f14981d = charSequence;
    }

    public final void d(CharSequence charSequence) {
        this.f14980c = charSequence;
    }

    public final void e(CharSequence charSequence) {
        this.f14979b = charSequence;
    }

    public final void f(byte[] bArr, Integer num) {
        this.f14988k = bArr == null ? null : (byte[]) bArr.clone();
        this.f14989l = num;
    }

    public final void g(CharSequence charSequence) {
        this.f15003z = charSequence;
    }

    public final void h(CharSequence charSequence) {
        this.f14971A = charSequence;
    }

    public final void i(Long l5) {
        x1.c.d(l5 == null || l5.longValue() >= 0);
        this.f14985h = l5;
    }

    public final void j(CharSequence charSequence) {
        this.f14974D = charSequence;
    }

    public final void k(Integer num) {
        this.f14998u = num;
    }

    public final void l(Integer num) {
        this.f14997t = num;
    }

    public final void m(Integer num) {
        this.f14996s = num;
    }

    public final void n(Integer num) {
        this.f15001x = num;
    }

    public final void o(Integer num) {
        this.f15000w = num;
    }

    public final void p(Integer num) {
        this.f14999v = num;
    }

    public final void q(CharSequence charSequence) {
        this.f14978a = charSequence;
    }

    public final void r(Integer num) {
        this.f14992o = num;
    }

    public final void s(Integer num) {
        this.f14991n = num;
    }

    public final void t(CharSequence charSequence) {
        this.f15002y = charSequence;
    }
}
