package B2;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class W extends Z {

    /* renamed from: k, reason: collision with root package name */
    public final Class f549k;

    public W(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.f549k = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
    }

    @Override // B2.Z
    public final Object a(String str, Bundle bundle) {
        return B1.s.d(bundle, "bundle", str, "key", str);
    }

    @Override // B2.Z
    public final String b() {
        return this.f549k.getName();
    }

    @Override // B2.Z
    public final Object d(String str) {
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    @Override // B2.Z
    public final void e(Bundle bundle, String str, Object obj) {
        C3.l.f(str, "key");
        this.f549k.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !W.class.equals(obj.getClass())) {
            return false;
        }
        return C3.l.a(this.f549k, ((W) obj).f549k);
    }

    public final int hashCode() {
        return this.f549k.hashCode();
    }
}
