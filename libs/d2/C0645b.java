package d2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import u1.I;
import u1.K;
import x1.y;

/* renamed from: d2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0645b implements K {
    public static final Parcelable.Creator<C0645b> CREATOR = new C0021j(22);

    /* renamed from: n, reason: collision with root package name */
    public final int f9166n;

    /* renamed from: o, reason: collision with root package name */
    public final String f9167o;

    /* renamed from: p, reason: collision with root package name */
    public final String f9168p;

    /* renamed from: q, reason: collision with root package name */
    public final String f9169q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f9170r;

    /* renamed from: s, reason: collision with root package name */
    public final int f9171s;

    public C0645b(int i5, String str, String str2, String str3, boolean z4, int i6) {
        x1.c.d(i6 == -1 || i6 > 0);
        this.f9166n = i5;
        this.f9167o = str;
        this.f9168p = str2;
        this.f9169q = str3;
        this.f9170r = z4;
        this.f9171s = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static d2.C0645b a(java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.C0645b.a(java.util.Map):d2.b");
    }

    @Override // u1.K
    public final void c(I i5) {
        String str = this.f9168p;
        if (str != null) {
            i5.f14976F = str;
        }
        String str2 = this.f9167o;
        if (str2 != null) {
            i5.f14974D = str2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0645b.class != obj.getClass()) {
            return false;
        }
        C0645b c0645b = (C0645b) obj;
        return this.f9166n == c0645b.f9166n && y.a(this.f9167o, c0645b.f9167o) && y.a(this.f9168p, c0645b.f9168p) && y.a(this.f9169q, c0645b.f9169q) && this.f9170r == c0645b.f9170r && this.f9171s == c0645b.f9171s;
    }

    public final int hashCode() {
        int i5 = (527 + this.f9166n) * 31;
        String str = this.f9167o;
        int hashCode = (i5 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9168p;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9169q;
        return ((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f9170r ? 1 : 0)) * 31) + this.f9171s;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f9168p + "\", genre=\"" + this.f9167o + "\", bitrate=" + this.f9166n + ", metadataInterval=" + this.f9171s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f9166n);
        parcel.writeString(this.f9167o);
        parcel.writeString(this.f9168p);
        parcel.writeString(this.f9169q);
        int i6 = y.f16720a;
        parcel.writeInt(this.f9170r ? 1 : 0);
        parcel.writeInt(this.f9171s);
    }

    public C0645b(Parcel parcel) {
        this.f9166n = parcel.readInt();
        this.f9167o = parcel.readString();
        this.f9168p = parcel.readString();
        this.f9169q = parcel.readString();
        int i5 = y.f16720a;
        this.f9170r = parcel.readInt() != 0;
        this.f9171s = parcel.readInt();
    }
}
