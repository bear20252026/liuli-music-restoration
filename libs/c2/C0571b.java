package c2;

import A2.C0021j;
import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import u1.I;
import u1.K;
import x1.y;

/* renamed from: c2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0571b implements K {
    public static final Parcelable.Creator<C0571b> CREATOR = new C0021j(21);

    /* renamed from: n, reason: collision with root package name */
    public final String f8788n;

    /* renamed from: o, reason: collision with root package name */
    public final String f8789o;

    public C0571b(String str, String str2) {
        this.f8788n = android.support.v4.media.session.b.E(str);
        this.f8789o = str2;
    }

    @Override // u1.K
    public final void c(I i5) {
        String str = this.f8788n;
        str.getClass();
        String str2 = this.f8789o;
        char c5 = 65535;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    c5 = 0;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c5 = 1;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c5 = 2;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c5 = 3;
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c5 = 4;
                    break;
                }
                break;
        }
        switch (c5) {
            case 0:
                i5.f14980c = str2;
                return;
            case 1:
                i5.f14978a = str2;
                return;
            case 2:
                i5.f14984g = str2;
                return;
            case 3:
                i5.f14981d = str2;
                return;
            case 4:
                i5.f14979b = str2;
                return;
            default:
                return;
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
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0571b c0571b = (C0571b) obj;
        return this.f8788n.equals(c0571b.f8788n) && this.f8789o.equals(c0571b.f8789o);
    }

    public final int hashCode() {
        return this.f8789o.hashCode() + s.a(527, 31, this.f8788n);
    }

    public final String toString() {
        return "VC: " + this.f8788n + "=" + this.f8789o;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f8788n);
        parcel.writeString(this.f8789o);
    }

    public C0571b(Parcel parcel) {
        String readString = parcel.readString();
        int i5 = y.f16720a;
        this.f8788n = readString;
        this.f8789o = parcel.readString();
    }
}
