package b2;

import A2.C0021j;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import u1.C1529p;
import u1.C1530q;
import u1.K;
import u1.M;
import x1.y;

/* renamed from: b2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0541a implements K {
    public static final Parcelable.Creator<C0541a> CREATOR;

    /* renamed from: t, reason: collision with root package name */
    public static final C1530q f8657t;

    /* renamed from: u, reason: collision with root package name */
    public static final C1530q f8658u;

    /* renamed from: n, reason: collision with root package name */
    public final String f8659n;

    /* renamed from: o, reason: collision with root package name */
    public final String f8660o;

    /* renamed from: p, reason: collision with root package name */
    public final long f8661p;

    /* renamed from: q, reason: collision with root package name */
    public final long f8662q;

    /* renamed from: r, reason: collision with root package name */
    public final byte[] f8663r;

    /* renamed from: s, reason: collision with root package name */
    public int f8664s;

    static {
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i("application/id3");
        f8657t = c1529p.a();
        C1529p c1529p2 = new C1529p();
        c1529p2.f15406m = M.i("application/x-scte35");
        f8658u = c1529p2.a();
        CREATOR = new C0021j(18);
    }

    public C0541a(String str, String str2, long j5, long j6, byte[] bArr) {
        this.f8659n = str;
        this.f8660o = str2;
        this.f8661p = j5;
        this.f8662q = j6;
        this.f8663r = bArr;
    }

    @Override // u1.K
    public final C1530q b() {
        String str = this.f8659n;
        str.getClass();
        char c5 = 65535;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    c5 = 0;
                    break;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    c5 = 1;
                    break;
                }
                break;
            case 1303648457:
                if (str.equals("https://developer.apple.com/streaming/emsg-id3")) {
                    c5 = 2;
                    break;
                }
                break;
        }
        switch (c5) {
            case 0:
                return f8658u;
            case 1:
            case 2:
                return f8657t;
            default:
                return null;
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
        if (obj == null || C0541a.class != obj.getClass()) {
            return false;
        }
        C0541a c0541a = (C0541a) obj;
        return this.f8661p == c0541a.f8661p && this.f8662q == c0541a.f8662q && y.a(this.f8659n, c0541a.f8659n) && y.a(this.f8660o, c0541a.f8660o) && Arrays.equals(this.f8663r, c0541a.f8663r);
    }

    @Override // u1.K
    public final byte[] f() {
        if (b() != null) {
            return this.f8663r;
        }
        return null;
    }

    public final int hashCode() {
        if (this.f8664s == 0) {
            String str = this.f8659n;
            int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f8660o;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j5 = this.f8661p;
            int i5 = (hashCode2 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.f8662q;
            this.f8664s = Arrays.hashCode(this.f8663r) + ((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31);
        }
        return this.f8664s;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f8659n + ", id=" + this.f8662q + ", durationMs=" + this.f8661p + ", value=" + this.f8660o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f8659n);
        parcel.writeString(this.f8660o);
        parcel.writeLong(this.f8661p);
        parcel.writeLong(this.f8662q);
        parcel.writeByteArray(this.f8663r);
    }

    public C0541a(Parcel parcel) {
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f8659n = readString;
        this.f8660o = parcel.readString();
        this.f8661p = parcel.readLong();
        this.f8662q = parcel.readLong();
        this.f8663r = parcel.createByteArray();
    }
}
