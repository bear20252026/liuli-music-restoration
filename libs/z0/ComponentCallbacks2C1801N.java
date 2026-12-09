package z0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* renamed from: z0.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C1801N implements ComponentCallbacks2 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ D0.d f17415n;

    public ComponentCallbacks2C1801N(D0.d dVar) {
        this.f17415n = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        D0.d dVar = this.f17415n;
        synchronized (dVar) {
            dVar.f1324a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        D0.d dVar = this.f17415n;
        synchronized (dVar) {
            dVar.f1324a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i5) {
        D0.d dVar = this.f17415n;
        synchronized (dVar) {
            dVar.f1324a.a();
        }
    }
}
