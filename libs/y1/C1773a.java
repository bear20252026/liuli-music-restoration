package y1;

import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import e4.l;
import java.util.Arrays;
import u1.K;
import x1.y;

/* renamed from: y1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1773a implements K {
    public static final Parcelable.Creator<C1773a> CREATOR = new C0685k(21);

    /* renamed from: n, reason: collision with root package name */
    public final String f17217n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f17218o;

    /* renamed from: p, reason: collision with root package name */
    public final int f17219p;

    /* renamed from: q, reason: collision with root package name */
    public final int f17220q;

    public C1773a(String str, byte[] bArr, int i5, int i6) {
        this.f17217n = str;
        this.f17218o = bArr;
        this.f17219p = i5;
        this.f17220q = i6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1773a.class != obj.getClass()) {
            return false;
        }
        C1773a c1773a = (C1773a) obj;
        return this.f17217n.equals(c1773a.f17217n) && Arrays.equals(this.f17218o, c1773a.f17218o) && this.f17219p == c1773a.f17219p && this.f17220q == c1773a.f17220q;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f17218o) + s.a(527, 31, this.f17217n)) * 31) + this.f17219p) * 31) + this.f17220q;
    }

    public final String toString() {
        String m2;
        byte[] bArr = this.f17218o;
        int i5 = this.f17220q;
        if (i5 == 1) {
            m2 = y.m(bArr);
        } else if (i5 == 23) {
            m2 = String.valueOf(Float.intBitsToFloat(l.B(bArr)));
        } else if (i5 != 67) {
            int i6 = y.f16720a;
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (int i7 = 0; i7 < bArr.length; i7++) {
                sb.append(Character.forDigit((bArr[i7] >> 4) & 15, 16));
                sb.append(Character.forDigit(bArr[i7] & 15, 16));
            }
            m2 = sb.toString();
        } else {
            m2 = String.valueOf(l.B(bArr));
        }
        return "mdta: key=" + this.f17217n + ", value=" + m2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f17217n);
        parcel.writeByteArray(this.f17218o);
        parcel.writeInt(this.f17219p);
        parcel.writeInt(this.f17220q);
    }

    public C1773a(Parcel parcel) {
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f17217n = readString;
        this.f17218o = parcel.createByteArray();
        this.f17219p = parcel.readInt();
        this.f17220q = parcel.readInt();
    }
}
