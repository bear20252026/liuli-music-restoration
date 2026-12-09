package a2;

import A2.C0021j;
import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import u1.K;

/* renamed from: a2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0478a implements K {
    public static final Parcelable.Creator<C0478a> CREATOR = new C0021j(13);

    /* renamed from: n, reason: collision with root package name */
    public final int f8051n;

    /* renamed from: o, reason: collision with root package name */
    public final String f8052o;

    public C0478a(int i5, String str) {
        this.f8051n = i5;
        this.f8052o = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ait(controlCode=");
        sb.append(this.f8051n);
        sb.append(",url=");
        return s.l(sb, this.f8052o, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f8052o);
        parcel.writeInt(this.f8051n);
    }
}
