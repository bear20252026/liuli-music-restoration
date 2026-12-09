package B2;

import android.os.Bundle;
import java.io.Serializable;

/* loaded from: classes.dex */
public class Y extends Z {

    /* renamed from: k, reason: collision with root package name */
    public final Class f551k;

    public Y(Class cls) {
        super(true);
        if (Serializable.class.isAssignableFrom(cls)) {
            if (true ^ cls.isEnum()) {
                this.f551k = cls;
                return;
            }
            throw new IllegalArgumentException((cls + " is an Enum. You should use EnumType instead.").toString());
        }
        throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
    }

    @Override // B2.Z
    public final Object a(String str, Bundle bundle) {
        return (Serializable) B1.s.d(bundle, "bundle", str, "key", str);
    }

    @Override // B2.Z
    public String b() {
        return this.f551k.getName();
    }

    @Override // B2.Z
    public final void e(Bundle bundle, String str, Object obj) {
        Serializable serializable = (Serializable) obj;
        C3.l.f(str, "key");
        C3.l.f(serializable, "value");
        this.f551k.cast(serializable);
        bundle.putSerializable(str, serializable);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        return C3.l.a(this.f551k, ((Y) obj).f551k);
    }

    @Override // B2.Z
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Serializable d(String str) {
        throw new UnsupportedOperationException("Serializables don't support default values.");
    }

    public final int hashCode() {
        return this.f551k.hashCode();
    }

    public Y(Class cls, int i5) {
        super(false);
        if (Serializable.class.isAssignableFrom(cls)) {
            this.f551k = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Serializable.").toString());
    }
}
