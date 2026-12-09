package g2;

import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import x1.y;

/* renamed from: g2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0750a extends AbstractC0751b {
    public static final Parcelable.Creator<C0750a> CREATOR = new C0685k(11);

    /* renamed from: n, reason: collision with root package name */
    public final long f9697n;

    /* renamed from: o, reason: collision with root package name */
    public final long f9698o;

    /* renamed from: p, reason: collision with root package name */
    public final byte[] f9699p;

    public C0750a(long j5, byte[] bArr, long j6) {
        this.f9697n = j6;
        this.f9698o = j5;
        this.f9699p = bArr;
    }

    @Override // g2.AbstractC0751b
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb.append(this.f9697n);
        sb.append(", identifier= ");
        return s.f(this.f9698o, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f9697n);
        parcel.writeLong(this.f9698o);
        parcel.writeByteArray(this.f9699p);
    }

    public C0750a(Parcel parcel) {
        this.f9697n = parcel.readLong();
        this.f9698o = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        int i5 = y.f16720a;
        this.f9699p = createByteArray;
    }
}
