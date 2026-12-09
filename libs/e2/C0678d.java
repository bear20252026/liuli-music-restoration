package e2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import x1.y;

/* renamed from: e2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0678d extends AbstractC0683i {
    public static final Parcelable.Creator<C0678d> CREATOR = new C0021j(27);

    /* renamed from: o, reason: collision with root package name */
    public final String f9256o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f9257p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f9258q;

    /* renamed from: r, reason: collision with root package name */
    public final String[] f9259r;

    /* renamed from: s, reason: collision with root package name */
    public final AbstractC0683i[] f9260s;

    public C0678d(String str, boolean z4, boolean z5, String[] strArr, AbstractC0683i[] abstractC0683iArr) {
        super("CTOC");
        this.f9256o = str;
        this.f9257p = z4;
        this.f9258q = z5;
        this.f9259r = strArr;
        this.f9260s = abstractC0683iArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0678d.class != obj.getClass()) {
            return false;
        }
        C0678d c0678d = (C0678d) obj;
        return this.f9257p == c0678d.f9257p && this.f9258q == c0678d.f9258q && y.a(this.f9256o, c0678d.f9256o) && Arrays.equals(this.f9259r, c0678d.f9259r) && Arrays.equals(this.f9260s, c0678d.f9260s);
    }

    public final int hashCode() {
        int i5 = (((527 + (this.f9257p ? 1 : 0)) * 31) + (this.f9258q ? 1 : 0)) * 31;
        String str = this.f9256o;
        return i5 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9256o);
        parcel.writeByte(this.f9257p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9258q ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f9259r);
        AbstractC0683i[] abstractC0683iArr = this.f9260s;
        parcel.writeInt(abstractC0683iArr.length);
        for (AbstractC0683i abstractC0683i : abstractC0683iArr) {
            parcel.writeParcelable(abstractC0683i, 0);
        }
    }

    public C0678d(Parcel parcel) {
        super("CTOC");
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f9256o = readString;
        this.f9257p = parcel.readByte() != 0;
        this.f9258q = parcel.readByte() != 0;
        this.f9259r = parcel.createStringArray();
        int readInt = parcel.readInt();
        this.f9260s = new AbstractC0683i[readInt];
        for (int i6 = 0; i6 < readInt; i6++) {
            this.f9260s[i6] = (AbstractC0683i) parcel.readParcelable(AbstractC0683i.class.getClassLoader());
        }
    }
}
