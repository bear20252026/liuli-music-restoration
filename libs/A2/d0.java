package A2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class d0 implements Parcelable {
    public static final Parcelable.Creator<d0> CREATOR = new C0021j(5);

    /* renamed from: o, reason: collision with root package name */
    public final Object f210o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC0017f f211p;

    /* renamed from: n, reason: collision with root package name */
    public final Object f209n = new Object();

    /* renamed from: q, reason: collision with root package name */
    public J2.d f212q = null;

    public d0(Object obj, InterfaceC0017f interfaceC0017f) {
        this.f210o = obj;
        this.f211p = interfaceC0017f;
    }

    public final InterfaceC0017f a() {
        InterfaceC0017f interfaceC0017f;
        synchronized (this.f209n) {
            interfaceC0017f = this.f211p;
        }
        return interfaceC0017f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        Object obj2 = this.f210o;
        if (obj2 == null) {
            return d0Var.f210o == null;
        }
        Object obj3 = d0Var.f210o;
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public final int hashCode() {
        Object obj = this.f210o;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeParcelable((Parcelable) this.f210o, i5);
    }
}
