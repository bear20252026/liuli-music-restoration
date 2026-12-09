package A2;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import c3.AbstractC0582K;
import c3.C0580I;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class r0 implements Parcelable {
    public static final Parcelable.Creator<r0> CREATOR = new C0021j(7);

    /* renamed from: n, reason: collision with root package name */
    public final int f292n;

    /* renamed from: o, reason: collision with root package name */
    public final long f293o;

    /* renamed from: p, reason: collision with root package name */
    public final long f294p;

    /* renamed from: q, reason: collision with root package name */
    public final float f295q;

    /* renamed from: r, reason: collision with root package name */
    public final long f296r;

    /* renamed from: s, reason: collision with root package name */
    public final int f297s;

    /* renamed from: t, reason: collision with root package name */
    public final CharSequence f298t;

    /* renamed from: u, reason: collision with root package name */
    public final long f299u;

    /* renamed from: v, reason: collision with root package name */
    public final AbstractCollection f300v;

    /* renamed from: w, reason: collision with root package name */
    public final long f301w;

    /* renamed from: x, reason: collision with root package name */
    public final Bundle f302x;

    /* renamed from: y, reason: collision with root package name */
    public PlaybackState f303y;

    public r0(int i5, long j5, long j6, float f5, long j7, int i6, CharSequence charSequence, long j8, List list, long j9, Bundle bundle) {
        AbstractCollection arrayList;
        this.f292n = i5;
        this.f293o = j5;
        this.f294p = j6;
        this.f295q = f5;
        this.f296r = j7;
        this.f297s = i6;
        this.f298t = charSequence;
        this.f299u = j8;
        if (list == null) {
            C0580I c0580i = AbstractC0582K.f8806o;
            arrayList = c3.f0.f8859r;
        } else {
            arrayList = new ArrayList(list);
        }
        this.f300v = arrayList;
        this.f301w = j9;
        this.f302x = bundle;
    }

    public static r0 a(Object obj) {
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        PlaybackState playbackState = (PlaybackState) obj;
        List<PlaybackState.CustomAction> j5 = n0.j(playbackState);
        if (j5 != null) {
            arrayList = new ArrayList(j5.size());
            for (PlaybackState.CustomAction customAction : j5) {
                if (customAction != null) {
                    PlaybackState.CustomAction customAction2 = customAction;
                    Bundle l5 = n0.l(customAction2);
                    e0.a(l5);
                    q0 q0Var = new q0(n0.f(customAction2), n0.o(customAction2), n0.m(customAction2), l5);
                    q0Var.f288r = customAction2;
                    arrayList.add(q0Var);
                }
            }
        }
        Bundle a5 = o0.a(playbackState);
        e0.a(a5);
        r0 r0Var = new r0(n0.r(playbackState), n0.q(playbackState), n0.i(playbackState), n0.p(playbackState), n0.g(playbackState), 0, n0.k(playbackState), n0.n(playbackState), arrayList, n0.h(playbackState), a5);
        r0Var.f303y = playbackState;
        return r0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f292n);
        sb.append(", position=");
        sb.append(this.f293o);
        sb.append(", buffered position=");
        sb.append(this.f294p);
        sb.append(", speed=");
        sb.append(this.f295q);
        sb.append(", updated=");
        sb.append(this.f299u);
        sb.append(", actions=");
        sb.append(this.f296r);
        sb.append(", error code=");
        sb.append(this.f297s);
        sb.append(", error message=");
        sb.append(this.f298t);
        sb.append(", custom actions=");
        sb.append(this.f300v);
        sb.append(", active item id=");
        return B1.s.f(this.f301w, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f292n);
        parcel.writeLong(this.f293o);
        parcel.writeFloat(this.f295q);
        parcel.writeLong(this.f299u);
        parcel.writeLong(this.f294p);
        parcel.writeLong(this.f296r);
        TextUtils.writeToParcel(this.f298t, parcel, i5);
        parcel.writeTypedList(this.f300v);
        parcel.writeLong(this.f301w);
        parcel.writeBundle(this.f302x);
        parcel.writeInt(this.f297s);
    }

    public r0(Parcel parcel) {
        this.f292n = parcel.readInt();
        this.f293o = parcel.readLong();
        this.f295q = parcel.readFloat();
        this.f299u = parcel.readLong();
        this.f294p = parcel.readLong();
        this.f296r = parcel.readLong();
        this.f298t = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        AbstractCollection createTypedArrayList = parcel.createTypedArrayList(q0.CREATOR);
        if (createTypedArrayList == null) {
            C0580I c0580i = AbstractC0582K.f8806o;
            createTypedArrayList = c3.f0.f8859r;
        }
        this.f300v = createTypedArrayList;
        this.f301w = parcel.readLong();
        this.f302x = parcel.readBundle(e0.class.getClassLoader());
        this.f297s = parcel.readInt();
    }
}
