package y1;

import android.os.Parcel;
import android.os.Parcelable;
import e1.AbstractC0672c;
import e2.C0685k;
import u1.K;

/* renamed from: y1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1775c implements K {
    public static final Parcelable.Creator<C1775c> CREATOR = new C0685k(23);

    /* renamed from: n, reason: collision with root package name */
    public final long f17223n;

    /* renamed from: o, reason: collision with root package name */
    public final long f17224o;

    /* renamed from: p, reason: collision with root package name */
    public final long f17225p;

    public C1775c(long j5, long j6, long j7) {
        this.f17223n = j5;
        this.f17224o = j6;
        this.f17225p = j7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1775c)) {
            return false;
        }
        C1775c c1775c = (C1775c) obj;
        return this.f17223n == c1775c.f17223n && this.f17224o == c1775c.f17224o && this.f17225p == c1775c.f17225p;
    }

    public final int hashCode() {
        return AbstractC0672c.v(this.f17225p) + ((AbstractC0672c.v(this.f17224o) + ((AbstractC0672c.v(this.f17223n) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f17223n + ", modification time=" + this.f17224o + ", timescale=" + this.f17225p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f17223n);
        parcel.writeLong(this.f17224o);
        parcel.writeLong(this.f17225p);
    }

    public C1775c(Parcel parcel) {
        this.f17223n = parcel.readLong();
        this.f17224o = parcel.readLong();
        this.f17225p = parcel.readLong();
    }
}
