package N;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: N.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0347d0 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5618a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f5618a) {
            case 0:
                return new C0349e0(parcel.readFloat());
            case 1:
                return new C0351f0(parcel.readInt());
            default:
                return new C0353g0(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f5618a) {
            case 0:
                return new C0349e0[i5];
            case 1:
                return new C0351f0[i5];
            default:
                return new C0353g0[i5];
        }
    }
}
