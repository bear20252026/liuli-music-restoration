package u1;

import android.os.Bundle;
import android.os.Parcelable;
import c3.AbstractC0582K;
import c3.C0580I;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String f15233f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f15234g;

    /* renamed from: a, reason: collision with root package name */
    public final int f15235a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15236b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15237c;

    /* renamed from: d, reason: collision with root package name */
    public final C1530q[] f15238d;

    /* renamed from: e, reason: collision with root package name */
    public int f15239e;

    static {
        int i5 = x1.y.f16720a;
        f15233f = Integer.toString(0, 36);
        f15234g = Integer.toString(1, 36);
    }

    public h0(String str, C1530q... c1530qArr) {
        x1.c.d(c1530qArr.length > 0);
        this.f15236b = str;
        this.f15238d = c1530qArr;
        this.f15235a = c1530qArr.length;
        int e5 = M.e(c1530qArr[0].f15478n);
        this.f15237c = e5 == -1 ? M.e(c1530qArr[0].f15477m) : e5;
        String str2 = c1530qArr[0].f15468d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i5 = c1530qArr[0].f15470f | 16384;
        for (int i6 = 1; i6 < c1530qArr.length; i6++) {
            String str3 = c1530qArr[i6].f15468d;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                c("languages", i6, c1530qArr[0].f15468d, c1530qArr[i6].f15468d);
                return;
            } else {
                if (i5 != (c1530qArr[i6].f15470f | 16384)) {
                    c("role flags", i6, Integer.toBinaryString(c1530qArr[0].f15470f), Integer.toBinaryString(c1530qArr[i6].f15470f));
                    return;
                }
            }
        }
    }

    public static h0 b(Bundle bundle) {
        c3.f0 p4;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f15233f);
        if (parcelableArrayList == null) {
            C0580I c0580i = AbstractC0582K.f8806o;
            p4 = c3.f0.f8859r;
        } else {
            p4 = x1.c.p(new C1528o(6), parcelableArrayList);
        }
        return new h0(bundle.getString(f15234g, ""), (C1530q[]) p4.toArray(new C1530q[0]));
    }

    public static void c(String str, int i5, String str2, String str3) {
        x1.c.o("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i5 + ")"));
    }

    public final h0 a(String str) {
        return new h0(str, this.f15238d);
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        C1530q[] c1530qArr = this.f15238d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(c1530qArr.length);
        for (C1530q c1530q : c1530qArr) {
            arrayList.add(c1530q.d(true));
        }
        bundle.putParcelableArrayList(f15233f, arrayList);
        bundle.putString(f15234g, this.f15236b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f15236b.equals(h0Var.f15236b) && Arrays.equals(this.f15238d, h0Var.f15238d);
    }

    public final int hashCode() {
        if (this.f15239e == 0) {
            this.f15239e = Arrays.hashCode(this.f15238d) + B1.s.a(527, 31, this.f15236b);
        }
        return this.f15239e;
    }
}
