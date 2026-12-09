package u1;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* renamed from: u1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1526m implements Comparator, Parcelable {
    public static final Parcelable.Creator<C1526m> CREATOR = new C0685k(17);

    /* renamed from: n, reason: collision with root package name */
    public final C1525l[] f15310n;

    /* renamed from: o, reason: collision with root package name */
    public int f15311o;

    /* renamed from: p, reason: collision with root package name */
    public final String f15312p;

    /* renamed from: q, reason: collision with root package name */
    public final int f15313q;

    public C1526m(String str, boolean z4, C1525l... c1525lArr) {
        this.f15312p = str;
        c1525lArr = z4 ? (C1525l[]) c1525lArr.clone() : c1525lArr;
        this.f15310n = c1525lArr;
        this.f15313q = c1525lArr.length;
        Arrays.sort(c1525lArr, this);
    }

    public final C1526m a(String str) {
        return x1.y.a(this.f15312p, str) ? this : new C1526m(str, false, this.f15310n);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1525l c1525l = (C1525l) obj;
        C1525l c1525l2 = (C1525l) obj2;
        UUID uuid = AbstractC1521h.f15228a;
        return uuid.equals(c1525l.f15278o) ? uuid.equals(c1525l2.f15278o) ? 0 : 1 : c1525l.f15278o.compareTo(c1525l2.f15278o);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1526m.class != obj.getClass()) {
            return false;
        }
        C1526m c1526m = (C1526m) obj;
        return x1.y.a(this.f15312p, c1526m.f15312p) && Arrays.equals(this.f15310n, c1526m.f15310n);
    }

    public final int hashCode() {
        if (this.f15311o == 0) {
            String str = this.f15312p;
            this.f15311o = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f15310n);
        }
        return this.f15311o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f15312p);
        parcel.writeTypedArray(this.f15310n, 0);
    }

    public C1526m(Parcel parcel) {
        this.f15312p = parcel.readString();
        C1525l[] c1525lArr = (C1525l[]) parcel.createTypedArray(C1525l.CREATOR);
        int i5 = x1.y.f16720a;
        this.f15310n = c1525lArr;
        this.f15313q = c1525lArr.length;
    }
}
