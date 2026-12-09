package T2;

import A2.C0021j;
import C3.l;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* loaded from: classes.dex */
public final class b implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<b> CREATOR = new C0021j(12);

    /* renamed from: n, reason: collision with root package name */
    public final String f7221n;

    /* renamed from: o, reason: collision with root package name */
    public final Map f7222o;

    public b(String str, Map map) {
        this.f7221n = str;
        this.f7222o = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (l.a(this.f7221n, bVar.f7221n) && l.a(this.f7222o, bVar.f7222o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7222o.hashCode() + (this.f7221n.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.f7221n + ", extras=" + this.f7222o + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f7221n);
        Map map = this.f7222o;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }
}
