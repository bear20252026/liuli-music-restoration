package B2;

import android.os.Bundle;
import java.io.Serializable;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class X extends Z {

    /* renamed from: k, reason: collision with root package name */
    public final Class f550k;

    public X(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
        }
        try {
            this.f550k = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // B2.Z
    public final Object a(String str, Bundle bundle) {
        return (Serializable[]) B1.s.d(bundle, "bundle", str, "key", str);
    }

    @Override // B2.Z
    public final String b() {
        return this.f550k.getName();
    }

    @Override // B2.Z
    public final Object d(String str) {
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.io.Serializable[], java.io.Serializable] */
    @Override // B2.Z
    public final void e(Bundle bundle, String str, Object obj) {
        ?? r42 = (Serializable[]) obj;
        C3.l.f(str, "key");
        this.f550k.cast(r42);
        bundle.putSerializable(str, r42);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !X.class.equals(obj.getClass())) {
            return false;
        }
        return C3.l.a(this.f550k, ((X) obj).f550k);
    }

    @Override // B2.Z
    public final boolean g(Object obj, Object obj2) {
        return AbstractC1304l.F((Serializable[]) obj, (Serializable[]) obj2);
    }

    public final int hashCode() {
        return this.f550k.hashCode();
    }
}
