package g2;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class i extends AbstractC0751b {
    public static final Parcelable.Creator<i> CREATOR = new C0685k(14);

    /* renamed from: n, reason: collision with root package name */
    public final List f9732n;

    public i(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i5 = 0; i5 < readInt; i5++) {
            arrayList.add(new h(parcel));
        }
        this.f9732n = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        List list = this.f9732n;
        int size = list.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = (h) list.get(i6);
            parcel.writeLong(hVar.f9721a);
            parcel.writeByte(hVar.f9722b ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f9723c ? (byte) 1 : (byte) 0);
            parcel.writeByte(hVar.f9724d ? (byte) 1 : (byte) 0);
            List list2 = hVar.f9726f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i7 = 0; i7 < size2; i7++) {
                g gVar = (g) list2.get(i7);
                parcel.writeInt(gVar.f9719a);
                parcel.writeLong(gVar.f9720b);
            }
            parcel.writeLong(hVar.f9725e);
            parcel.writeByte(hVar.f9727g ? (byte) 1 : (byte) 0);
            parcel.writeLong(hVar.f9728h);
            parcel.writeInt(hVar.f9729i);
            parcel.writeInt(hVar.f9730j);
            parcel.writeInt(hVar.f9731k);
        }
    }

    public i(ArrayList arrayList) {
        this.f9732n = Collections.unmodifiableList(arrayList);
    }
}
