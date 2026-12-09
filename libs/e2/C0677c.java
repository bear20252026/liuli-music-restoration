package e2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import x1.y;

/* renamed from: e2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0677c extends AbstractC0683i {
    public static final Parcelable.Creator<C0677c> CREATOR = new C0021j(26);

    /* renamed from: o, reason: collision with root package name */
    public final String f9250o;

    /* renamed from: p, reason: collision with root package name */
    public final int f9251p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9252q;

    /* renamed from: r, reason: collision with root package name */
    public final long f9253r;

    /* renamed from: s, reason: collision with root package name */
    public final long f9254s;

    /* renamed from: t, reason: collision with root package name */
    public final AbstractC0683i[] f9255t;

    public C0677c(String str, int i5, int i6, long j5, long j6, AbstractC0683i[] abstractC0683iArr) {
        super("CHAP");
        this.f9250o = str;
        this.f9251p = i5;
        this.f9252q = i6;
        this.f9253r = j5;
        this.f9254s = j6;
        this.f9255t = abstractC0683iArr;
    }

    @Override // e2.AbstractC0683i, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0677c.class != obj.getClass()) {
            return false;
        }
        C0677c c0677c = (C0677c) obj;
        return this.f9251p == c0677c.f9251p && this.f9252q == c0677c.f9252q && this.f9253r == c0677c.f9253r && this.f9254s == c0677c.f9254s && y.a(this.f9250o, c0677c.f9250o) && Arrays.equals(this.f9255t, c0677c.f9255t);
    }

    public final int hashCode() {
        int i5 = (((((((527 + this.f9251p) * 31) + this.f9252q) * 31) + ((int) this.f9253r)) * 31) + ((int) this.f9254s)) * 31;
        String str = this.f9250o;
        return i5 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9250o);
        parcel.writeInt(this.f9251p);
        parcel.writeInt(this.f9252q);
        parcel.writeLong(this.f9253r);
        parcel.writeLong(this.f9254s);
        AbstractC0683i[] abstractC0683iArr = this.f9255t;
        parcel.writeInt(abstractC0683iArr.length);
        for (AbstractC0683i abstractC0683i : abstractC0683iArr) {
            parcel.writeParcelable(abstractC0683i, 0);
        }
    }

    public C0677c(Parcel parcel) {
        super("CHAP");
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f9250o = readString;
        this.f9251p = parcel.readInt();
        this.f9252q = parcel.readInt();
        this.f9253r = parcel.readLong();
        this.f9254s = parcel.readLong();
        int readInt = parcel.readInt();
        this.f9255t = new AbstractC0683i[readInt];
        for (int i6 = 0; i6 < readInt; i6++) {
            this.f9255t[i6] = (AbstractC0683i) parcel.readParcelable(AbstractC0683i.class.getClassLoader());
        }
    }
}
