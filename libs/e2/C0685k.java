package e2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import c2.C0571b;
import c3.AbstractC0582K;
import f2.C0706a;
import f2.C0707b;
import f2.C0708c;
import f2.C0709d;
import g.C0713a;
import g.C0721i;
import g2.C0750a;
import java.util.ArrayList;
import u1.C1525l;
import u1.C1526m;
import u1.L;
import u1.a0;
import v.AbstractC1557c;
import y1.C1773a;
import y1.C1774b;
import y1.C1775c;

/* renamed from: e2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0685k implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9275a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f9275a) {
            case 0:
                return new C0686l(parcel);
            case 1:
                return new C0687m(parcel);
            case 2:
                return new n(parcel);
            case 3:
                String readString = parcel.readString();
                readString.getClass();
                String readString2 = parcel.readString();
                String[] createStringArray = parcel.createStringArray();
                createStringArray.getClass();
                return new o(readString, readString2, AbstractC0582K.l(createStringArray));
            case 4:
                return new p(parcel);
            case AbstractC1557c.f15657f /* 5 */:
                return new C0706a(parcel);
            case AbstractC1557c.f15655d /* 6 */:
                ArrayList arrayList = new ArrayList();
                parcel.readList(arrayList, C0707b.class.getClassLoader());
                return new C0708c(arrayList);
            case 7:
                return new C0707b(parcel.readInt(), parcel.readLong(), parcel.readLong());
            case 8:
                return new C0709d(parcel);
            case AbstractC1557c.f15654c /* 9 */:
                C3.l.f(parcel, "parcel");
                return new C0713a(parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel), parcel.readInt());
            case AbstractC1557c.f15656e /* 10 */:
                C3.l.f(parcel, "inParcel");
                return new C0721i(parcel);
            case 11:
                return new C0750a(parcel);
            case 12:
                return new g2.e(parcel);
            case 13:
                return new Object();
            case 14:
                return new g2.i(parcel);
            case 15:
                return new g2.j(parcel.readLong(), parcel.readLong());
            case 16:
                return new C0571b(parcel);
            case 17:
                return new C1526m(parcel);
            case 18:
                return new C1525l(parcel);
            case 19:
                return new L(parcel);
            case 20:
                return new a0(parcel);
            case 21:
                return new C1773a(parcel);
            case 22:
                return new C1774b(parcel);
            default:
                return new C1775c(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f9275a) {
            case 0:
                return new C0686l[i5];
            case 1:
                return new C0687m[i5];
            case 2:
                return new n[i5];
            case 3:
                return new o[i5];
            case 4:
                return new p[i5];
            case AbstractC1557c.f15657f /* 5 */:
                return new C0706a[i5];
            case AbstractC1557c.f15655d /* 6 */:
                return new C0708c[i5];
            case 7:
                return new C0707b[i5];
            case 8:
                return new C0709d[i5];
            case AbstractC1557c.f15654c /* 9 */:
                return new C0713a[i5];
            case AbstractC1557c.f15656e /* 10 */:
                return new C0721i[i5];
            case 11:
                return new C0750a[i5];
            case 12:
                return new g2.e[i5];
            case 13:
                return new g2.f[i5];
            case 14:
                return new g2.i[i5];
            case 15:
                return new g2.j[i5];
            case 16:
                return new h2.a[i5];
            case 17:
                return new C1526m[i5];
            case 18:
                return new C1525l[i5];
            case 19:
                return new L[i5];
            case 20:
                return new a0[i5];
            case 21:
                return new C1773a[i5];
            case 22:
                return new C1774b[i5];
            default:
                return new C1775c[i5];
        }
    }
}
