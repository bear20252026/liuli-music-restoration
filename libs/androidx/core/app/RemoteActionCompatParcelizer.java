package androidx.core.app;

import J2.b;
import J2.c;
import J2.d;
import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(b bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        d dVar = remoteActionCompat.f8499a;
        if (bVar.e(1)) {
            dVar = bVar.h();
        }
        remoteActionCompat.f8499a = (IconCompat) dVar;
        CharSequence charSequence = remoteActionCompat.f8500b;
        if (bVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f3379e);
        }
        remoteActionCompat.f8500b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f8501c;
        if (bVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((c) bVar).f3379e);
        }
        remoteActionCompat.f8501c = charSequence2;
        remoteActionCompat.f8502d = (PendingIntent) bVar.g(remoteActionCompat.f8502d, 4);
        boolean z4 = remoteActionCompat.f8503e;
        if (bVar.e(5)) {
            z4 = ((c) bVar).f3379e.readInt() != 0;
        }
        remoteActionCompat.f8503e = z4;
        boolean z5 = remoteActionCompat.f8504f;
        if (bVar.e(6)) {
            z5 = ((c) bVar).f3379e.readInt() != 0;
        }
        remoteActionCompat.f8504f = z5;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, b bVar) {
        bVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f8499a;
        bVar.i(1);
        bVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.f8500b;
        bVar.i(2);
        Parcel parcel = ((c) bVar).f3379e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f8501c;
        bVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        bVar.k(remoteActionCompat.f8502d, 4);
        boolean z4 = remoteActionCompat.f8503e;
        bVar.i(5);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = remoteActionCompat.f8504f;
        bVar.i(6);
        parcel.writeInt(z5 ? 1 : 0);
    }
}
