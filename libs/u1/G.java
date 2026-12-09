package u1;

import android.net.Uri;
import android.os.Bundle;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import c3.C0579H;
import c3.C0580I;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: g, reason: collision with root package name */
    public static final G f14956g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f14957h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f14958i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f14959j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f14960k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f14961l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f14962m;

    /* renamed from: a, reason: collision with root package name */
    public final String f14963a;

    /* renamed from: b, reason: collision with root package name */
    public final B f14964b;

    /* renamed from: c, reason: collision with root package name */
    public final C1513A f14965c;

    /* renamed from: d, reason: collision with root package name */
    public final J f14966d;

    /* renamed from: e, reason: collision with root package name */
    public final C1536x f14967e;

    /* renamed from: f, reason: collision with root package name */
    public final C f14968f;

    static {
        C1534v c1534v = new C1534v();
        F1.L l5 = new F1.L();
        Collections.emptyList();
        c3.f0 f0Var = c3.f0.f8859r;
        C1538z c1538z = new C1538z();
        C c5 = C.f14928d;
        x1.c.i(((Uri) l5.f2283e) == null || ((UUID) l5.f2282d) != null);
        f14956g = new G("", c1534v.a(), null, c1538z.a(), J.f15004J, c5);
        f14957h = Integer.toString(0, 36);
        f14958i = Integer.toString(1, 36);
        f14959j = Integer.toString(2, 36);
        f14960k = Integer.toString(3, 36);
        f14961l = Integer.toString(4, 36);
        f14962m = Integer.toString(5, 36);
    }

    public G(String str, C1536x c1536x, B b5, C1513A c1513a, J j5, C c5) {
        this.f14963a = str;
        this.f14964b = b5;
        this.f14965c = c1513a;
        this.f14966d = j5;
        this.f14967e = c1536x;
        this.f14968f = c5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v29, types: [u1.S, java.lang.Object] */
    public static G a(Bundle bundle) {
        C1535w c1535w;
        C c5;
        Map a5;
        C1537y c1537y;
        C1533u c1533u;
        c3.f0 h5;
        c3.f0 p4;
        B b5;
        String string = bundle.getString(f14957h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f14958i);
        C1513A b6 = bundle2 == null ? C1513A.f14900f : C1513A.b(bundle2);
        Bundle bundle3 = bundle.getBundle(f14959j);
        J b7 = bundle3 == null ? J.f15004J : J.b(bundle3);
        Bundle bundle4 = bundle.getBundle(f14960k);
        if (bundle4 == null) {
            c1535w = C1536x.f15532p;
        } else {
            C1534v c1534v = new C1534v();
            C1535w c1535w2 = C1535w.f15517h;
            long F4 = x1.y.F(bundle4.getLong(C1535w.f15518i, c1535w2.f15525a));
            x1.c.d(F4 >= 0);
            c1534v.f15512a = F4;
            long F5 = x1.y.F(bundle4.getLong(C1535w.f15519j, c1535w2.f15527c));
            x1.c.d(F5 == Long.MIN_VALUE || F5 >= 0);
            c1534v.f15513b = F5;
            c1534v.f15514c = bundle4.getBoolean(C1535w.f15520k, c1535w2.f15529e);
            c1534v.f15515d = bundle4.getBoolean(C1535w.f15521l, c1535w2.f15530f);
            c1534v.f15516e = bundle4.getBoolean(C1535w.f15522m, c1535w2.f15531g);
            String str = C1535w.f15523n;
            long j5 = c1535w2.f15526b;
            long j6 = bundle4.getLong(str, j5);
            if (j6 != j5) {
                x1.c.d(j6 >= 0);
                c1534v.f15512a = j6;
            }
            String str2 = C1535w.f15524o;
            long j7 = c1535w2.f15528d;
            long j8 = bundle4.getLong(str2, j7);
            if (j8 != j7) {
                x1.c.d(j8 == Long.MIN_VALUE || j8 >= 0);
                c1534v.f15513b = j8;
            }
            c1535w = new C1535w(c1534v);
        }
        C1536x c1536x = c1535w;
        Bundle bundle5 = bundle.getBundle(f14961l);
        if (bundle5 == null) {
            c5 = C.f14928d;
        } else {
            B2.C c6 = new B2.C(20);
            c6.f450o = (Uri) bundle5.getParcelable(C.f14929e);
            c6.f451p = bundle5.getString(C.f14930f);
            c6.f452q = bundle5.getBundle(C.f14931g);
            c5 = new C(c6);
        }
        C c7 = c5;
        Bundle bundle6 = bundle.getBundle(f14962m);
        if (bundle6 == null) {
            b5 = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(B.f14913l);
            if (bundle7 == null) {
                c1537y = null;
            } else {
                String string2 = bundle7.getString(C1537y.f15533i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(C1537y.f15534j);
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(C1537y.f15535k);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    a5 = c3.k0.f8881t;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                hashMap.put(str3, string3);
                            }
                        }
                    }
                    a5 = AbstractC0584M.a(hashMap);
                }
                boolean z4 = bundle7.getBoolean(C1537y.f15536l, false);
                boolean z5 = bundle7.getBoolean(C1537y.f15537m, false);
                boolean z6 = bundle7.getBoolean(C1537y.f15538n, false);
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(C1537y.f15539o);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                AbstractC0582K k5 = AbstractC0582K.k(arrayList);
                byte[] byteArray = bundle7.getByteArray(C1537y.f15540p);
                F1.L l5 = new F1.L();
                l5.f2282d = fromString;
                l5.f2283e = uri;
                l5.f2284f = AbstractC0584M.a(a5);
                l5.f2279a = z4;
                l5.f2281c = z6;
                l5.f2280b = z5;
                l5.f2285g = AbstractC0582K.k(k5);
                l5.f2286h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                c1537y = new C1537y(l5);
            }
            Bundle bundle10 = bundle6.getBundle(B.f14914m);
            if (bundle10 == null) {
                c1533u = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(C1533u.f15510b);
                uri2.getClass();
                ?? obj = new Object();
                obj.f15096a = uri2;
                c1533u = new C1533u(obj);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(B.f14915n);
            if (parcelableArrayList == null) {
                C0580I c0580i = AbstractC0582K.f8806o;
                h5 = c3.f0.f8859r;
            } else {
                C0579H j9 = AbstractC0582K.j();
                for (int i5 = 0; i5 < parcelableArrayList.size(); i5++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i5);
                    bundle11.getClass();
                    j9.a(new a0(bundle11.getInt(a0.f15140q, 0), bundle11.getInt(a0.f15141r, 0), bundle11.getInt(a0.f15142s, 0)));
                }
                h5 = j9.h();
            }
            c3.f0 f0Var = h5;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(B.f14917p);
            if (parcelableArrayList2 == null) {
                C0580I c0580i2 = AbstractC0582K.f8806o;
                p4 = c3.f0.f8859r;
            } else {
                p4 = x1.c.p(new C1528o(3), parcelableArrayList2);
            }
            c3.f0 f0Var2 = p4;
            long j10 = bundle6.getLong(B.f14918q, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(B.f14911j);
            uri3.getClass();
            b5 = new B(uri3, bundle6.getString(B.f14912k), c1537y, c1533u, f0Var, bundle6.getString(B.f14916o), f0Var2, null, j10);
        }
        return new G(string, c1536x, b5, b6, b7, c7);
    }

    public final Bundle b(boolean z4) {
        B b5;
        Bundle bundle = new Bundle();
        String str = this.f14963a;
        if (!str.equals("")) {
            bundle.putString(f14957h, str);
        }
        C1513A c1513a = C1513A.f14900f;
        C1513A c1513a2 = this.f14965c;
        if (!c1513a2.equals(c1513a)) {
            bundle.putBundle(f14958i, c1513a2.c());
        }
        J j5 = J.f15004J;
        J j6 = this.f14966d;
        if (!j6.equals(j5)) {
            bundle.putBundle(f14959j, j6.c());
        }
        C1535w c1535w = C1535w.f15517h;
        C1536x c1536x = this.f14967e;
        if (!c1536x.equals(c1535w)) {
            Bundle bundle2 = new Bundle();
            long j7 = c1535w.f15525a;
            long j8 = c1536x.f15525a;
            if (j8 != j7) {
                bundle2.putLong(C1535w.f15518i, j8);
            }
            long j9 = c1535w.f15527c;
            long j10 = c1536x.f15527c;
            if (j10 != j9) {
                bundle2.putLong(C1535w.f15519j, j10);
            }
            long j11 = c1535w.f15526b;
            long j12 = c1536x.f15526b;
            if (j12 != j11) {
                bundle2.putLong(C1535w.f15523n, j12);
            }
            long j13 = c1535w.f15528d;
            long j14 = c1536x.f15528d;
            if (j14 != j13) {
                bundle2.putLong(C1535w.f15524o, j14);
            }
            boolean z5 = c1535w.f15529e;
            boolean z6 = c1536x.f15529e;
            if (z6 != z5) {
                bundle2.putBoolean(C1535w.f15520k, z6);
            }
            boolean z7 = c1535w.f15530f;
            boolean z8 = c1536x.f15530f;
            if (z8 != z7) {
                bundle2.putBoolean(C1535w.f15521l, z8);
            }
            boolean z9 = c1535w.f15531g;
            boolean z10 = c1536x.f15531g;
            if (z10 != z9) {
                bundle2.putBoolean(C1535w.f15522m, z10);
            }
            bundle.putBundle(f14960k, bundle2);
        }
        C c5 = C.f14928d;
        C c6 = this.f14968f;
        if (!c6.equals(c5)) {
            Bundle bundle3 = new Bundle();
            Uri uri = c6.f14932a;
            if (uri != null) {
                bundle3.putParcelable(C.f14929e, uri);
            }
            String str2 = c6.f14933b;
            if (str2 != null) {
                bundle3.putString(C.f14930f, str2);
            }
            Bundle bundle4 = c6.f14934c;
            if (bundle4 != null) {
                bundle3.putBundle(C.f14931g, bundle4);
            }
            bundle.putBundle(f14961l, bundle3);
        }
        if (z4 && (b5 = this.f14964b) != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(B.f14911j, b5.f14919a);
            String str3 = b5.f14920b;
            if (str3 != null) {
                bundle5.putString(B.f14912k, str3);
            }
            C1537y c1537y = b5.f14921c;
            if (c1537y != null) {
                Bundle bundle6 = new Bundle();
                bundle6.putString(C1537y.f15533i, c1537y.f15541a.toString());
                Uri uri2 = c1537y.f15542b;
                if (uri2 != null) {
                    bundle6.putParcelable(C1537y.f15534j, uri2);
                }
                AbstractC0584M abstractC0584M = c1537y.f15543c;
                if (!abstractC0584M.isEmpty()) {
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : abstractC0584M.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(C1537y.f15535k, bundle7);
                }
                boolean z11 = c1537y.f15544d;
                if (z11) {
                    bundle6.putBoolean(C1537y.f15536l, z11);
                }
                boolean z12 = c1537y.f15545e;
                if (z12) {
                    bundle6.putBoolean(C1537y.f15537m, z12);
                }
                boolean z13 = c1537y.f15546f;
                if (z13) {
                    bundle6.putBoolean(C1537y.f15538n, z13);
                }
                AbstractC0582K abstractC0582K = c1537y.f15547g;
                if (!abstractC0582K.isEmpty()) {
                    bundle6.putIntegerArrayList(C1537y.f15539o, new ArrayList<>(abstractC0582K));
                }
                byte[] bArr = c1537y.f15548h;
                if (bArr != null) {
                    bundle6.putByteArray(C1537y.f15540p, bArr);
                }
                bundle5.putBundle(B.f14913l, bundle6);
            }
            C1533u c1533u = b5.f14922d;
            if (c1533u != null) {
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(C1533u.f15510b, c1533u.f15511a);
                bundle5.putBundle(B.f14914m, bundle8);
            }
            List list = b5.f14923e;
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(B.f14915n, x1.c.w(list, new C1528o(1)));
            }
            String str4 = b5.f14924f;
            if (str4 != null) {
                bundle5.putString(B.f14916o, str4);
            }
            AbstractC0582K abstractC0582K2 = b5.f14925g;
            if (!abstractC0582K2.isEmpty()) {
                bundle5.putParcelableArrayList(B.f14917p, x1.c.w(abstractC0582K2, new C1528o(2)));
            }
            long j15 = b5.f14927i;
            if (j15 != -9223372036854775807L) {
                bundle5.putLong(B.f14918q, j15);
            }
            bundle.putBundle(f14962m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g5 = (G) obj;
        return x1.y.a(this.f14963a, g5.f14963a) && this.f14967e.equals(g5.f14967e) && x1.y.a(this.f14964b, g5.f14964b) && x1.y.a(this.f14965c, g5.f14965c) && x1.y.a(this.f14966d, g5.f14966d) && x1.y.a(this.f14968f, g5.f14968f);
    }

    public final int hashCode() {
        int hashCode = this.f14963a.hashCode() * 31;
        B b5 = this.f14964b;
        return this.f14968f.hashCode() + ((this.f14966d.hashCode() + ((this.f14967e.hashCode() + ((this.f14965c.hashCode() + ((hashCode + (b5 != null ? b5.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
