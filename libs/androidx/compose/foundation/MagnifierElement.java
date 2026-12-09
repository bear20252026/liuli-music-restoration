package androidx.compose.foundation;

import C3.l;
import F0.r;
import F0.t;
import Z.n;
import android.view.View;
import f1.AbstractC0703a;
import q.AbstractC1336g0;
import q.C1334f0;
import q.w0;
import y0.AbstractC1753f;
import y0.Q;

/* loaded from: classes.dex */
public final class MagnifierElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final B3.c f8267b;

    /* renamed from: c, reason: collision with root package name */
    public final B3.c f8268c;

    /* renamed from: d, reason: collision with root package name */
    public final B3.c f8269d;

    /* renamed from: e, reason: collision with root package name */
    public final float f8270e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8271f;

    /* renamed from: g, reason: collision with root package name */
    public final long f8272g;

    /* renamed from: h, reason: collision with root package name */
    public final float f8273h;

    /* renamed from: i, reason: collision with root package name */
    public final float f8274i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f8275j;

    /* renamed from: k, reason: collision with root package name */
    public final w0 f8276k;

    public MagnifierElement(r rVar, B3.c cVar, B3.c cVar2, float f5, boolean z4, long j5, float f6, float f7, boolean z5, w0 w0Var) {
        this.f8267b = rVar;
        this.f8268c = cVar;
        this.f8269d = cVar2;
        this.f8270e = f5;
        this.f8271f = z4;
        this.f8272g = j5;
        this.f8273h = f6;
        this.f8274i = f7;
        this.f8275j = z5;
        this.f8276k = w0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        MagnifierElement magnifierElement = (MagnifierElement) obj;
        return this.f8267b == magnifierElement.f8267b && this.f8268c == magnifierElement.f8268c && this.f8270e == magnifierElement.f8270e && this.f8271f == magnifierElement.f8271f && this.f8272g == magnifierElement.f8272g && T0.e.a(this.f8273h, magnifierElement.f8273h) && T0.e.a(this.f8274i, magnifierElement.f8274i) && this.f8275j == magnifierElement.f8275j && this.f8269d == magnifierElement.f8269d && l.a(this.f8276k, magnifierElement.f8276k);
    }

    public final int hashCode() {
        int hashCode = this.f8267b.hashCode() * 31;
        B3.c cVar = this.f8268c;
        int d5 = AbstractC0703a.d(AbstractC0703a.a(this.f8274i, AbstractC0703a.a(this.f8273h, AbstractC0703a.b(AbstractC0703a.d(AbstractC0703a.a(this.f8270e, (hashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f8271f), 31, this.f8272g), 31), 31), 31, this.f8275j);
        B3.c cVar2 = this.f8269d;
        return this.f8276k.hashCode() + ((d5 + (cVar2 != null ? cVar2.hashCode() : 0)) * 31);
    }

    @Override // y0.Q
    public final n j() {
        return new C1334f0((r) this.f8267b, this.f8268c, this.f8269d, this.f8270e, this.f8271f, this.f8272g, this.f8273h, this.f8274i, this.f8275j, this.f8276k);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1334f0 c1334f0 = (C1334f0) nVar;
        float f5 = c1334f0.f13782D;
        long j5 = c1334f0.f13784F;
        float f6 = c1334f0.f13785G;
        boolean z4 = c1334f0.f13783E;
        float f7 = c1334f0.H;
        boolean z5 = c1334f0.I;
        w0 w0Var = c1334f0.f13786J;
        View view = c1334f0.f13787K;
        T0.b bVar = c1334f0.f13788L;
        c1334f0.f13779A = this.f8267b;
        c1334f0.f13780B = this.f8268c;
        float f8 = this.f8270e;
        c1334f0.f13782D = f8;
        boolean z6 = this.f8271f;
        c1334f0.f13783E = z6;
        long j6 = this.f8272g;
        c1334f0.f13784F = j6;
        float f9 = this.f8273h;
        c1334f0.f13785G = f9;
        float f10 = this.f8274i;
        c1334f0.H = f10;
        boolean z7 = this.f8275j;
        c1334f0.I = z7;
        c1334f0.f13781C = this.f8269d;
        w0 w0Var2 = this.f8276k;
        c1334f0.f13786J = w0Var2;
        View v4 = AbstractC1753f.v(c1334f0);
        T0.b bVar2 = AbstractC1753f.t(c1334f0).f16951D;
        if (c1334f0.f13789M != null) {
            t tVar = AbstractC1336g0.f13796a;
            if (((!Float.isNaN(f8) || !Float.isNaN(f5)) && f8 != f5 && !w0Var2.a()) || j6 != j5 || !T0.e.a(f9, f6) || !T0.e.a(f10, f7) || z6 != z4 || z7 != z5 || !l.a(w0Var2, w0Var) || !v4.equals(view) || !l.a(bVar2, bVar)) {
                c1334f0.Q0();
            }
        }
        c1334f0.R0();
    }
}
