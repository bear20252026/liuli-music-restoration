package e2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import u1.I;
import x1.y;

/* renamed from: e2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0675a extends AbstractC0683i {
    public static final Parcelable.Creator<C0675a> CREATOR = new C0021j(24);

    /* renamed from: o, reason: collision with root package name */
    public final String f9245o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9246p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9247q;

    /* renamed from: r, reason: collision with root package name */
    public final byte[] f9248r;

    public C0675a(String str, String str2, int i5, byte[] bArr) {
        super("APIC");
        this.f9245o = str;
        this.f9246p = str2;
        this.f9247q = i5;
        this.f9248r = bArr;
    }

    @Override // u1.K
    public final void c(I i5) {
        i5.b(this.f9248r, this.f9247q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0675a.class != obj.getClass()) {
            return false;
        }
        C0675a c0675a = (C0675a) obj;
        return this.f9247q == c0675a.f9247q && y.a(this.f9245o, c0675a.f9245o) && y.a(this.f9246p, c0675a.f9246p) && Arrays.equals(this.f9248r, c0675a.f9248r);
    }

    public final int hashCode() {
        int i5 = (527 + this.f9247q) * 31;
        String str = this.f9245o;
        int hashCode = (i5 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9246p;
        return Arrays.hashCode(this.f9248r) + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // e2.AbstractC0683i
    public final String toString() {
        return this.f9273n + ": mimeType=" + this.f9245o + ", description=" + this.f9246p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9245o);
        parcel.writeString(this.f9246p);
        parcel.writeInt(this.f9247q);
        parcel.writeByteArray(this.f9248r);
    }

    public C0675a(Parcel parcel) {
        super("APIC");
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f9245o = readString;
        this.f9246p = parcel.readString();
        this.f9247q = parcel.readInt();
        this.f9248r = parcel.createByteArray();
    }
}
