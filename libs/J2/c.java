package J2;

import B1.s;
import android.os.Parcel;
import android.util.SparseIntArray;
import m.C0993G;
import m.C1000e;

/* loaded from: classes.dex */
public final class c extends b {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f3378d;

    /* renamed from: e, reason: collision with root package name */
    public final Parcel f3379e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3380f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3381g;

    /* renamed from: h, reason: collision with root package name */
    public final String f3382h;

    /* renamed from: i, reason: collision with root package name */
    public int f3383i;

    /* renamed from: j, reason: collision with root package name */
    public int f3384j;

    /* renamed from: k, reason: collision with root package name */
    public int f3385k;

    /* JADX WARN: Type inference failed for: r5v0, types: [m.e, m.G] */
    /* JADX WARN: Type inference failed for: r6v0, types: [m.e, m.G] */
    /* JADX WARN: Type inference failed for: r7v0, types: [m.e, m.G] */
    public c(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0993G(0), new C0993G(0), new C0993G(0));
    }

    @Override // J2.b
    public final c a() {
        Parcel parcel = this.f3379e;
        int dataPosition = parcel.dataPosition();
        int i5 = this.f3384j;
        if (i5 == this.f3380f) {
            i5 = this.f3381g;
        }
        return new c(parcel, dataPosition, i5, s.l(new StringBuilder(), this.f3382h, "  "), this.f3375a, this.f3376b, this.f3377c);
    }

    @Override // J2.b
    public final boolean e(int i5) {
        while (this.f3384j < this.f3381g) {
            int i6 = this.f3385k;
            if (i6 == i5) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i5)) > 0) {
                return false;
            }
            int i7 = this.f3384j;
            Parcel parcel = this.f3379e;
            parcel.setDataPosition(i7);
            int readInt = parcel.readInt();
            this.f3385k = parcel.readInt();
            this.f3384j += readInt;
        }
        return this.f3385k == i5;
    }

    @Override // J2.b
    public final void i(int i5) {
        int i6 = this.f3383i;
        SparseIntArray sparseIntArray = this.f3378d;
        Parcel parcel = this.f3379e;
        if (i6 >= 0) {
            int i7 = sparseIntArray.get(i6);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i7);
            parcel.writeInt(dataPosition - i7);
            parcel.setDataPosition(dataPosition);
        }
        this.f3383i = i5;
        sparseIntArray.put(i5, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i5);
    }

    public c(Parcel parcel, int i5, int i6, String str, C1000e c1000e, C1000e c1000e2, C1000e c1000e3) {
        super(c1000e, c1000e2, c1000e3);
        this.f3378d = new SparseIntArray();
        this.f3383i = -1;
        this.f3385k = -1;
        this.f3379e = parcel;
        this.f3380f = i5;
        this.f3381g = i6;
        this.f3384j = i5;
        this.f3382h = str;
    }
}
