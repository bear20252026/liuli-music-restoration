package android.support.v4.media;

import A2.C0021j;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0021j(15);

    /* renamed from: n, reason: collision with root package name */
    public final String f8187n;

    /* renamed from: o, reason: collision with root package name */
    public final CharSequence f8188o;

    /* renamed from: p, reason: collision with root package name */
    public final CharSequence f8189p;

    /* renamed from: q, reason: collision with root package name */
    public final CharSequence f8190q;

    /* renamed from: r, reason: collision with root package name */
    public final Bitmap f8191r;

    /* renamed from: s, reason: collision with root package name */
    public final Uri f8192s;

    /* renamed from: t, reason: collision with root package name */
    public final Bundle f8193t;

    /* renamed from: u, reason: collision with root package name */
    public final Uri f8194u;

    /* renamed from: v, reason: collision with root package name */
    public MediaDescription f8195v;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f8187n = str;
        this.f8188o = charSequence;
        this.f8189p = charSequence2;
        this.f8190q = charSequence3;
        this.f8191r = bitmap;
        this.f8192s = uri;
        this.f8193t = bundle;
        this.f8194u = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f8188o) + ", " + ((Object) this.f8189p) + ", " + ((Object) this.f8190q);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        MediaDescription mediaDescription = this.f8195v;
        if (mediaDescription == null) {
            MediaDescription.Builder b5 = a.b();
            a.n(b5, this.f8187n);
            a.p(b5, this.f8188o);
            a.o(b5, this.f8189p);
            a.j(b5, this.f8190q);
            a.l(b5, this.f8191r);
            a.m(b5, this.f8192s);
            a.k(b5, this.f8193t);
            b.b(b5, this.f8194u);
            mediaDescription = a.a(b5);
            this.f8195v = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i5);
    }
}
