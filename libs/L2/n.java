package L2;

import Q3.AbstractC0448i;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class n implements X2.a, W2.h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f4941b;

    @Override // X2.a
    public void a(Drawable drawable) {
        r rVar = this.f4941b;
        rVar.k(new g(drawable != null ? rVar.j(drawable) : null));
    }

    @Override // W2.h
    public Object j(K2.i iVar) {
        return AbstractC0448i.i(new q(this.f4941b.f4957s, 0), iVar);
    }
}
