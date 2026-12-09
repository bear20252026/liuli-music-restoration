package f2;

import android.os.Parcel;
import android.os.Parcelable;
import e1.AbstractC0672c;
import e2.C0685k;
import u1.K;

/* renamed from: f2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0706a implements K {
    public static final Parcelable.Creator<C0706a> CREATOR = new C0685k(5);

    /* renamed from: n, reason: collision with root package name */
    public final long f9536n;

    /* renamed from: o, reason: collision with root package name */
    public final long f9537o;

    /* renamed from: p, reason: collision with root package name */
    public final long f9538p;

    /* renamed from: q, reason: collision with root package name */
    public final long f9539q;

    /* renamed from: r, reason: collision with root package name */
    public final long f9540r;

    public C0706a(long j5, long j6, long j7, long j8, long j9) {
        this.f9536n = j5;
        this.f9537o = j6;
        this.f9538p = j7;
        this.f9539q = j8;
        this.f9540r = j9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0706a.class != obj.getClass()) {
            return false;
        }
        C0706a c0706a = (C0706a) obj;
        return this.f9536n == c0706a.f9536n && this.f9537o == c0706a.f9537o && this.f9538p == c0706a.f9538p && this.f9539q == c0706a.f9539q && this.f9540r == c0706a.f9540r;
    }

    public final int hashCode() {
        return AbstractC0672c.v(this.f9540r) + ((AbstractC0672c.v(this.f9539q) + ((AbstractC0672c.v(this.f9538p) + ((AbstractC0672c.v(this.f9537o) + ((AbstractC0672c.v(this.f9536n) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f9536n + ", photoSize=" + this.f9537o + ", photoPresentationTimestampUs=" + this.f9538p + ", videoStartPosition=" + this.f9539q + ", videoSize=" + this.f9540r;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f9536n);
        parcel.writeLong(this.f9537o);
        parcel.writeLong(this.f9538p);
        parcel.writeLong(this.f9539q);
        parcel.writeLong(this.f9540r);
    }

    public C0706a(Parcel parcel) {
        this.f9536n = parcel.readLong();
        this.f9537o = parcel.readLong();
        this.f9538p = parcel.readLong();
        this.f9539q = parcel.readLong();
        this.f9540r = parcel.readLong();
    }
}
