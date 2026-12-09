package u1;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;

/* loaded from: classes.dex */
public final class a0 implements Comparable, Parcelable {
    public static final Parcelable.Creator<a0> CREATOR = new C0685k(20);

    /* renamed from: q, reason: collision with root package name */
    public static final String f15140q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f15141r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f15142s;

    /* renamed from: n, reason: collision with root package name */
    public final int f15143n;

    /* renamed from: o, reason: collision with root package name */
    public final int f15144o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15145p;

    static {
        int i5 = x1.y.f16720a;
        f15140q = Integer.toString(0, 36);
        f15141r = Integer.toString(1, 36);
        f15142s = Integer.toString(2, 36);
    }

    public a0(int i5, int i6, int i7) {
        this.f15143n = i5;
        this.f15144o = i6;
        this.f15145p = i7;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a0 a0Var = (a0) obj;
        int i5 = this.f15143n - a0Var.f15143n;
        if (i5 != 0) {
            return i5;
        }
        int i6 = this.f15144o - a0Var.f15144o;
        return i6 == 0 ? this.f15145p - a0Var.f15145p : i6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f15143n == a0Var.f15143n && this.f15144o == a0Var.f15144o && this.f15145p == a0Var.f15145p;
    }

    public final int hashCode() {
        return (((this.f15143n * 31) + this.f15144o) * 31) + this.f15145p;
    }

    public final String toString() {
        return this.f15143n + "." + this.f15144o + "." + this.f15145p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f15143n);
        parcel.writeInt(this.f15144o);
        parcel.writeInt(this.f15145p);
    }

    public a0(Parcel parcel) {
        this.f15143n = parcel.readInt();
        this.f15144o = parcel.readInt();
        this.f15145p = parcel.readInt();
    }
}
