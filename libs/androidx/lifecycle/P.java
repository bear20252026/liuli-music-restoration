package androidx.lifecycle;

import B2.C0045i;
import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class P extends S {

    /* renamed from: c, reason: collision with root package name */
    public static P f8555c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0045i f8556d = new C0045i(29);

    /* renamed from: b, reason: collision with root package name */
    public final Application f8557b;

    public P(Application application) {
        this.f8557b = application;
    }

    @Override // androidx.lifecycle.S, androidx.lifecycle.Q
    public final O a(Class cls) {
        Application application = this.f8557b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.S, androidx.lifecycle.Q
    public final O b(Class cls, r1.d dVar) {
        if (this.f8557b != null) {
            return a(cls);
        }
        Application application = (Application) dVar.f14065a.get(f8556d);
        if (application != null) {
            return d(cls, application);
        }
        if (AbstractC0506a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return e3.f.q(cls);
    }

    public final O d(Class cls, Application application) {
        if (!AbstractC0506a.class.isAssignableFrom(cls)) {
            return e3.f.q(cls);
        }
        try {
            O o5 = (O) cls.getConstructor(Application.class).newInstance(application);
            C3.l.e(o5, "{\n                try {\n…          }\n            }");
            return o5;
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        } catch (NoSuchMethodException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        }
    }
}
