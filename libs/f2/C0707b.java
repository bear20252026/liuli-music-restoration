package f2;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import java.util.Arrays;
import java.util.Locale;
import x1.y;

/* renamed from: f2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0707b implements Parcelable {
    public static final Parcelable.Creator<C0707b> CREATOR = new C0685k(7);

    /* renamed from: n, reason: collision with root package name */
    public final long f9541n;

    /* renamed from: o, reason: collision with root package name */
    public final long f9542o;

    /* renamed from: p, reason: collision with root package name */
    public final int f9543p;

    public C0707b(int i5, long j5, long j6) {
        x1.c.d(j5 < j6);
        this.f9541n = j5;
        this.f9542o = j6;
        this.f9543p = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0707b.class != obj.getClass()) {
            return false;
        }
        C0707b c0707b = (C0707b) obj;
        return this.f9541n == c0707b.f9541n && this.f9542o == c0707b.f9542o && this.f9543p == c0707b.f9543p;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f9541n), Long.valueOf(this.f9542o), Integer.valueOf(this.f9543p)});
    }

    public final String toString() {
        int i5 = y.f16720a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f9541n + ", endTimeMs=" + this.f9542o + ", speedDivisor=" + this.f9543p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f9541n);
        parcel.writeLong(this.f9542o);
        parcel.writeInt(this.f9543p);
    }
}
