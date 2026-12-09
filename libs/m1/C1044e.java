package m1;

import B2.C;
import android.os.Build;
import e1.AbstractC0672c;

/* renamed from: m1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1044e extends e4.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1045f f11836a;

    public C1044e(C1045f c1045f) {
        this.f11836a = c1045f;
    }

    @Override // e4.l
    public final void H(Throwable th) {
        this.f11836a.f11837a.e(th);
    }

    @Override // e4.l
    public final void I(D2.a aVar) {
        C1045f c1045f = this.f11836a;
        c1045f.f11839c = aVar;
        D2.a aVar2 = c1045f.f11839c;
        C1049j c1049j = c1045f.f11837a;
        c1045f.f11838b = new C(aVar2, c1049j.f11850g, c1049j.f11852i, Build.VERSION.SDK_INT >= 34 ? AbstractC1052m.a() : AbstractC0672c.s());
        c1045f.f11837a.f();
    }
}
