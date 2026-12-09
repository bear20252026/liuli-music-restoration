package M1;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import c3.d0;

/* loaded from: classes.dex */
public final class k implements Spatializer$OnSpatializerStateChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f5365a;

    public k(p pVar) {
        this.f5365a = pVar;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z4) {
        p pVar = this.f5365a;
        d0 d0Var = p.f5394j;
        pVar.f();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z4) {
        p pVar = this.f5365a;
        d0 d0Var = p.f5394j;
        pVar.f();
    }
}
