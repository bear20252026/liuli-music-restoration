package N;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: N.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0355h0 implements Parcelable.ClassLoaderCreator {
    public static C0357i0 a(Parcel parcel, ClassLoader classLoader) {
        V v4;
        if (classLoader == null) {
            classLoader = C0355h0.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            v4 = V.f5592p;
        } else if (readInt == 1) {
            v4 = V.f5595s;
        } else {
            if (readInt != 2) {
                throw new IllegalStateException(B1.s.g("Unsupported MutableState policy ", readInt, " was restored"));
            }
            v4 = V.f5593q;
        }
        return new C0357i0(readValue, v4);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        return new C0357i0[i5];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
