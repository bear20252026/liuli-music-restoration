package u1;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import java.util.Arrays;
import java.util.UUID;

/* renamed from: u1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1525l implements Parcelable {
    public static final Parcelable.Creator<C1525l> CREATOR = new C0685k(18);

    /* renamed from: n, reason: collision with root package name */
    public int f15277n;

    /* renamed from: o, reason: collision with root package name */
    public final UUID f15278o;

    /* renamed from: p, reason: collision with root package name */
    public final String f15279p;

    /* renamed from: q, reason: collision with root package name */
    public final String f15280q;

    /* renamed from: r, reason: collision with root package name */
    public final byte[] f15281r;

    public C1525l(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f15278o = uuid;
        this.f15279p = str;
        str2.getClass();
        this.f15280q = M.i(str2);
        this.f15281r = bArr;
    }

    public final boolean a(UUID uuid) {
        UUID uuid2 = AbstractC1521h.f15228a;
        UUID uuid3 = this.f15278o;
        return uuid2.equals(uuid3) || uuid.equals(uuid3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1525l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C1525l c1525l = (C1525l) obj;
        return x1.y.a(this.f15279p, c1525l.f15279p) && x1.y.a(this.f15280q, c1525l.f15280q) && x1.y.a(this.f15278o, c1525l.f15278o) && Arrays.equals(this.f15281r, c1525l.f15281r);
    }

    public final int hashCode() {
        if (this.f15277n == 0) {
            int hashCode = this.f15278o.hashCode() * 31;
            String str = this.f15279p;
            this.f15277n = Arrays.hashCode(this.f15281r) + B1.s.a((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f15280q);
        }
        return this.f15277n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        UUID uuid = this.f15278o;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f15279p);
        parcel.writeString(this.f15280q);
        parcel.writeByteArray(this.f15281r);
    }

    public C1525l(Parcel parcel) {
        this.f15278o = new UUID(parcel.readLong(), parcel.readLong());
        this.f15279p = parcel.readString();
        String readString = parcel.readString();
        int i5 = x1.y.f16720a;
        this.f15280q = readString;
        this.f15281r = parcel.createByteArray();
    }
}
