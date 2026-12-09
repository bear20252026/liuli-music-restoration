package u1;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import c3.AbstractC0582K;
import c3.C0579H;
import java.util.List;

/* renamed from: u1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1520g extends Binder {

    /* renamed from: d, reason: collision with root package name */
    public static final int f15222d;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0582K f15223c;

    static {
        f15222d = x1.y.f16720a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public BinderC1520g(List list) {
        this.f15223c = AbstractC0582K.k(list);
    }

    public static AbstractC0582K a(IBinder iBinder) {
        int readInt;
        if (iBinder instanceof BinderC1520g) {
            return ((BinderC1520g) iBinder).f15223c;
        }
        C0579H j5 = AbstractC0582K.j();
        int i5 = 1;
        int i6 = 0;
        while (i5 != 0) {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInt(i6);
                try {
                    iBinder.transact(1, obtain, obtain2, 0);
                    while (true) {
                        readInt = obtain2.readInt();
                        if (readInt == 1) {
                            Bundle readBundle = obtain2.readBundle();
                            readBundle.getClass();
                            j5.a(readBundle);
                            i6++;
                        }
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    i5 = readInt;
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
        }
        return j5.h();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 != 1) {
            return super.onTransact(i5, parcel, parcel2, i6);
        }
        if (parcel2 == null) {
            return false;
        }
        AbstractC0582K abstractC0582K = this.f15223c;
        int size = abstractC0582K.size();
        int readInt = parcel.readInt();
        while (readInt < size && parcel2.dataSize() < f15222d) {
            parcel2.writeInt(1);
            parcel2.writeBundle((Bundle) abstractC0582K.get(readInt));
            readInt++;
        }
        parcel2.writeInt(readInt < size ? 2 : 0);
        return true;
    }
}
