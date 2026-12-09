package G1;

import F1.I;
import android.os.Handler;

/* loaded from: classes.dex */
public final class f implements o {

    /* renamed from: n, reason: collision with root package name */
    public final l f2724n;

    /* renamed from: o, reason: collision with root package name */
    public i f2725o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2726p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g f2727q;

    public f(g gVar, l lVar) {
        this.f2727q = gVar;
        this.f2724n = lVar;
    }

    @Override // G1.o
    public final void a() {
        Handler handler = this.f2727q.f2747u;
        handler.getClass();
        x1.y.I(handler, new I(1, this));
    }
}
