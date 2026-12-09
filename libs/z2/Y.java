package z2;

import A2.C0023l;
import android.util.Log;

/* loaded from: classes.dex */
public final /* synthetic */ class Y implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17947n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1879c0 f17948o;

    public /* synthetic */ Y(C1879c0 c1879c0, int i5) {
        this.f17947n = i5;
        this.f17948o = c1879c0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17947n) {
            case 0:
                C1879c0 c1879c0 = this.f17948o;
                if (((A2.I) c1879c0.f18017g.f1834o).f160e.a() != null) {
                    return;
                }
                c1879c0.W0();
                return;
            default:
                C1879c0 c1879c02 = this.f17948o;
                c1879c02.getClass();
                C0023l c0023l = new C0023l(c1879c02.f18011a, c1879c02.f18013c.f17769a.d(), new B2.C(c1879c02));
                c1879c02.f18018h = c0023l;
                Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
                c0023l.f241a.f226b.connect();
                return;
        }
    }
}
