package g2;

import B1.s;
import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class e extends AbstractC0751b {
    public static final Parcelable.Creator<e> CREATOR = new C0685k(12);

    /* renamed from: n, reason: collision with root package name */
    public final long f9706n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f9707o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f9708p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f9709q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f9710r;

    /* renamed from: s, reason: collision with root package name */
    public final long f9711s;

    /* renamed from: t, reason: collision with root package name */
    public final long f9712t;

    /* renamed from: u, reason: collision with root package name */
    public final List f9713u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f9714v;

    /* renamed from: w, reason: collision with root package name */
    public final long f9715w;

    /* renamed from: x, reason: collision with root package name */
    public final int f9716x;

    /* renamed from: y, reason: collision with root package name */
    public final int f9717y;

    /* renamed from: z, reason: collision with root package name */
    public final int f9718z;

    public e(long j5, boolean z4, boolean z5, boolean z6, boolean z7, long j6, long j7, List list, boolean z8, long j8, int i5, int i6, int i7) {
        this.f9706n = j5;
        this.f9707o = z4;
        this.f9708p = z5;
        this.f9709q = z6;
        this.f9710r = z7;
        this.f9711s = j6;
        this.f9712t = j7;
        this.f9713u = Collections.unmodifiableList(list);
        this.f9714v = z8;
        this.f9715w = j8;
        this.f9716x = i5;
        this.f9717y = i6;
        this.f9718z = i7;
    }

    @Override // g2.AbstractC0751b
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.f9711s);
        sb.append(", programSplicePlaybackPositionUs= ");
        return s.f(this.f9712t, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(this.f9706n);
        parcel.writeByte(this.f9707o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9708p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9709q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9710r ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9711s);
        parcel.writeLong(this.f9712t);
        List list = this.f9713u;
        int size = list.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = (d) list.get(i6);
            parcel.writeInt(dVar.f9703a);
            parcel.writeLong(dVar.f9704b);
            parcel.writeLong(dVar.f9705c);
        }
        parcel.writeByte(this.f9714v ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f9715w);
        parcel.writeInt(this.f9716x);
        parcel.writeInt(this.f9717y);
        parcel.writeInt(this.f9718z);
    }

    public e(Parcel parcel) {
        this.f9706n = parcel.readLong();
        this.f9707o = parcel.readByte() == 1;
        this.f9708p = parcel.readByte() == 1;
        this.f9709q = parcel.readByte() == 1;
        this.f9710r = parcel.readByte() == 1;
        this.f9711s = parcel.readLong();
        this.f9712t = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i5 = 0; i5 < readInt; i5++) {
            arrayList.add(new d(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f9713u = Collections.unmodifiableList(arrayList);
        this.f9714v = parcel.readByte() == 1;
        this.f9715w = parcel.readLong();
        this.f9716x = parcel.readInt();
        this.f9717y = parcel.readInt();
        this.f9718z = parcel.readInt();
    }
}
