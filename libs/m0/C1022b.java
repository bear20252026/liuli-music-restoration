package m0;

import B2.b0;
import f1.AbstractC0703a;
import g0.AbstractC0739p;
import g0.C0732i;
import g0.C0743u;
import g0.L;
import g0.U;
import h1.C0792h;
import i0.InterfaceC0811d;
import java.util.ArrayList;
import java.util.List;
import p3.C1314v;

/* renamed from: m0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1022b extends AbstractC1013B {

    /* renamed from: b, reason: collision with root package name */
    public float[] f11700b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f11701c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f11702d = true;

    /* renamed from: e, reason: collision with root package name */
    public long f11703e = C0743u.f9687g;

    /* renamed from: f, reason: collision with root package name */
    public List f11704f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11705g;

    /* renamed from: h, reason: collision with root package name */
    public C0732i f11706h;

    /* renamed from: i, reason: collision with root package name */
    public B3.c f11707i;

    /* renamed from: j, reason: collision with root package name */
    public final b0 f11708j;

    /* renamed from: k, reason: collision with root package name */
    public String f11709k;

    /* renamed from: l, reason: collision with root package name */
    public float f11710l;

    /* renamed from: m, reason: collision with root package name */
    public float f11711m;

    /* renamed from: n, reason: collision with root package name */
    public float f11712n;

    /* renamed from: o, reason: collision with root package name */
    public float f11713o;

    /* renamed from: p, reason: collision with root package name */
    public float f11714p;

    /* renamed from: q, reason: collision with root package name */
    public float f11715q;

    /* renamed from: r, reason: collision with root package name */
    public float f11716r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f11717s;

    public C1022b() {
        int i5 = AbstractC1017F.f11676a;
        this.f11704f = C1314v.f13647n;
        this.f11705g = true;
        this.f11708j = new b0(22, this);
        this.f11709k = "";
        this.f11713o = 1.0f;
        this.f11714p = 1.0f;
        this.f11717s = true;
    }

    @Override // m0.AbstractC1013B
    public final void a(InterfaceC0811d interfaceC0811d) {
        if (this.f11717s) {
            float[] fArr = this.f11700b;
            if (fArr == null) {
                fArr = g0.E.a();
                this.f11700b = fArr;
            } else {
                g0.E.d(fArr);
            }
            g0.E.h(this.f11715q + this.f11711m, this.f11716r + this.f11712n, 0.0f, fArr);
            g0.E.e(fArr, this.f11710l);
            g0.E.f(this.f11713o, this.f11714p, 1.0f, fArr);
            g0.E.h(-this.f11711m, -this.f11712n, 0.0f, fArr);
            this.f11717s = false;
        }
        if (this.f11705g) {
            if (!this.f11704f.isEmpty()) {
                C0732i c0732i = this.f11706h;
                if (c0732i == null) {
                    c0732i = L.h();
                    this.f11706h = c0732i;
                }
                AbstractC1021a.d(this.f11704f, c0732i);
            }
            this.f11705g = false;
        }
        B2.C H = interfaceC0811d.H();
        long P4 = H.P();
        H.I().n();
        try {
            C0792h c0792h = (C0792h) H.f450o;
            float[] fArr2 = this.f11700b;
            if (fArr2 != null) {
                ((B2.C) c0792h.f9926o).I().r(fArr2);
            }
            C0732i c0732i2 = this.f11706h;
            if ((!this.f11704f.isEmpty()) && c0732i2 != null) {
                ((B2.C) c0792h.f9926o).I().h(c0732i2, 1);
            }
            ArrayList arrayList = this.f11701c;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((AbstractC1013B) arrayList.get(i5)).a(interfaceC0811d);
            }
        } finally {
            AbstractC0703a.o(H, P4);
        }
    }

    @Override // m0.AbstractC1013B
    public final B3.c b() {
        return this.f11707i;
    }

    @Override // m0.AbstractC1013B
    public final void d(b0 b0Var) {
        this.f11707i = b0Var;
    }

    public final void e(int i5, AbstractC1013B abstractC1013B) {
        ArrayList arrayList = this.f11701c;
        if (i5 < arrayList.size()) {
            arrayList.set(i5, abstractC1013B);
        } else {
            arrayList.add(abstractC1013B);
        }
        g(abstractC1013B);
        abstractC1013B.d(this.f11708j);
        c();
    }

    public final void f(long j5) {
        if (this.f11702d && j5 != 16) {
            long j6 = this.f11703e;
            if (j6 == 16) {
                this.f11703e = j5;
                return;
            }
            int i5 = AbstractC1017F.f11676a;
            if (C0743u.i(j6) == C0743u.i(j5) && C0743u.h(j6) == C0743u.h(j5) && C0743u.f(j6) == C0743u.f(j5)) {
                return;
            }
            this.f11702d = false;
            this.f11703e = C0743u.f9687g;
        }
    }

    public final void g(AbstractC1013B abstractC1013B) {
        if (!(abstractC1013B instanceof C1027g)) {
            if (abstractC1013B instanceof C1022b) {
                C1022b c1022b = (C1022b) abstractC1013B;
                if (c1022b.f11702d && this.f11702d) {
                    f(c1022b.f11703e);
                    return;
                } else {
                    this.f11702d = false;
                    this.f11703e = C0743u.f9687g;
                    return;
                }
            }
            return;
        }
        C1027g c1027g = (C1027g) abstractC1013B;
        AbstractC0739p abstractC0739p = c1027g.f11754b;
        if (this.f11702d && abstractC0739p != null) {
            if (abstractC0739p instanceof U) {
                f(((U) abstractC0739p).f9647a);
            } else {
                this.f11702d = false;
                this.f11703e = C0743u.f9687g;
            }
        }
        AbstractC0739p abstractC0739p2 = c1027g.f11759g;
        if (this.f11702d && abstractC0739p2 != null) {
            if (abstractC0739p2 instanceof U) {
                f(((U) abstractC0739p2).f9647a);
            } else {
                this.f11702d = false;
                this.f11703e = C0743u.f9687g;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f11709k);
        ArrayList arrayList = this.f11701c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC1013B abstractC1013B = (AbstractC1013B) arrayList.get(i5);
            sb.append("\t");
            sb.append(abstractC1013B.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
