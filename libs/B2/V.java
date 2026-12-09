package B2;

import android.os.Bundle;
import android.os.Parcelable;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class V extends Z {

    /* renamed from: k, reason: collision with root package name */
    public final Class f548k;

    public V(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
        }
        try {
            this.f548k = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // B2.Z
    public final Object a(String str, Bundle bundle) {
        return (Parcelable[]) B1.s.d(bundle, "bundle", str, "key", str);
    }

    @Override // B2.Z
    public final String b() {
        return this.f548k.getName();
    }

    @Override // B2.Z
    public final Object d(String str) {
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    @Override // B2.Z
    public final void e(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        C3.l.f(str, "key");
        this.f548k.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !V.class.equals(obj.getClass())) {
            return false;
        }
        return C3.l.a(this.f548k, ((V) obj).f548k);
    }

    @Override // B2.Z
    public final boolean g(Object obj, Object obj2) {
        return AbstractC1304l.F((Parcelable[]) obj, (Parcelable[]) obj2);
    }

    public final int hashCode() {
        return this.f548k.hashCode();
    }
}
