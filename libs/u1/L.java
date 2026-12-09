package u1;

import android.os.Parcel;
import android.os.Parcelable;
import e1.AbstractC0672c;
import e2.C0685k;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class L implements Parcelable {
    public static final Parcelable.Creator<L> CREATOR = new C0685k(19);

    /* renamed from: n, reason: collision with root package name */
    public final K[] f15072n;

    /* renamed from: o, reason: collision with root package name */
    public final long f15073o;

    public L(K... kArr) {
        this(-9223372036854775807L, kArr);
    }

    public final L a(K... kArr) {
        if (kArr.length == 0) {
            return this;
        }
        int i5 = x1.y.f16720a;
        K[] kArr2 = this.f15072n;
        Object[] copyOf = Arrays.copyOf(kArr2, kArr2.length + kArr.length);
        System.arraycopy(kArr, 0, copyOf, kArr2.length, kArr.length);
        return new L(this.f15073o, (K[]) copyOf);
    }

    public final L d(L l5) {
        return l5 == null ? this : a(l5.f15072n);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final K e(int i5) {
        return this.f15072n[i5];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || L.class != obj.getClass()) {
            return false;
        }
        L l5 = (L) obj;
        return Arrays.equals(this.f15072n, l5.f15072n) && this.f15073o == l5.f15073o;
    }

    public final int g() {
        return this.f15072n.length;
    }

    public final int hashCode() {
        return AbstractC0672c.v(this.f15073o) + (Arrays.hashCode(this.f15072n) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.f15072n));
        long j5 = this.f15073o;
        if (j5 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j5;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        K[] kArr = this.f15072n;
        parcel.writeInt(kArr.length);
        for (K k5 : kArr) {
            parcel.writeParcelable(k5, 0);
        }
        parcel.writeLong(this.f15073o);
    }

    public L(long j5, K... kArr) {
        this.f15073o = j5;
        this.f15072n = kArr;
    }

    public L(List list) {
        this((K[]) list.toArray(new K[0]));
    }

    public L(Parcel parcel) {
        this.f15072n = new K[parcel.readInt()];
        int i5 = 0;
        while (true) {
            K[] kArr = this.f15072n;
            if (i5 < kArr.length) {
                kArr[i5] = (K) parcel.readParcelable(K.class.getClassLoader());
                i5++;
            } else {
                this.f15073o = parcel.readLong();
                return;
            }
        }
    }
}
