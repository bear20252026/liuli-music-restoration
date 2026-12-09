package e2;

import A2.C0021j;
import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: e2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0676b extends AbstractC0683i {
    public static final Parcelable.Creator<C0676b> CREATOR = new C0021j(25);

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f9249o;

    public C0676b(String str, byte[] bArr) {
        super(str);
        this.f9249o = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0676b.class != obj.getClass()) {
            return false;
        }
        C0676b c0676b = (C0676b) obj;
        return this.f9273n.equals(c0676b.f9273n) && Arrays.equals(this.f9249o, c0676b.f9249o);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f9249o) + s.a(527, 31, this.f9273n);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9273n);
        parcel.writeByteArray(this.f9249o);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0676b(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.readString()
            int r1 = x1.y.f16720a
            r2.<init>(r0)
            byte[] r3 = r3.createByteArray()
            r2.f9249o = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.C0676b.<init>(android.os.Parcel):void");
    }
}
