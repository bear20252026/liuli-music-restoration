package u1;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import c3.AbstractC0582K;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* renamed from: u1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1530q {

    /* renamed from: M, reason: collision with root package name */
    public static final C1530q f15421M = new C1529p().a();

    /* renamed from: N, reason: collision with root package name */
    public static final String f15422N = Integer.toString(0, 36);

    /* renamed from: O, reason: collision with root package name */
    public static final String f15423O = Integer.toString(1, 36);

    /* renamed from: P, reason: collision with root package name */
    public static final String f15424P = Integer.toString(2, 36);

    /* renamed from: Q, reason: collision with root package name */
    public static final String f15425Q = Integer.toString(3, 36);

    /* renamed from: R, reason: collision with root package name */
    public static final String f15426R = Integer.toString(4, 36);

    /* renamed from: S, reason: collision with root package name */
    public static final String f15427S = Integer.toString(5, 36);

    /* renamed from: T, reason: collision with root package name */
    public static final String f15428T = Integer.toString(6, 36);

    /* renamed from: U, reason: collision with root package name */
    public static final String f15429U = Integer.toString(7, 36);

    /* renamed from: V, reason: collision with root package name */
    public static final String f15430V = Integer.toString(8, 36);

    /* renamed from: W, reason: collision with root package name */
    public static final String f15431W = Integer.toString(9, 36);

    /* renamed from: X, reason: collision with root package name */
    public static final String f15432X = Integer.toString(10, 36);

    /* renamed from: Y, reason: collision with root package name */
    public static final String f15433Y = Integer.toString(11, 36);

    /* renamed from: Z, reason: collision with root package name */
    public static final String f15434Z = Integer.toString(12, 36);

    /* renamed from: a0, reason: collision with root package name */
    public static final String f15435a0 = Integer.toString(13, 36);

    /* renamed from: b0, reason: collision with root package name */
    public static final String f15436b0 = Integer.toString(14, 36);

    /* renamed from: c0, reason: collision with root package name */
    public static final String f15437c0 = Integer.toString(15, 36);

    /* renamed from: d0, reason: collision with root package name */
    public static final String f15438d0 = Integer.toString(16, 36);

    /* renamed from: e0, reason: collision with root package name */
    public static final String f15439e0 = Integer.toString(17, 36);

    /* renamed from: f0, reason: collision with root package name */
    public static final String f15440f0 = Integer.toString(18, 36);

    /* renamed from: g0, reason: collision with root package name */
    public static final String f15441g0 = Integer.toString(19, 36);

    /* renamed from: h0, reason: collision with root package name */
    public static final String f15442h0 = Integer.toString(20, 36);

    /* renamed from: i0, reason: collision with root package name */
    public static final String f15443i0 = Integer.toString(21, 36);

    /* renamed from: j0, reason: collision with root package name */
    public static final String f15444j0 = Integer.toString(22, 36);

    /* renamed from: k0, reason: collision with root package name */
    public static final String f15445k0 = Integer.toString(23, 36);

    /* renamed from: l0, reason: collision with root package name */
    public static final String f15446l0 = Integer.toString(24, 36);

    /* renamed from: m0, reason: collision with root package name */
    public static final String f15447m0 = Integer.toString(25, 36);

    /* renamed from: n0, reason: collision with root package name */
    public static final String f15448n0 = Integer.toString(26, 36);

    /* renamed from: o0, reason: collision with root package name */
    public static final String f15449o0 = Integer.toString(27, 36);

    /* renamed from: p0, reason: collision with root package name */
    public static final String f15450p0 = Integer.toString(28, 36);

    /* renamed from: q0, reason: collision with root package name */
    public static final String f15451q0 = Integer.toString(29, 36);

    /* renamed from: r0, reason: collision with root package name */
    public static final String f15452r0 = Integer.toString(30, 36);

    /* renamed from: s0, reason: collision with root package name */
    public static final String f15453s0 = Integer.toString(31, 36);

    /* renamed from: t0, reason: collision with root package name */
    public static final String f15454t0 = Integer.toString(32, 36);

    /* renamed from: A, reason: collision with root package name */
    public final C1522i f15455A;

    /* renamed from: B, reason: collision with root package name */
    public final int f15456B;

    /* renamed from: C, reason: collision with root package name */
    public final int f15457C;

    /* renamed from: D, reason: collision with root package name */
    public final int f15458D;

    /* renamed from: E, reason: collision with root package name */
    public final int f15459E;

    /* renamed from: F, reason: collision with root package name */
    public final int f15460F;

    /* renamed from: G, reason: collision with root package name */
    public final int f15461G;
    public final int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f15462J;

    /* renamed from: K, reason: collision with root package name */
    public final int f15463K;

    /* renamed from: L, reason: collision with root package name */
    public int f15464L;

    /* renamed from: a, reason: collision with root package name */
    public final String f15465a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15466b;

    /* renamed from: c, reason: collision with root package name */
    public final List f15467c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15468d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15469e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15470f;

    /* renamed from: g, reason: collision with root package name */
    public final int f15471g;

    /* renamed from: h, reason: collision with root package name */
    public final int f15472h;

    /* renamed from: i, reason: collision with root package name */
    public final int f15473i;

    /* renamed from: j, reason: collision with root package name */
    public final String f15474j;

    /* renamed from: k, reason: collision with root package name */
    public final L f15475k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f15476l;

    /* renamed from: m, reason: collision with root package name */
    public final String f15477m;

    /* renamed from: n, reason: collision with root package name */
    public final String f15478n;

    /* renamed from: o, reason: collision with root package name */
    public final int f15479o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15480p;

    /* renamed from: q, reason: collision with root package name */
    public final List f15481q;

    /* renamed from: r, reason: collision with root package name */
    public final C1526m f15482r;

    /* renamed from: s, reason: collision with root package name */
    public final long f15483s;

    /* renamed from: t, reason: collision with root package name */
    public final int f15484t;

    /* renamed from: u, reason: collision with root package name */
    public final int f15485u;

    /* renamed from: v, reason: collision with root package name */
    public final float f15486v;

    /* renamed from: w, reason: collision with root package name */
    public final int f15487w;

    /* renamed from: x, reason: collision with root package name */
    public final float f15488x;

    /* renamed from: y, reason: collision with root package name */
    public final byte[] f15489y;

    /* renamed from: z, reason: collision with root package name */
    public final int f15490z;

    public C1530q(C1529p c1529p) {
        boolean z4;
        String str;
        this.f15465a = c1529p.f15394a;
        String G4 = x1.y.G(c1529p.f15397d);
        this.f15468d = G4;
        if (c1529p.f15396c.isEmpty() && c1529p.f15395b != null) {
            this.f15467c = AbstractC0582K.p(new C1532t(G4, c1529p.f15395b));
            this.f15466b = c1529p.f15395b;
        } else if (c1529p.f15396c.isEmpty() || c1529p.f15395b != null) {
            if (!c1529p.f15396c.isEmpty() || c1529p.f15395b != null) {
                for (int i5 = 0; i5 < c1529p.f15396c.size(); i5++) {
                    if (!((C1532t) c1529p.f15396c.get(i5)).f15509b.equals(c1529p.f15395b)) {
                    }
                }
                z4 = false;
                x1.c.i(z4);
                this.f15467c = c1529p.f15396c;
                this.f15466b = c1529p.f15395b;
            }
            z4 = true;
            x1.c.i(z4);
            this.f15467c = c1529p.f15396c;
            this.f15466b = c1529p.f15395b;
        } else {
            List list = c1529p.f15396c;
            this.f15467c = list;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((C1532t) list.get(0)).f15509b;
                    break;
                }
                C1532t c1532t = (C1532t) it.next();
                if (TextUtils.equals(c1532t.f15508a, G4)) {
                    str = c1532t.f15509b;
                    break;
                }
            }
            this.f15466b = str;
        }
        this.f15469e = c1529p.f15398e;
        this.f15470f = c1529p.f15399f;
        int i6 = c1529p.f15400g;
        this.f15471g = i6;
        int i7 = c1529p.f15401h;
        this.f15472h = i7;
        this.f15473i = i7 != -1 ? i7 : i6;
        this.f15474j = c1529p.f15402i;
        this.f15475k = c1529p.f15403j;
        this.f15476l = c1529p.f15404k;
        this.f15477m = c1529p.f15405l;
        this.f15478n = c1529p.f15406m;
        this.f15479o = c1529p.f15407n;
        this.f15480p = c1529p.f15408o;
        List list2 = c1529p.f15409p;
        this.f15481q = list2 == null ? Collections.emptyList() : list2;
        C1526m c1526m = c1529p.f15410q;
        this.f15482r = c1526m;
        this.f15483s = c1529p.f15411r;
        this.f15484t = c1529p.f15412s;
        this.f15485u = c1529p.f15413t;
        this.f15486v = c1529p.f15414u;
        int i8 = c1529p.f15415v;
        this.f15487w = i8 == -1 ? 0 : i8;
        float f5 = c1529p.f15416w;
        this.f15488x = f5 == -1.0f ? 1.0f : f5;
        this.f15489y = c1529p.f15417x;
        this.f15490z = c1529p.f15418y;
        this.f15455A = c1529p.f15419z;
        this.f15456B = c1529p.f15386A;
        this.f15457C = c1529p.f15387B;
        this.f15458D = c1529p.f15388C;
        int i9 = c1529p.f15389D;
        this.f15459E = i9 == -1 ? 0 : i9;
        int i10 = c1529p.f15390E;
        this.f15460F = i10 != -1 ? i10 : 0;
        this.f15461G = c1529p.f15391F;
        this.H = c1529p.f15392G;
        this.I = c1529p.H;
        this.f15462J = c1529p.I;
        int i11 = c1529p.f15393J;
        if (i11 != 0 || c1526m == null) {
            this.f15463K = i11;
        } else {
            this.f15463K = 1;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, u1.p] */
    public final C1529p a() {
        ?? obj = new Object();
        obj.f15394a = this.f15465a;
        obj.f15395b = this.f15466b;
        obj.f15396c = this.f15467c;
        obj.f15397d = this.f15468d;
        obj.f15398e = this.f15469e;
        obj.f15399f = this.f15470f;
        obj.f15400g = this.f15471g;
        obj.f15401h = this.f15472h;
        obj.f15402i = this.f15474j;
        obj.f15403j = this.f15475k;
        obj.f15404k = this.f15476l;
        obj.f15405l = this.f15477m;
        obj.f15406m = this.f15478n;
        obj.f15407n = this.f15479o;
        obj.f15408o = this.f15480p;
        obj.f15409p = this.f15481q;
        obj.f15410q = this.f15482r;
        obj.f15411r = this.f15483s;
        obj.f15412s = this.f15484t;
        obj.f15413t = this.f15485u;
        obj.f15414u = this.f15486v;
        obj.f15415v = this.f15487w;
        obj.f15416w = this.f15488x;
        obj.f15417x = this.f15489y;
        obj.f15418y = this.f15490z;
        obj.f15419z = this.f15455A;
        obj.f15386A = this.f15456B;
        obj.f15387B = this.f15457C;
        obj.f15388C = this.f15458D;
        obj.f15389D = this.f15459E;
        obj.f15390E = this.f15460F;
        obj.f15391F = this.f15461G;
        obj.f15392G = this.H;
        obj.H = this.I;
        obj.I = this.f15462J;
        obj.f15393J = this.f15463K;
        return obj;
    }

    public final int b() {
        int i5;
        int i6 = this.f15484t;
        if (i6 == -1 || (i5 = this.f15485u) == -1) {
            return -1;
        }
        return i6 * i5;
    }

    public final boolean c(C1530q c1530q) {
        List list = this.f15481q;
        if (list.size() != c1530q.f15481q.size()) {
            return false;
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (!Arrays.equals((byte[]) list.get(i5), (byte[]) c1530q.f15481q.get(i5))) {
                return false;
            }
        }
        return true;
    }

    public final Bundle d(boolean z4) {
        Bundle bundle = new Bundle();
        bundle.putString(f15422N, this.f15465a);
        bundle.putString(f15423O, this.f15466b);
        List<C1532t> list = this.f15467c;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        for (C1532t c1532t : list) {
            c1532t.getClass();
            Bundle bundle2 = new Bundle();
            String str = c1532t.f15508a;
            if (str != null) {
                bundle2.putString(C1532t.f15506c, str);
            }
            bundle2.putString(C1532t.f15507d, c1532t.f15509b);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(f15454t0, arrayList);
        bundle.putString(f15424P, this.f15468d);
        bundle.putInt(f15425Q, this.f15469e);
        bundle.putInt(f15426R, this.f15470f);
        bundle.putInt(f15427S, this.f15471g);
        bundle.putInt(f15428T, this.f15472h);
        bundle.putString(f15429U, this.f15474j);
        if (!z4) {
            bundle.putParcelable(f15430V, this.f15475k);
        }
        bundle.putString(f15431W, this.f15477m);
        bundle.putString(f15432X, this.f15478n);
        bundle.putInt(f15433Y, this.f15479o);
        int i5 = 0;
        while (true) {
            List list2 = this.f15481q;
            if (i5 >= list2.size()) {
                break;
            }
            bundle.putByteArray(f15434Z + "_" + Integer.toString(i5, 36), (byte[]) list2.get(i5));
            i5++;
        }
        bundle.putParcelable(f15435a0, this.f15482r);
        bundle.putLong(f15436b0, this.f15483s);
        bundle.putInt(f15437c0, this.f15484t);
        bundle.putInt(f15438d0, this.f15485u);
        bundle.putFloat(f15439e0, this.f15486v);
        bundle.putInt(f15440f0, this.f15487w);
        bundle.putFloat(f15441g0, this.f15488x);
        bundle.putByteArray(f15442h0, this.f15489y);
        bundle.putInt(f15443i0, this.f15490z);
        C1522i c1522i = this.f15455A;
        if (c1522i != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt(C1522i.f15241i, c1522i.f15247a);
            bundle3.putInt(C1522i.f15242j, c1522i.f15248b);
            bundle3.putInt(C1522i.f15243k, c1522i.f15249c);
            bundle3.putByteArray(C1522i.f15244l, c1522i.f15250d);
            bundle3.putInt(C1522i.f15245m, c1522i.f15251e);
            bundle3.putInt(C1522i.f15246n, c1522i.f15252f);
            bundle.putBundle(f15444j0, bundle3);
        }
        bundle.putInt(f15445k0, this.f15456B);
        bundle.putInt(f15446l0, this.f15457C);
        bundle.putInt(f15447m0, this.f15458D);
        bundle.putInt(f15448n0, this.f15459E);
        bundle.putInt(f15449o0, this.f15460F);
        bundle.putInt(f15450p0, this.f15461G);
        bundle.putInt(f15452r0, this.I);
        bundle.putInt(f15453s0, this.f15462J);
        bundle.putInt(f15451q0, this.f15463K);
        return bundle;
    }

    public final boolean equals(Object obj) {
        int i5;
        if (this == obj) {
            return true;
        }
        if (obj == null || C1530q.class != obj.getClass()) {
            return false;
        }
        C1530q c1530q = (C1530q) obj;
        int i6 = this.f15464L;
        if (i6 == 0 || (i5 = c1530q.f15464L) == 0 || i6 == i5) {
            return this.f15469e == c1530q.f15469e && this.f15470f == c1530q.f15470f && this.f15471g == c1530q.f15471g && this.f15472h == c1530q.f15472h && this.f15479o == c1530q.f15479o && this.f15483s == c1530q.f15483s && this.f15484t == c1530q.f15484t && this.f15485u == c1530q.f15485u && this.f15487w == c1530q.f15487w && this.f15490z == c1530q.f15490z && this.f15456B == c1530q.f15456B && this.f15457C == c1530q.f15457C && this.f15458D == c1530q.f15458D && this.f15459E == c1530q.f15459E && this.f15460F == c1530q.f15460F && this.f15461G == c1530q.f15461G && this.I == c1530q.I && this.f15462J == c1530q.f15462J && this.f15463K == c1530q.f15463K && Float.compare(this.f15486v, c1530q.f15486v) == 0 && Float.compare(this.f15488x, c1530q.f15488x) == 0 && Objects.equals(this.f15465a, c1530q.f15465a) && Objects.equals(this.f15466b, c1530q.f15466b) && this.f15467c.equals(c1530q.f15467c) && Objects.equals(this.f15474j, c1530q.f15474j) && Objects.equals(this.f15477m, c1530q.f15477m) && Objects.equals(this.f15478n, c1530q.f15478n) && Objects.equals(this.f15468d, c1530q.f15468d) && Arrays.equals(this.f15489y, c1530q.f15489y) && Objects.equals(this.f15475k, c1530q.f15475k) && Objects.equals(this.f15455A, c1530q.f15455A) && Objects.equals(this.f15482r, c1530q.f15482r) && c(c1530q) && Objects.equals(this.f15476l, c1530q.f15476l);
        }
        return false;
    }

    public final int hashCode() {
        if (this.f15464L == 0) {
            String str = this.f15465a;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f15466b;
            int hashCode2 = (this.f15467c.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.f15468d;
            int hashCode3 = (((((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f15469e) * 31) + this.f15470f) * 31) + this.f15471g) * 31) + this.f15472h) * 31;
            String str4 = this.f15474j;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            L l5 = this.f15475k;
            int hashCode5 = (hashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
            Object obj = this.f15476l;
            int hashCode6 = (hashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.f15477m;
            int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f15478n;
            this.f15464L = ((((((((((((((((((((Float.floatToIntBits(this.f15488x) + ((((Float.floatToIntBits(this.f15486v) + ((((((((((hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f15479o) * 31) + ((int) this.f15483s)) * 31) + this.f15484t) * 31) + this.f15485u) * 31)) * 31) + this.f15487w) * 31)) * 31) + this.f15490z) * 31) + this.f15456B) * 31) + this.f15457C) * 31) + this.f15458D) * 31) + this.f15459E) * 31) + this.f15460F) * 31) + this.f15461G) * 31) + this.I) * 31) + this.f15462J) * 31) + this.f15463K;
        }
        return this.f15464L;
    }

    public final String toString() {
        return "Format(" + this.f15465a + ", " + this.f15466b + ", " + this.f15477m + ", " + this.f15478n + ", " + this.f15474j + ", " + this.f15473i + ", " + this.f15468d + ", [" + this.f15484t + ", " + this.f15485u + ", " + this.f15486v + ", " + this.f15455A + "], [" + this.f15456B + ", " + this.f15457C + "])";
    }
}
