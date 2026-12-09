package J;

import N.C0346d;
import N.C0357i0;
import N.InterfaceC0341a0;
import N.U0;
import N.V;
import N.z0;
import android.view.ViewGroup;
import g0.AbstractC0727d;
import g0.C0743u;
import java.util.LinkedHashMap;

/* renamed from: J.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0216a extends u implements z0, s {

    /* renamed from: p, reason: collision with root package name */
    public final boolean f3262p;

    /* renamed from: q, reason: collision with root package name */
    public final float f3263q;

    /* renamed from: r, reason: collision with root package name */
    public final U0 f3264r;

    /* renamed from: s, reason: collision with root package name */
    public final U0 f3265s;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f3266t;

    /* renamed from: u, reason: collision with root package name */
    public r f3267u;

    /* renamed from: v, reason: collision with root package name */
    public final C0357i0 f3268v;

    /* renamed from: w, reason: collision with root package name */
    public final C0357i0 f3269w;

    /* renamed from: x, reason: collision with root package name */
    public long f3270x;

    /* renamed from: y, reason: collision with root package name */
    public int f3271y;

    /* renamed from: z, reason: collision with root package name */
    public final A.b f3272z;

    public C0216a(boolean z4, float f5, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, ViewGroup viewGroup) {
        super(interfaceC0341a02, z4);
        this.f3262p = z4;
        this.f3263q = f5;
        this.f3264r = interfaceC0341a0;
        this.f3265s = interfaceC0341a02;
        this.f3266t = viewGroup;
        V v4 = V.f5595s;
        this.f3268v = C0346d.Q(null, v4);
        this.f3269w = C0346d.Q(Boolean.TRUE, v4);
        this.f3270x = 0L;
        this.f3271y = -1;
        this.f3272z = new A.b(11, this);
    }

    @Override // N.z0
    public final void a() {
    }

    @Override // N.z0
    public final void b() {
        r rVar = this.f3267u;
        if (rVar != null) {
            p0();
            E.v vVar = rVar.f3323q;
            t tVar = (t) ((LinkedHashMap) vVar.f1834o).get(this);
            if (tVar != null) {
                tVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) vVar.f1834o;
                t tVar2 = (t) linkedHashMap.get(this);
                if (tVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f3322p.add(tVar);
            }
        }
    }

    @Override // q.Y
    public final void c(y0.F f5) {
        int Q4;
        float B4;
        this.f3270x = f5.f16988n.d();
        float f6 = this.f3263q;
        if (Float.isNaN(f6)) {
            Q4 = E3.a.g0(q.a(f5, this.f3262p, f5.f16988n.d()));
        } else {
            Q4 = f5.f16988n.Q(f6);
        }
        this.f3271y = Q4;
        long j5 = ((C0743u) this.f3264r.getValue()).f9689a;
        float f7 = ((h) this.f3265s.getValue()).f3291d;
        f5.b();
        if (Float.isNaN(f6)) {
            B4 = q.a(f5, this.f3332n, f5.f16988n.d());
        } else {
            B4 = f5.B(f6);
        }
        this.f3333o.a(f5, B4, j5);
        g0.r I = f5.f16988n.f9974o.I();
        ((Boolean) this.f3269w.getValue()).booleanValue();
        t tVar = (t) this.f3268v.getValue();
        if (tVar != null) {
            tVar.e(f5.f16988n.d(), j5, f7);
            tVar.draw(AbstractC0727d.a(I));
        }
    }

    @Override // N.z0
    public final void d() {
        r rVar = this.f3267u;
        if (rVar != null) {
            p0();
            E.v vVar = rVar.f3323q;
            t tVar = (t) ((LinkedHashMap) vVar.f1834o).get(this);
            if (tVar != null) {
                tVar.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) vVar.f1834o;
                t tVar2 = (t) linkedHashMap.get(this);
                if (tVar2 != null) {
                }
                linkedHashMap.remove(this);
                rVar.f3322p.add(tVar);
            }
        }
    }

    @Override // J.s
    public final void p0() {
        this.f3268v.setValue(null);
    }
}
