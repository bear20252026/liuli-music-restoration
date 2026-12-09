package m0;

import android.graphics.Path;
import g0.AbstractC0739p;
import g0.C0732i;
import g0.C0733j;
import g0.L;
import i0.C0815h;
import i0.InterfaceC0811d;
import java.util.List;
import p3.AbstractC1291E;
import p3.C1314v;

/* renamed from: m0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1027g extends AbstractC1013B {

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0739p f11754b;

    /* renamed from: c, reason: collision with root package name */
    public float f11755c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public List f11756d;

    /* renamed from: e, reason: collision with root package name */
    public float f11757e;

    /* renamed from: f, reason: collision with root package name */
    public float f11758f;

    /* renamed from: g, reason: collision with root package name */
    public AbstractC0739p f11759g;

    /* renamed from: h, reason: collision with root package name */
    public int f11760h;

    /* renamed from: i, reason: collision with root package name */
    public int f11761i;

    /* renamed from: j, reason: collision with root package name */
    public float f11762j;

    /* renamed from: k, reason: collision with root package name */
    public float f11763k;

    /* renamed from: l, reason: collision with root package name */
    public float f11764l;

    /* renamed from: m, reason: collision with root package name */
    public float f11765m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11766n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11767o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11768p;

    /* renamed from: q, reason: collision with root package name */
    public C0815h f11769q;

    /* renamed from: r, reason: collision with root package name */
    public final C0732i f11770r;

    /* renamed from: s, reason: collision with root package name */
    public C0732i f11771s;

    /* renamed from: t, reason: collision with root package name */
    public final o3.g f11772t;

    public C1027g() {
        int i5 = AbstractC1017F.f11676a;
        this.f11756d = C1314v.f13647n;
        this.f11757e = 1.0f;
        this.f11760h = 0;
        this.f11761i = 0;
        this.f11762j = 4.0f;
        this.f11764l = 1.0f;
        this.f11766n = true;
        this.f11767o = true;
        C0732i h5 = L.h();
        this.f11770r = h5;
        this.f11771s = h5;
        this.f11772t = AbstractC1291E.t(o3.h.f13143o, C1026f.f11751p);
    }

    @Override // m0.AbstractC1013B
    public final void a(InterfaceC0811d interfaceC0811d) {
        if (this.f11766n) {
            AbstractC1021a.d(this.f11756d, this.f11770r);
            e();
        } else if (this.f11768p) {
            e();
        }
        this.f11766n = false;
        this.f11768p = false;
        AbstractC0739p abstractC0739p = this.f11754b;
        if (abstractC0739p != null) {
            InterfaceC0811d.y(interfaceC0811d, this.f11771s, abstractC0739p, this.f11755c, null, 56);
        }
        AbstractC0739p abstractC0739p2 = this.f11759g;
        if (abstractC0739p2 != null) {
            C0815h c0815h = this.f11769q;
            if (this.f11767o || c0815h == null) {
                c0815h = new C0815h(this.f11758f, this.f11762j, this.f11760h, this.f11761i, 16);
                this.f11769q = c0815h;
                this.f11767o = false;
            }
            InterfaceC0811d.y(interfaceC0811d, this.f11771s, abstractC0739p2, this.f11757e, c0815h, 48);
        }
    }

    public final void e() {
        Path path;
        float f5 = this.f11763k;
        C0732i c0732i = this.f11770r;
        if (f5 == 0.0f && this.f11764l == 1.0f) {
            this.f11771s = c0732i;
            return;
        }
        if (C3.l.a(this.f11771s, c0732i)) {
            this.f11771s = L.h();
        } else {
            int i5 = this.f11771s.f9667a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f11771s.f9667a.rewind();
            this.f11771s.g(i5);
        }
        o3.g gVar = this.f11772t;
        C0733j c0733j = (C0733j) gVar.getValue();
        if (c0732i != null) {
            c0733j.getClass();
            path = c0732i.f9667a;
        } else {
            path = null;
        }
        c0733j.f9670a.setPath(path, false);
        float length = ((C0733j) gVar.getValue()).f9670a.getLength();
        float f6 = this.f11763k;
        float f7 = this.f11765m;
        float f8 = ((f6 + f7) % 1.0f) * length;
        float f9 = ((this.f11764l + f7) % 1.0f) * length;
        if (f8 <= f9) {
            ((C0733j) gVar.getValue()).a(f8, f9, this.f11771s);
        } else {
            ((C0733j) gVar.getValue()).a(f8, length, this.f11771s);
            ((C0733j) gVar.getValue()).a(0.0f, f9, this.f11771s);
        }
    }

    public final String toString() {
        return this.f11770r.toString();
    }
}
