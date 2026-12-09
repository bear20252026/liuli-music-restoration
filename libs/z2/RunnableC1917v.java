package z2;

import g3.C0753a;

/* renamed from: z2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1917v implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18263n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1859A f18264o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1925z f18265p;

    public /* synthetic */ RunnableC1917v(C1859A c1859a, C1925z c1925z, int i5) {
        this.f18263n = i5;
        this.f18264o = c1859a;
        this.f18265p = c1925z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18263n) {
            case 0:
                C1859A c1859a = this.f18264o;
                C1925z c1925z = this.f18265p;
                c1859a.f17735v = c1925z;
                if (c1925z != null && c1859a.f17736w) {
                    c1859a.l(c1925z);
                }
                c1859a.a(new RunnableC1917v(c1859a, c1925z, 1), new N0.C(1, c1859a));
                return;
            default:
                C1859A c1859a2 = this.f18264o;
                C1925z c1925z2 = this.f18265p;
                if (c1859a2.f9772n instanceof C0753a) {
                    c1925z2.R0();
                    return;
                }
                return;
        }
    }
}
