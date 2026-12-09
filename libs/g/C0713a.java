package g;

import C3.l;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;

/* renamed from: g.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0713a implements Parcelable {
    public static final Parcelable.Creator<C0713a> CREATOR = new C0685k(9);

    /* renamed from: n, reason: collision with root package name */
    public final int f9563n;

    /* renamed from: o, reason: collision with root package name */
    public final Intent f9564o;

    public C0713a(Intent intent, int i5) {
        this.f9563n = i5;
        this.f9564o = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i5 = this.f9563n;
        sb.append(i5 != -1 ? i5 != 0 ? String.valueOf(i5) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.f9564o);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        l.f(parcel, "dest");
        parcel.writeInt(this.f9563n);
        Intent intent = this.f9564o;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i5);
        }
    }
}
