package g0;

import B2.C0055t;
import B2.b0;
import f1.AbstractC0703a;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class T extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public float f9631A;

    /* renamed from: B, reason: collision with root package name */
    public float f9632B;

    /* renamed from: C, reason: collision with root package name */
    public float f9633C;

    /* renamed from: D, reason: collision with root package name */
    public float f9634D;

    /* renamed from: E, reason: collision with root package name */
    public float f9635E;

    /* renamed from: F, reason: collision with root package name */
    public float f9636F;

    /* renamed from: G, reason: collision with root package name */
    public float f9637G;
    public float H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f9638J;

    /* renamed from: K, reason: collision with root package name */
    public long f9639K;

    /* renamed from: L, reason: collision with root package name */
    public S f9640L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f9641M;

    /* renamed from: N, reason: collision with root package name */
    public M f9642N;

    /* renamed from: O, reason: collision with root package name */
    public long f9643O;

    /* renamed from: P, reason: collision with root package name */
    public long f9644P;

    /* renamed from: Q, reason: collision with root package name */
    public int f9645Q;

    /* renamed from: R, reason: collision with root package name */
    public b0 f9646R;

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(j5);
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new C0055t(b5, 21, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f9631A);
        sb.append(", scaleY=");
        sb.append(this.f9632B);
        sb.append(", alpha = ");
        sb.append(this.f9633C);
        sb.append(", translationX=");
        sb.append(this.f9634D);
        sb.append(", translationY=");
        sb.append(this.f9635E);
        sb.append(", shadowElevation=");
        sb.append(this.f9636F);
        sb.append(", rotationX=");
        sb.append(this.f9637G);
        sb.append(", rotationY=");
        sb.append(this.H);
        sb.append(", rotationZ=");
        sb.append(this.I);
        sb.append(", cameraDistance=");
        sb.append(this.f9638J);
        sb.append(", transformOrigin=");
        sb.append((Object) X.d(this.f9639K));
        sb.append(", shape=");
        sb.append(this.f9640L);
        sb.append(", clip=");
        sb.append(this.f9641M);
        sb.append(", renderEffect=");
        sb.append(this.f9642N);
        sb.append(", ambientShadowColor=");
        AbstractC0703a.n(this.f9643O, ", spotShadowColor=", sb);
        AbstractC0703a.n(this.f9644P, ", compositingStrategy=", sb);
        sb.append((Object) ("CompositingStrategy(value=" + this.f9645Q + ')'));
        sb.append(')');
        return sb.toString();
    }
}
