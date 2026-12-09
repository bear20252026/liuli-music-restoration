package g;

import C3.l;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;

/* renamed from: g.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0721i implements Parcelable {
    public static final Parcelable.Creator<C0721i> CREATOR = new C0685k(10);

    /* renamed from: n, reason: collision with root package name */
    public final IntentSender f9578n;

    /* renamed from: o, reason: collision with root package name */
    public final Intent f9579o;

    /* renamed from: p, reason: collision with root package name */
    public final int f9580p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9581q;

    public C0721i(Parcel parcel) {
        l.f(parcel, "parcel");
        Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        l.c(readParcelable);
        Intent intent = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        this.f9578n = (IntentSender) readParcelable;
        this.f9579o = intent;
        this.f9580p = readInt;
        this.f9581q = readInt2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        l.f(parcel, "dest");
        parcel.writeParcelable(this.f9578n, i5);
        parcel.writeParcelable(this.f9579o, i5);
        parcel.writeInt(this.f9580p);
        parcel.writeInt(this.f9581q);
    }
}
