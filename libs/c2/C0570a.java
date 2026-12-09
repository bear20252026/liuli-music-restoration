package c2;

import A2.C0021j;
import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import b3.AbstractC0545d;
import java.util.Arrays;
import u1.I;
import u1.K;
import u1.M;
import x1.r;
import x1.y;

/* renamed from: c2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0570a implements K {
    public static final Parcelable.Creator<C0570a> CREATOR = new C0021j(20);

    /* renamed from: n, reason: collision with root package name */
    public final int f8780n;

    /* renamed from: o, reason: collision with root package name */
    public final String f8781o;

    /* renamed from: p, reason: collision with root package name */
    public final String f8782p;

    /* renamed from: q, reason: collision with root package name */
    public final int f8783q;

    /* renamed from: r, reason: collision with root package name */
    public final int f8784r;

    /* renamed from: s, reason: collision with root package name */
    public final int f8785s;

    /* renamed from: t, reason: collision with root package name */
    public final int f8786t;

    /* renamed from: u, reason: collision with root package name */
    public final byte[] f8787u;

    public C0570a(int i5, String str, String str2, int i6, int i7, int i8, int i9, byte[] bArr) {
        this.f8780n = i5;
        this.f8781o = str;
        this.f8782p = str2;
        this.f8783q = i6;
        this.f8784r = i7;
        this.f8785s = i8;
        this.f8786t = i9;
        this.f8787u = bArr;
    }

    public static C0570a a(r rVar) {
        int g5 = rVar.g();
        String i5 = M.i(rVar.s(rVar.g(), AbstractC0545d.f8668a));
        String s5 = rVar.s(rVar.g(), AbstractC0545d.f8670c);
        int g6 = rVar.g();
        int g7 = rVar.g();
        int g8 = rVar.g();
        int g9 = rVar.g();
        int g10 = rVar.g();
        byte[] bArr = new byte[g10];
        rVar.e(bArr, 0, g10);
        return new C0570a(g5, i5, s5, g6, g7, g8, g9, bArr);
    }

    @Override // u1.K
    public final void c(I i5) {
        i5.b(this.f8787u, this.f8780n);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0570a.class != obj.getClass()) {
            return false;
        }
        C0570a c0570a = (C0570a) obj;
        return this.f8780n == c0570a.f8780n && this.f8781o.equals(c0570a.f8781o) && this.f8782p.equals(c0570a.f8782p) && this.f8783q == c0570a.f8783q && this.f8784r == c0570a.f8784r && this.f8785s == c0570a.f8785s && this.f8786t == c0570a.f8786t && Arrays.equals(this.f8787u, c0570a.f8787u);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8787u) + ((((((((s.a(s.a((527 + this.f8780n) * 31, 31, this.f8781o), 31, this.f8782p) + this.f8783q) * 31) + this.f8784r) * 31) + this.f8785s) * 31) + this.f8786t) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f8781o + ", description=" + this.f8782p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f8780n);
        parcel.writeString(this.f8781o);
        parcel.writeString(this.f8782p);
        parcel.writeInt(this.f8783q);
        parcel.writeInt(this.f8784r);
        parcel.writeInt(this.f8785s);
        parcel.writeInt(this.f8786t);
        parcel.writeByteArray(this.f8787u);
    }

    public C0570a(Parcel parcel) {
        this.f8780n = parcel.readInt();
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f8781o = readString;
        this.f8782p = parcel.readString();
        this.f8783q = parcel.readInt();
        this.f8784r = parcel.readInt();
        this.f8785s = parcel.readInt();
        this.f8786t = parcel.readInt();
        this.f8787u = parcel.createByteArray();
    }
}
