package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class M extends T implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final Application f8547a;

    /* renamed from: b, reason: collision with root package name */
    public final P f8548b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f8549c;

    /* renamed from: d, reason: collision with root package name */
    public final J f8550d;

    /* renamed from: e, reason: collision with root package name */
    public final F2.e f8551e;

    public M(Application application, F2.f fVar, Bundle bundle) {
        P p4;
        C3.l.f(fVar, "owner");
        this.f8551e = fVar.b();
        this.f8550d = fVar.f();
        this.f8549c = bundle;
        this.f8547a = application;
        if (application != null) {
            if (P.f8555c == null) {
                P.f8555c = new P(application);
            }
            p4 = P.f8555c;
            C3.l.c(p4);
        } else {
            p4 = new P(null);
        }
        this.f8548b = p4;
    }

    @Override // androidx.lifecycle.Q
    public final O a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.Q
    public final O b(Class cls, r1.d dVar) {
        t1.d dVar2 = t1.d.f14801a;
        LinkedHashMap linkedHashMap = dVar.f14065a;
        String str = (String) linkedHashMap.get(dVar2);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(J.f8538a) == null || linkedHashMap.get(J.f8539b) == null) {
            if (this.f8550d != null) {
                return e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(P.f8556d);
        boolean isAssignableFrom = AbstractC0506a.class.isAssignableFrom(cls);
        Constructor a5 = (!isAssignableFrom || application == null) ? N.a(cls, N.f8553b) : N.a(cls, N.f8552a);
        return a5 == null ? this.f8548b.b(cls, dVar) : (!isAssignableFrom || application == null) ? N.b(cls, a5, J.e(dVar)) : N.b(cls, a5, application, J.e(dVar));
    }

    @Override // androidx.lifecycle.T
    public final void d(O o5) {
        J j5 = this.f8550d;
        if (j5 != null) {
            F2.e eVar = this.f8551e;
            C3.l.c(eVar);
            J.b(o5, eVar, j5);
        }
    }

    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.lifecycle.S, java.lang.Object] */
    public final O e(String str, Class cls) {
        J j5 = this.f8550d;
        if (j5 == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC0506a.class.isAssignableFrom(cls);
        Application application = this.f8547a;
        Constructor a5 = (!isAssignableFrom || application == null) ? N.a(cls, N.f8553b) : N.a(cls, N.f8552a);
        if (a5 == null) {
            if (application != null) {
                return this.f8548b.a(cls);
            }
            if (S.f8558a == null) {
                S.f8558a = new Object();
            }
            S s5 = S.f8558a;
            C3.l.c(s5);
            return s5.a(cls);
        }
        F2.e eVar = this.f8551e;
        C3.l.c(eVar);
        H c5 = J.c(eVar, j5, str, this.f8549c);
        G g5 = c5.f8536o;
        O b5 = (!isAssignableFrom || application == null) ? N.b(cls, a5, g5) : N.b(cls, a5, application, g5);
        b5.a("androidx.lifecycle.savedstate.vm.tag", c5);
        return b5;
    }
}
