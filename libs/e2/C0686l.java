package e2;

import android.os.Parcel;
import android.os.Parcelable;
import x1.y;

/* renamed from: e2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0686l extends AbstractC0683i {
    public static final Parcelable.Creator<C0686l> CREATOR = new C0685k(0);

    /* renamed from: o, reason: collision with root package name */
    public final String f9276o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9277p;

    /* renamed from: q, reason: collision with root package name */
    public final String f9278q;

    public C0686l(String str, String str2, String str3) {
        super("----");
        this.f9276o = str;
        this.f9277p = str2;
        this.f9278q = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0686l.class != obj.getClass()) {
            return false;
        }
        C0686l c0686l = (C0686l) obj;
        return y.a(this.f9277p, c0686l.f9277p) && y.a(this.f9276o, c0686l.f9276o) && y.a(this.f9278q, c0686l.f9278q);
    }

    public final int hashCode() {
        String str = this.f9276o;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9277p;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9278q;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // e2.AbstractC0683i
    public final String toString() {
        return this.f9273n + ": domain=" + this.f9276o + ", description=" + this.f9277p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9273n);
        parcel.writeString(this.f9276o);
        parcel.writeString(this.f9278q);
    }

    public C0686l(Parcel parcel) {
        super("----");
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f9276o = readString;
        this.f9277p = parcel.readString();
        this.f9278q = parcel.readString();
    }
}
