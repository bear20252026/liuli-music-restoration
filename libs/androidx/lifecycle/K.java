package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public final class K implements F2.d {

    /* renamed from: a, reason: collision with root package name */
    public final F2.e f8542a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8543b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f8544c;

    /* renamed from: d, reason: collision with root package name */
    public final o3.o f8545d;

    public K(F2.e eVar, V v4) {
        C3.l.f(eVar, "savedStateRegistry");
        C3.l.f(v4, "viewModelStoreOwner");
        this.f8542a = eVar;
        this.f8545d = AbstractC1291E.u(new A.b(26, v4));
    }

    @Override // F2.d
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f8544c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((L) this.f8545d.getValue()).f8546b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a5 = ((G) entry.getValue()).f8534e.a();
            if (!C3.l.a(a5, Bundle.EMPTY)) {
                bundle.putBundle(str, a5);
            }
        }
        this.f8543b = false;
        return bundle;
    }

    public final void b() {
        if (this.f8543b) {
            return;
        }
        Bundle a5 = this.f8542a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f8544c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (a5 != null) {
            bundle.putAll(a5);
        }
        this.f8544c = bundle;
        this.f8543b = true;
    }
}
