package f2;

import android.os.Parcel;
import android.os.Parcelable;
import e2.C0685k;
import java.util.ArrayList;
import java.util.List;
import u1.K;

/* renamed from: f2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0708c implements K {
    public static final Parcelable.Creator<C0708c> CREATOR = new C0685k(6);

    /* renamed from: n, reason: collision with root package name */
    public final List f9544n;

    public C0708c(ArrayList arrayList) {
        this.f9544n = arrayList;
        boolean z4 = false;
        if (!arrayList.isEmpty()) {
            long j5 = ((C0707b) arrayList.get(0)).f9542o;
            int i5 = 1;
            while (true) {
                if (i5 >= arrayList.size()) {
                    break;
                }
                if (((C0707b) arrayList.get(i5)).f9541n < j5) {
                    z4 = true;
                    break;
                } else {
                    j5 = ((C0707b) arrayList.get(i5)).f9542o;
                    i5++;
                }
            }
        }
        x1.c.d(!z4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0708c.class != obj.getClass()) {
            return false;
        }
        return this.f9544n.equals(((C0708c) obj).f9544n);
    }

    public final int hashCode() {
        return this.f9544n.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f9544n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeList(this.f9544n);
    }
}
