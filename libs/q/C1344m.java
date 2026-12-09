package q;

import N.C0346d;
import N.C0357i0;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0702f;
import s0.C1481p;

/* renamed from: q.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1344m implements u0 {

    /* renamed from: n, reason: collision with root package name */
    public C0699c f13824n;

    /* renamed from: o, reason: collision with root package name */
    public final C1321E f13825o;

    /* renamed from: p, reason: collision with root package name */
    public final C0357i0 f13826p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f13827q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13828r;

    /* renamed from: s, reason: collision with root package name */
    public long f13829s;

    /* renamed from: t, reason: collision with root package name */
    public C1481p f13830t;

    /* renamed from: u, reason: collision with root package name */
    public final Z.o f13831u;

    public C1344m(Context context, s0 s0Var) {
        C1321E c1321e = new C1321E(context, g0.L.G(s0Var.f13891a));
        this.f13825o = c1321e;
        o3.z zVar = o3.z.f13166a;
        this.f13826p = C0346d.Q(zVar, N.V.f5592p);
        this.f13827q = true;
        this.f13829s = 0L;
        this.f13831u = s0.v.a(Z.l.f7932b, zVar, new C1343l(this, null)).i(Build.VERSION.SDK_INT >= 31 ? new C1320D(this, c1321e) : new C1320D(this, c1321e, s0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0258 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0245  */
    @Override // q.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(long r18, int r20, r.C1370d r21) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.C1344m.a(long, int, r.d):long");
    }

    @Override // q.u0
    public final boolean b() {
        C1321E c1321e = this.f13825o;
        EdgeEffect edgeEffect = c1321e.f13673d;
        C1345n c1345n = C1345n.f13842a;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c1345n.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = c1321e.f13674e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c1345n.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = c1321e.f13675f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? c1345n.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = c1321e.f13676g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? c1345n.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final void c() {
        boolean z4;
        C1321E c1321e = this.f13825o;
        EdgeEffect edgeEffect = c1321e.f13673d;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z4 = edgeEffect.isFinished();
        } else {
            z4 = false;
        }
        EdgeEffect edgeEffect2 = c1321e.f13674e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z4 = edgeEffect2.isFinished() || z4;
        }
        EdgeEffect edgeEffect3 = c1321e.f13675f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z4 = edgeEffect3.isFinished() || z4;
        }
        EdgeEffect edgeEffect4 = c1321e.f13676g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z4 = edgeEffect4.isFinished() || z4;
        }
        if (z4) {
            g();
        }
    }

    public final long d() {
        C0699c c0699c = this.f13824n;
        long t4 = c0699c != null ? c0699c.f9515a : AbstractC0691c.t(this.f13829s);
        return e3.d.r(C0699c.d(t4) / C0702f.d(this.f13829s), C0699c.e(t4) / C0702f.b(this.f13829s));
    }

    @Override // q.u0
    public final Z.o e() {
        return this.f13831u;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // q.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(long r18, s.D0 r20, s3.InterfaceC1488d r21) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q.C1344m.f(long, s.D0, s3.d):java.lang.Object");
    }

    public final void g() {
        if (this.f13827q) {
            this.f13826p.setValue(o3.z.f13166a);
        }
    }

    public final float h(long j5) {
        float d5 = C0699c.d(d());
        float e5 = C0699c.e(j5) / C0702f.b(this.f13829s);
        EdgeEffect b5 = this.f13825o.b();
        float f5 = -e5;
        float f6 = 1 - d5;
        int i5 = Build.VERSION.SDK_INT;
        C1345n c1345n = C1345n.f13842a;
        if (i5 >= 31) {
            f5 = c1345n.c(b5, f5, f6);
        } else {
            b5.onPull(f5, f6);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c1345n.b(b5) : 0.0f) == 0.0f ? C0702f.b(this.f13829s) * (-f5) : C0699c.e(j5);
    }

    public final float i(long j5) {
        float e5 = C0699c.e(d());
        float d5 = C0699c.d(j5) / C0702f.d(this.f13829s);
        EdgeEffect c5 = this.f13825o.c();
        float f5 = 1 - e5;
        int i5 = Build.VERSION.SDK_INT;
        C1345n c1345n = C1345n.f13842a;
        if (i5 >= 31) {
            d5 = c1345n.c(c5, d5, f5);
        } else {
            c5.onPull(d5, f5);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c1345n.b(c5) : 0.0f) == 0.0f ? C0702f.d(this.f13829s) * d5 : C0699c.d(j5);
    }

    public final float j(long j5) {
        float e5 = C0699c.e(d());
        float d5 = C0699c.d(j5) / C0702f.d(this.f13829s);
        EdgeEffect d6 = this.f13825o.d();
        float f5 = -d5;
        int i5 = Build.VERSION.SDK_INT;
        C1345n c1345n = C1345n.f13842a;
        if (i5 >= 31) {
            f5 = c1345n.c(d6, f5, e5);
        } else {
            d6.onPull(f5, e5);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c1345n.b(d6) : 0.0f) == 0.0f ? C0702f.d(this.f13829s) * (-f5) : C0699c.d(j5);
    }

    public final float k(long j5) {
        float d5 = C0699c.d(d());
        float e5 = C0699c.e(j5) / C0702f.b(this.f13829s);
        EdgeEffect e6 = this.f13825o.e();
        int i5 = Build.VERSION.SDK_INT;
        C1345n c1345n = C1345n.f13842a;
        if (i5 >= 31) {
            e5 = c1345n.c(e6, e5, d5);
        } else {
            e6.onPull(e5, d5);
        }
        return (Build.VERSION.SDK_INT >= 31 ? c1345n.b(e6) : 0.0f) == 0.0f ? C0702f.b(this.f13829s) * e5 : C0699c.e(j5);
    }

    public final void l(long j5) {
        boolean a5 = C0702f.a(this.f13829s, 0L);
        boolean z4 = !C0702f.a(j5, this.f13829s);
        this.f13829s = j5;
        if (z4) {
            long d5 = q0.c.d(E3.a.g0(C0702f.d(j5)), E3.a.g0(C0702f.b(j5)));
            C1321E c1321e = this.f13825o;
            c1321e.f13672c = d5;
            EdgeEffect edgeEffect = c1321e.f13673d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (d5 >> 32), (int) (d5 & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c1321e.f13674e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (d5 >> 32), (int) (d5 & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c1321e.f13675f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (d5 & 4294967295L), (int) (d5 >> 32));
            }
            EdgeEffect edgeEffect4 = c1321e.f13676g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (d5 & 4294967295L), (int) (d5 >> 32));
            }
            EdgeEffect edgeEffect5 = c1321e.f13677h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (d5 >> 32), (int) (d5 & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c1321e.f13678i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (d5 >> 32), (int) (d5 & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c1321e.f13679j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (d5 & 4294967295L), (int) (d5 >> 32));
            }
            EdgeEffect edgeEffect8 = c1321e.f13680k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (d5 & 4294967295L), (int) (d5 >> 32));
            }
        }
        if (a5 || !z4) {
            return;
        }
        g();
        c();
    }
}
