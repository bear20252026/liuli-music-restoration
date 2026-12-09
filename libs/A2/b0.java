package A2;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class b0 implements Parcelable {
    public static final Parcelable.Creator<b0> CREATOR = new C0021j(3);

    /* renamed from: n, reason: collision with root package name */
    public final Q f204n;

    /* renamed from: o, reason: collision with root package name */
    public final long f205o;

    /* renamed from: p, reason: collision with root package name */
    public MediaSession.QueueItem f206p;

    public b0(MediaSession.QueueItem queueItem, Q q5, long j5) {
        if (q5 == null) {
            throw new IllegalArgumentException("Description cannot be null");
        }
        if (j5 != -1) {
            this.f204n = q5;
            this.f205o = j5;
            this.f206p = queueItem;
            return;
        }
        throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
    }

    public static ArrayList a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) it.next();
            arrayList.add(new b0(queueItem, Q.a(a0.b(queueItem)), a0.c(queueItem)));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
        sb.append(this.f204n);
        sb.append(", Id=");
        return B1.s.f(this.f205o, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        this.f204n.writeToParcel(parcel, i5);
        parcel.writeLong(this.f205o);
    }

    public b0(Parcel parcel) {
        this.f204n = Q.CREATOR.createFromParcel(parcel);
        this.f205o = parcel.readLong();
    }
}
