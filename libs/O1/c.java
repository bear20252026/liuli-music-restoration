package O1;

import u1.r0;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6189n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ d f6190o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ y f6191p;

    public /* synthetic */ c(d dVar, y yVar, int i5) {
        this.f6189n = i5;
        this.f6190o = dVar;
        this.f6191p = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6189n) {
            case 0:
                this.f6190o.getClass();
                this.f6191p.getClass();
                return;
            case 1:
                this.f6190o.getClass();
                this.f6191p.m();
                return;
            default:
                this.f6190o.getClass();
                this.f6191p.i();
                return;
        }
    }

    public /* synthetic */ c(d dVar, y yVar, r0 r0Var) {
        this.f6189n = 0;
        this.f6190o = dVar;
        this.f6191p = yVar;
    }
}
