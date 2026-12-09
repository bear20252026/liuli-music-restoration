package androidx.compose.ui.graphics;

import B2.b0;
import C3.l;
import Z.n;
import f1.AbstractC0703a;
import g0.C0743u;
import g0.L;
import g0.M;
import g0.S;
import g0.T;
import g0.X;
import y0.AbstractC1753f;
import y0.Q;
import y0.Y;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class GraphicsLayerElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final float f8457b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8458c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8459d;

    /* renamed from: e, reason: collision with root package name */
    public final float f8460e;

    /* renamed from: f, reason: collision with root package name */
    public final float f8461f;

    /* renamed from: g, reason: collision with root package name */
    public final float f8462g;

    /* renamed from: h, reason: collision with root package name */
    public final float f8463h;

    /* renamed from: i, reason: collision with root package name */
    public final float f8464i;

    /* renamed from: j, reason: collision with root package name */
    public final float f8465j;

    /* renamed from: k, reason: collision with root package name */
    public final float f8466k;

    /* renamed from: l, reason: collision with root package name */
    public final long f8467l;

    /* renamed from: m, reason: collision with root package name */
    public final S f8468m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f8469n;

    /* renamed from: o, reason: collision with root package name */
    public final M f8470o;

    /* renamed from: p, reason: collision with root package name */
    public final long f8471p;

    /* renamed from: q, reason: collision with root package name */
    public final long f8472q;

    /* renamed from: r, reason: collision with root package name */
    public final int f8473r;

    public GraphicsLayerElement(float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, long j5, S s5, boolean z4, M m2, long j6, long j7, int i5) {
        this.f8457b = f5;
        this.f8458c = f6;
        this.f8459d = f7;
        this.f8460e = f8;
        this.f8461f = f9;
        this.f8462g = f10;
        this.f8463h = f11;
        this.f8464i = f12;
        this.f8465j = f13;
        this.f8466k = f14;
        this.f8467l = j5;
        this.f8468m = s5;
        this.f8469n = z4;
        this.f8470o = m2;
        this.f8471p = j6;
        this.f8472q = j7;
        this.f8473r = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.f8457b, graphicsLayerElement.f8457b) == 0 && Float.compare(this.f8458c, graphicsLayerElement.f8458c) == 0 && Float.compare(this.f8459d, graphicsLayerElement.f8459d) == 0 && Float.compare(this.f8460e, graphicsLayerElement.f8460e) == 0 && Float.compare(this.f8461f, graphicsLayerElement.f8461f) == 0 && Float.compare(this.f8462g, graphicsLayerElement.f8462g) == 0 && Float.compare(this.f8463h, graphicsLayerElement.f8463h) == 0 && Float.compare(this.f8464i, graphicsLayerElement.f8464i) == 0 && Float.compare(this.f8465j, graphicsLayerElement.f8465j) == 0 && Float.compare(this.f8466k, graphicsLayerElement.f8466k) == 0 && X.a(this.f8467l, graphicsLayerElement.f8467l) && l.a(this.f8468m, graphicsLayerElement.f8468m) && this.f8469n == graphicsLayerElement.f8469n && l.a(this.f8470o, graphicsLayerElement.f8470o) && C0743u.d(this.f8471p, graphicsLayerElement.f8471p) && C0743u.d(this.f8472q, graphicsLayerElement.f8472q) && L.q(this.f8473r, graphicsLayerElement.f8473r);
    }

    public final int hashCode() {
        int a5 = AbstractC0703a.a(this.f8466k, AbstractC0703a.a(this.f8465j, AbstractC0703a.a(this.f8464i, AbstractC0703a.a(this.f8463h, AbstractC0703a.a(this.f8462g, AbstractC0703a.a(this.f8461f, AbstractC0703a.a(this.f8460e, AbstractC0703a.a(this.f8459d, AbstractC0703a.a(this.f8458c, Float.hashCode(this.f8457b) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i5 = X.f9652c;
        int d5 = AbstractC0703a.d((this.f8468m.hashCode() + AbstractC0703a.b(a5, 31, this.f8467l)) * 31, 31, this.f8469n);
        M m2 = this.f8470o;
        int hashCode = (d5 + (m2 == null ? 0 : m2.hashCode())) * 31;
        int i6 = C0743u.f9688h;
        return Integer.hashCode(this.f8473r) + AbstractC0703a.b(AbstractC0703a.b(hashCode, 31, this.f8471p), 31, this.f8472q);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [g0.T, java.lang.Object, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f9631A = this.f8457b;
        nVar.f9632B = this.f8458c;
        nVar.f9633C = this.f8459d;
        nVar.f9634D = this.f8460e;
        nVar.f9635E = this.f8461f;
        nVar.f9636F = this.f8462g;
        nVar.f9637G = this.f8463h;
        nVar.H = this.f8464i;
        nVar.I = this.f8465j;
        nVar.f9638J = this.f8466k;
        nVar.f9639K = this.f8467l;
        nVar.f9640L = this.f8468m;
        nVar.f9641M = this.f8469n;
        nVar.f9642N = this.f8470o;
        nVar.f9643O = this.f8471p;
        nVar.f9644P = this.f8472q;
        nVar.f9645Q = this.f8473r;
        nVar.f9646R = new b0(20, (Object) nVar);
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        T t4 = (T) nVar;
        t4.f9631A = this.f8457b;
        t4.f9632B = this.f8458c;
        t4.f9633C = this.f8459d;
        t4.f9634D = this.f8460e;
        t4.f9635E = this.f8461f;
        t4.f9636F = this.f8462g;
        t4.f9637G = this.f8463h;
        t4.H = this.f8464i;
        t4.I = this.f8465j;
        t4.f9638J = this.f8466k;
        t4.f9639K = this.f8467l;
        t4.f9640L = this.f8468m;
        t4.f9641M = this.f8469n;
        t4.f9642N = this.f8470o;
        t4.f9643O = this.f8471p;
        t4.f9644P = this.f8472q;
        t4.f9645Q = this.f8473r;
        Y y2 = AbstractC1753f.r(t4, 2).f17111A;
        if (y2 != null) {
            y2.t1(t4.f9646R, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.f8457b);
        sb.append(", scaleY=");
        sb.append(this.f8458c);
        sb.append(", alpha=");
        sb.append(this.f8459d);
        sb.append(", translationX=");
        sb.append(this.f8460e);
        sb.append(", translationY=");
        sb.append(this.f8461f);
        sb.append(", shadowElevation=");
        sb.append(this.f8462g);
        sb.append(", rotationX=");
        sb.append(this.f8463h);
        sb.append(", rotationY=");
        sb.append(this.f8464i);
        sb.append(", rotationZ=");
        sb.append(this.f8465j);
        sb.append(", cameraDistance=");
        sb.append(this.f8466k);
        sb.append(", transformOrigin=");
        sb.append((Object) X.d(this.f8467l));
        sb.append(", shape=");
        sb.append(this.f8468m);
        sb.append(", clip=");
        sb.append(this.f8469n);
        sb.append(", renderEffect=");
        sb.append(this.f8470o);
        sb.append(", ambientShadowColor=");
        AbstractC0703a.n(this.f8471p, ", spotShadowColor=", sb);
        sb.append((Object) C0743u.j(this.f8472q));
        sb.append(", compositingStrategy=");
        sb.append((Object) ("CompositingStrategy(value=" + this.f8473r + ')'));
        sb.append(')');
        return sb.toString();
    }
}
