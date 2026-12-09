package Z0;

import android.app.Notification;
import android.os.Parcel;
import b.C0528a;
import b.InterfaceC0530c;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f7980a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7981b = 1001;

    /* renamed from: c, reason: collision with root package name */
    public final String f7982c = null;

    /* renamed from: d, reason: collision with root package name */
    public final Notification f7983d;

    public o(String str, Notification notification) {
        this.f7980a = str;
        this.f7983d = notification;
    }

    public final void a(InterfaceC0530c interfaceC0530c) {
        String str = this.f7980a;
        int i5 = this.f7981b;
        String str2 = this.f7982c;
        C0528a c0528a = (C0528a) interfaceC0530c;
        c0528a.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0530c.f8608a);
            obtain.writeString(str);
            obtain.writeInt(i5);
            obtain.writeString(str2);
            Notification notification = this.f7983d;
            if (notification != null) {
                obtain.writeInt(1);
                notification.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            c0528a.f8606c.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f7980a);
        sb.append(", id:");
        sb.append(this.f7981b);
        sb.append(", tag:");
        return B1.s.l(sb, this.f7982c, "]");
    }
}
