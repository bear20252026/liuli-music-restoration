package B2;

import android.os.Bundle;

/* renamed from: B2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0046j extends androidx.lifecycle.T implements androidx.lifecycle.Q {

    /* renamed from: a, reason: collision with root package name */
    public F2.e f590a;

    /* renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.J f591b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f592c;

    @Override // androidx.lifecycle.Q
    public final androidx.lifecycle.O a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.f591b == null) {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        F2.e eVar = this.f590a;
        C3.l.c(eVar);
        androidx.lifecycle.J j5 = this.f591b;
        C3.l.c(j5);
        androidx.lifecycle.H c5 = androidx.lifecycle.J.c(eVar, j5, canonicalName, this.f592c);
        C0047k c0047k = new C0047k(c5.f8536o);
        c0047k.a("androidx.lifecycle.savedstate.vm.tag", c5);
        return c0047k;
    }

    @Override // androidx.lifecycle.Q
    public final androidx.lifecycle.O b(Class cls, r1.d dVar) {
        String str = (String) dVar.f14065a.get(t1.d.f14801a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        F2.e eVar = this.f590a;
        if (eVar == null) {
            return new C0047k(androidx.lifecycle.J.e(dVar));
        }
        C3.l.c(eVar);
        androidx.lifecycle.J j5 = this.f591b;
        C3.l.c(j5);
        androidx.lifecycle.H c5 = androidx.lifecycle.J.c(eVar, j5, str, this.f592c);
        C0047k c0047k = new C0047k(c5.f8536o);
        c0047k.a("androidx.lifecycle.savedstate.vm.tag", c5);
        return c0047k;
    }

    @Override // androidx.lifecycle.T
    public final void d(androidx.lifecycle.O o5) {
        F2.e eVar = this.f590a;
        if (eVar != null) {
            androidx.lifecycle.J j5 = this.f591b;
            C3.l.c(j5);
            androidx.lifecycle.J.b(o5, eVar, j5);
        }
    }
}
