package E0;

import D1.E;
import F0.m;
import F0.n;
import I1.w;
import N.C0346d;
import N.C0357i0;
import N.V;
import N3.AbstractC0419y;
import a.AbstractC0474a;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScrollCaptureTarget;
import android.view.View;
import f0.C0700d;
import g0.L;
import java.util.function.Consumer;
import s3.InterfaceC1493i;
import w0.AbstractC1629X;
import y0.Y;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final C0357i0 f1898a = C0346d.Q(Boolean.FALSE, V.f5595s);

    /* JADX WARN: Type inference failed for: r12v0, types: [E0.j, C3.a] */
    public final void a(View view, n nVar, InterfaceC1493i interfaceC1493i, Consumer<ScrollCaptureTarget> consumer) {
        P.d dVar = new P.d(new l[16]);
        AbstractC0474a.L(nVar.a(), 0, new C3.a(1, 8, P.d.class, dVar, "add", "add(Ljava/lang/Object;)Z"));
        dVar.p(new w(2, new B3.c[]{d.f1878q, d.f1879r}));
        l lVar = (l) (dVar.k() ? null : dVar.f6365n[dVar.f6367p - 1]);
        if (lVar == null) {
            return;
        }
        S3.c a5 = AbstractC0419y.a(interfaceC1493i);
        m mVar = lVar.f1899a;
        T0.i iVar = lVar.f1901c;
        f fVar = new f(mVar, iVar, a5, this);
        Y y2 = (Y) lVar.f1902d;
        C0700d N4 = AbstractC1629X.g(y2).N(y2, true);
        long a6 = m4.l.a(iVar.f7200a, iVar.f7201b);
        ScrollCaptureTarget m2 = E.m(view, new Rect(Math.round(N4.f9517a), Math.round(N4.f9518b), Math.round(N4.f9519c), Math.round(N4.f9520d)), new Point((int) (a6 >> 32), (int) (a6 & 4294967295L)), fVar);
        m2.setScrollBounds(L.C(iVar));
        consumer.accept(m2);
    }
}
