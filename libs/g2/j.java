package g2;

import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import x1.r;

/* loaded from: classes.dex */
public final class j extends AbstractC0751b {
    public static final Parcelable.Creator<j> CREATOR = new C0685k(15);

    /* renamed from: n, reason: collision with root package name */
    public final long f9733n;

    /* renamed from: o, reason: collision with root package name */
    public final long f9734o;

    public j(long j5, long j6) {
        this.f9733n = j5;
        this.f9734o = j6;
    }

    public static long a(long j5, r rVar) {
        long u4 = rVar.u();
        if ((128 & u4) != 0) {
            return 8589934591L & ((((u4 & 1) << 32) | rVar.w()) + j5);
        }
        return -9223372036854775807L;
    }

    @Override // g2.AbstractC0751b
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb.append(this.f9733n);
        sb.append(", playbackPositionUs= ");
        return s.f(this.f9734o, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f9733n);
        parcel.writeLong(this.f9734o);
    }
}
