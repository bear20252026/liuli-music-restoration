package k4;

import C3.l;
import i4.j;
import java.io.IOException;
import r4.C1392h;
import r4.H;
import r4.J;
import r4.q;

/* loaded from: classes.dex */
public abstract class a implements H {

    /* renamed from: n, reason: collision with root package name */
    public final q f10976n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f10977o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f10978p;

    public a(g gVar) {
        this.f10978p = gVar;
        this.f10976n = new q(gVar.f10992a.a());
    }

    @Override // r4.H
    public long G(C1392h c1392h, long j5) {
        g gVar = this.f10978p;
        l.f(c1392h, "sink");
        try {
            return gVar.f10992a.G(c1392h, j5);
        } catch (IOException e5) {
            ((j) gVar.f10996e).k();
            b();
            throw e5;
        }
    }

    @Override // r4.H
    public final J a() {
        return this.f10976n;
    }

    public final void b() {
        g gVar = this.f10978p;
        int i5 = gVar.f10994c;
        if (i5 == 6) {
            return;
        }
        if (i5 != 5) {
            throw new IllegalStateException("state: " + gVar.f10994c);
        }
        q qVar = this.f10976n;
        J j5 = qVar.f14173e;
        qVar.f14173e = J.f14128d;
        j5.a();
        j5.b();
        gVar.f10994c = 6;
    }
}
