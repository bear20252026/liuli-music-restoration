package A2;

import B2.C0050n;
import a2.C0478a;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import androidx.versionedparcelable.ParcelImpl;
import b2.C0541a;
import c.C0556d;
import c2.C0570a;
import c2.C0571b;
import d2.C0645b;
import e2.C0675a;
import e2.C0676b;
import e2.C0677c;
import e2.C0678d;
import e2.C0679e;
import e2.C0680f;
import v.AbstractC1557c;

/* renamed from: A2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0021j implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f233a;

    public /* synthetic */ C0021j(int i5) {
        this.f233a = i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Type inference failed for: r0v24, types: [c.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [A2.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, A2.m0] */
    /* JADX WARN: Type inference failed for: r1v16, types: [c.d, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createFromParcel(android.os.Parcel r14) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A2.C0021j.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f233a) {
            case 0:
                return new C0022k[i5];
            case 1:
                return new Q[i5];
            case 2:
                return new S[i5];
            case 3:
                return new b0[i5];
            case 4:
                return new c0[i5];
            case AbstractC1557c.f15657f /* 5 */:
                return new d0[i5];
            case AbstractC1557c.f15655d /* 6 */:
                return new m0[i5];
            case 7:
                return new r0[i5];
            case 8:
                return new q0[i5];
            case AbstractC1557c.f15654c /* 9 */:
                return new s0[i5];
            case AbstractC1557c.f15656e /* 10 */:
                return new C0050n[i5];
            case 11:
                return new ParcelImpl[i5];
            case 12:
                return new T2.b[i5];
            case 13:
                return new C0478a[i5];
            case 14:
                return new MediaBrowserCompat$MediaItem[i5];
            case 15:
                return new MediaDescriptionCompat[i5];
            case 16:
                return new MediaMetadataCompat[i5];
            case 17:
                return new RatingCompat[i5];
            case 18:
                return new C0541a[i5];
            case 19:
                return new C0556d[i5];
            case 20:
                return new C0570a[i5];
            case 21:
                return new C0571b[i5];
            case 22:
                return new C0645b[i5];
            case 23:
                return new d2.c[i5];
            case 24:
                return new C0675a[i5];
            case 25:
                return new C0676b[i5];
            case 26:
                return new C0677c[i5];
            case 27:
                return new C0678d[i5];
            case 28:
                return new C0679e[i5];
            default:
                return new C0680f[i5];
        }
    }
}
