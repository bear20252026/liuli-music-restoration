package B2;

import A2.C0021j;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.EnumC0520o;

/* renamed from: B2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0050n implements Parcelable {
    public static final Parcelable.Creator<C0050n> CREATOR = new C0021j(10);

    /* renamed from: n, reason: collision with root package name */
    public final String f608n;

    /* renamed from: o, reason: collision with root package name */
    public final int f609o;

    /* renamed from: p, reason: collision with root package name */
    public final Bundle f610p;

    /* renamed from: q, reason: collision with root package name */
    public final Bundle f611q;

    public C0050n(C0049m c0049m) {
        C3.l.f(c0049m, "entry");
        this.f608n = c0049m.f601s;
        this.f609o = c0049m.f597o.f467t;
        this.f610p = c0049m.g();
        Bundle bundle = new Bundle();
        this.f611q = bundle;
        c0049m.f604v.n(bundle);
    }

    public final C0049m a(Context context, F f5, EnumC0520o enumC0520o, C0059x c0059x) {
        C3.l.f(context, "context");
        C3.l.f(enumC0520o, "hostLifecycleState");
        Bundle bundle = this.f610p;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String str = this.f608n;
        C3.l.f(str, "id");
        return new C0049m(context, f5, bundle2, enumC0520o, c0059x, str, this.f611q);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        C3.l.f(parcel, "parcel");
        parcel.writeString(this.f608n);
        parcel.writeInt(this.f609o);
        parcel.writeBundle(this.f610p);
        parcel.writeBundle(this.f611q);
    }

    public C0050n(Parcel parcel) {
        C3.l.f(parcel, "inParcel");
        String readString = parcel.readString();
        C3.l.c(readString);
        this.f608n = readString;
        this.f609o = parcel.readInt();
        this.f610p = parcel.readBundle(C0050n.class.getClassLoader());
        Bundle readBundle = parcel.readBundle(C0050n.class.getClassLoader());
        C3.l.c(readBundle);
        this.f611q = readBundle;
    }
}
