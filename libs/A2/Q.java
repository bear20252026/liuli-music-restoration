package A2;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Q implements Parcelable {
    public static final Parcelable.Creator<Q> CREATOR = new C0021j(1);

    /* renamed from: n, reason: collision with root package name */
    public final String f167n;

    /* renamed from: o, reason: collision with root package name */
    public final CharSequence f168o;

    /* renamed from: p, reason: collision with root package name */
    public final CharSequence f169p;

    /* renamed from: q, reason: collision with root package name */
    public final CharSequence f170q;

    /* renamed from: r, reason: collision with root package name */
    public final Bitmap f171r;

    /* renamed from: s, reason: collision with root package name */
    public final Uri f172s;

    /* renamed from: t, reason: collision with root package name */
    public final Bundle f173t;

    /* renamed from: u, reason: collision with root package name */
    public final Uri f174u;

    /* renamed from: v, reason: collision with root package name */
    public MediaDescription f175v;

    public Q(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f167n = str;
        this.f168o = charSequence;
        this.f169p = charSequence2;
        this.f170q = charSequence3;
        this.f171r = bitmap;
        this.f172s = uri;
        this.f173t = bundle;
        this.f174u = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static A2.Q a(java.lang.Object r13) {
        /*
            r0 = 0
            if (r13 == 0) goto L74
            android.media.MediaDescription r13 = (android.media.MediaDescription) r13
            java.lang.String r2 = A2.O.g(r13)
            java.lang.CharSequence r3 = A2.O.i(r13)
            java.lang.CharSequence r4 = A2.O.h(r13)
            java.lang.CharSequence r5 = A2.O.c(r13)
            android.graphics.Bitmap r6 = A2.O.e(r13)
            android.net.Uri r7 = A2.O.f(r13)
            android.os.Bundle r1 = A2.O.d(r13)
            if (r1 != 0) goto L25
        L23:
            r1 = r0
            goto L34
        L25:
            A2.e0.a(r1)
            r1.isEmpty()     // Catch: android.os.BadParcelableException -> L2c
            goto L34
        L2c:
            java.lang.String r1 = "MediaSessionCompat"
            java.lang.String r8 = "Could not unparcel the data."
            android.util.Log.e(r1, r8)
            goto L23
        L34:
            if (r1 == 0) goto L3c
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>(r1)
            r1 = r8
        L3c:
            if (r1 == 0) goto L62
            java.lang.String r8 = "android.support.v4.media.description.MEDIA_URI"
            android.os.Parcelable r9 = r1.getParcelable(r8)
            android.net.Uri r9 = (android.net.Uri) r9
            if (r9 == 0) goto L60
            java.lang.String r10 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r11 = r1.containsKey(r10)
            if (r11 == 0) goto L5a
            int r11 = r1.size()
            r12 = 2
            if (r11 != r12) goto L5a
            r8 = r0
        L58:
            r0 = r9
            goto L63
        L5a:
            r1.remove(r8)
            r1.remove(r10)
        L60:
            r8 = r1
            goto L58
        L62:
            r8 = r1
        L63:
            if (r0 == 0) goto L67
        L65:
            r9 = r0
            goto L6c
        L67:
            android.net.Uri r0 = A2.P.a(r13)
            goto L65
        L6c:
            A2.Q r0 = new A2.Q
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.f175v = r13
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.Q.a(java.lang.Object):A2.Q");
    }

    public final MediaDescription d() {
        MediaDescription mediaDescription = this.f175v;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder b5 = O.b();
        O.n(b5, this.f167n);
        O.p(b5, this.f168o);
        O.o(b5, this.f169p);
        O.j(b5, this.f170q);
        O.l(b5, this.f171r);
        O.m(b5, this.f172s);
        O.k(b5, this.f173t);
        P.b(b5, this.f174u);
        MediaDescription a5 = O.a(b5);
        this.f175v = a5;
        return a5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f168o) + ", " + ((Object) this.f169p) + ", " + ((Object) this.f170q);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        d().writeToParcel(parcel, i5);
    }
}
