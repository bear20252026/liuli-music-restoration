package z0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;

/* renamed from: z0.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C1800M implements ComponentCallbacks2 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Configuration f17412n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D0.c f17413o;

    public ComponentCallbacks2C1800M(Configuration configuration, D0.c cVar) {
        this.f17412n = configuration;
        this.f17413o = cVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f17412n;
        int updateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.f17413o.f1323a.entrySet().iterator();
        while (it.hasNext()) {
            D0.a aVar = (D0.a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar == null || Configuration.needNewResources(updateFrom, aVar.f1320b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f17413o.f1323a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i5) {
        this.f17413o.f1323a.clear();
    }
}
