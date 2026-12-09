package e2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import x1.y;

/* renamed from: e2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0687m extends AbstractC0683i {
    public static final Parcelable.Creator<C0687m> CREATOR = new C0685k(1);

    /* renamed from: o, reason: collision with root package name */
    public final int f9279o;

    /* renamed from: p, reason: collision with root package name */
    public final int f9280p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9281q;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f9282r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f9283s;

    public C0687m(int i5, int i6, int i7, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f9279o = i5;
        this.f9280p = i6;
        this.f9281q = i7;
        this.f9282r = iArr;
        this.f9283s = iArr2;
    }

    @Override // e2.AbstractC0683i, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0687m.class != obj.getClass()) {
            return false;
        }
        C0687m c0687m = (C0687m) obj;
        return this.f9279o == c0687m.f9279o && this.f9280p == c0687m.f9280p && this.f9281q == c0687m.f9281q && Arrays.equals(this.f9282r, c0687m.f9282r) && Arrays.equals(this.f9283s, c0687m.f9283s);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9283s) + ((Arrays.hashCode(this.f9282r) + ((((((527 + this.f9279o) * 31) + this.f9280p) * 31) + this.f9281q) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f9279o);
        parcel.writeInt(this.f9280p);
        parcel.writeInt(this.f9281q);
        parcel.writeIntArray(this.f9282r);
        parcel.writeIntArray(this.f9283s);
    }

    public C0687m(Parcel parcel) {
        super("MLLT");
        this.f9279o = parcel.readInt();
        this.f9280p = parcel.readInt();
        this.f9281q = parcel.readInt();
        int[] createIntArray = parcel.createIntArray();
        int i5 = y.f16720a;
        this.f9282r = createIntArray;
        this.f9283s = parcel.createIntArray();
    }
}
