package g2;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f9721a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9722b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9723c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9724d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9725e;

    /* renamed from: f, reason: collision with root package name */
    public final List f9726f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f9727g;

    /* renamed from: h, reason: collision with root package name */
    public final long f9728h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9729i;

    /* renamed from: j, reason: collision with root package name */
    public final int f9730j;

    /* renamed from: k, reason: collision with root package name */
    public final int f9731k;

    public h(long j5, boolean z4, boolean z5, boolean z6, ArrayList arrayList, long j6, boolean z7, long j7, int i5, int i6, int i7) {
        this.f9721a = j5;
        this.f9722b = z4;
        this.f9723c = z5;
        this.f9724d = z6;
        this.f9726f = Collections.unmodifiableList(arrayList);
        this.f9725e = j6;
        this.f9727g = z7;
        this.f9728h = j7;
        this.f9729i = i5;
        this.f9730j = i6;
        this.f9731k = i7;
    }

    public h(Parcel parcel) {
        this.f9721a = parcel.readLong();
        this.f9722b = parcel.readByte() == 1;
        this.f9723c = parcel.readByte() == 1;
        this.f9724d = parcel.readByte() == 1;
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i5 = 0; i5 < readInt; i5++) {
            arrayList.add(new g(parcel.readLong(), parcel.readInt()));
        }
        this.f9726f = Collections.unmodifiableList(arrayList);
        this.f9725e = parcel.readLong();
        this.f9727g = parcel.readByte() == 1;
        this.f9728h = parcel.readLong();
        this.f9729i = parcel.readInt();
        this.f9730j = parcel.readInt();
        this.f9731k = parcel.readInt();
    }
}
