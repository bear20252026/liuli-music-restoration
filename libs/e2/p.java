package e2;

import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import x1.y;

/* loaded from: classes.dex */
public final class p extends AbstractC0683i {
    public static final Parcelable.Creator<p> CREATOR = new C0685k(4);

    /* renamed from: o, reason: collision with root package name */
    public final String f9288o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9289p;

    public p(String str, String str2, String str3) {
        super(str);
        this.f9288o = str2;
        this.f9289p = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.f9273n.equals(pVar.f9273n) && y.a(this.f9288o, pVar.f9288o) && y.a(this.f9289p, pVar.f9289p);
    }

    public final int hashCode() {
        int a5 = s.a(527, 31, this.f9273n);
        String str = this.f9288o;
        int hashCode = (a5 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9289p;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // e2.AbstractC0683i
    public final String toString() {
        return this.f9273n + ": url=" + this.f9289p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9273n);
        parcel.writeString(this.f9288o);
        parcel.writeString(this.f9289p);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.readString()
            int r1 = x1.y.f16720a
            r2.<init>(r0)
            java.lang.String r0 = r3.readString()
            r2.f9288o = r0
            java.lang.String r3 = r3.readString()
            r2.f9289p = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.p.<init>(android.os.Parcel):void");
    }
}
