package w1;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import x1.y;

/* renamed from: w1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1658b {

    /* renamed from: A, reason: collision with root package name */
    public static final String f16124A;

    /* renamed from: B, reason: collision with root package name */
    public static final String f16125B;

    /* renamed from: C, reason: collision with root package name */
    public static final String f16126C;

    /* renamed from: D, reason: collision with root package name */
    public static final String f16127D;

    /* renamed from: E, reason: collision with root package name */
    public static final String f16128E;

    /* renamed from: F, reason: collision with root package name */
    public static final String f16129F;

    /* renamed from: G, reason: collision with root package name */
    public static final String f16130G;
    public static final String H;
    public static final String I;

    /* renamed from: J, reason: collision with root package name */
    public static final String f16131J;

    /* renamed from: r, reason: collision with root package name */
    public static final String f16132r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f16133s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f16134t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f16135u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f16136v;

    /* renamed from: w, reason: collision with root package name */
    public static final String f16137w;

    /* renamed from: x, reason: collision with root package name */
    public static final String f16138x;

    /* renamed from: y, reason: collision with root package name */
    public static final String f16139y;

    /* renamed from: z, reason: collision with root package name */
    public static final String f16140z;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f16141a;

    /* renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f16142b;

    /* renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f16143c;

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f16144d;

    /* renamed from: e, reason: collision with root package name */
    public final float f16145e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16146f;

    /* renamed from: g, reason: collision with root package name */
    public final int f16147g;

    /* renamed from: h, reason: collision with root package name */
    public final float f16148h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16149i;

    /* renamed from: j, reason: collision with root package name */
    public final float f16150j;

    /* renamed from: k, reason: collision with root package name */
    public final float f16151k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f16152l;

    /* renamed from: m, reason: collision with root package name */
    public final int f16153m;

    /* renamed from: n, reason: collision with root package name */
    public final int f16154n;

    /* renamed from: o, reason: collision with root package name */
    public final float f16155o;

    /* renamed from: p, reason: collision with root package name */
    public final int f16156p;

    /* renamed from: q, reason: collision with root package name */
    public final float f16157q;

    static {
        new C1658b("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        int i5 = y.f16720a;
        f16132r = Integer.toString(0, 36);
        f16133s = Integer.toString(17, 36);
        f16134t = Integer.toString(1, 36);
        f16135u = Integer.toString(2, 36);
        f16136v = Integer.toString(3, 36);
        f16137w = Integer.toString(18, 36);
        f16138x = Integer.toString(4, 36);
        f16139y = Integer.toString(5, 36);
        f16140z = Integer.toString(6, 36);
        f16124A = Integer.toString(7, 36);
        f16125B = Integer.toString(8, 36);
        f16126C = Integer.toString(9, 36);
        f16127D = Integer.toString(10, 36);
        f16128E = Integer.toString(11, 36);
        f16129F = Integer.toString(12, 36);
        f16130G = Integer.toString(13, 36);
        H = Integer.toString(14, 36);
        I = Integer.toString(15, 36);
        f16131J = Integer.toString(16, 36);
    }

    public C1658b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f5, int i5, int i6, float f6, int i7, int i8, float f7, float f8, float f9, boolean z4, int i9, int i10, float f10) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            x1.c.d(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f16141a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f16141a = charSequence.toString();
        } else {
            this.f16141a = null;
        }
        this.f16142b = alignment;
        this.f16143c = alignment2;
        this.f16144d = bitmap;
        this.f16145e = f5;
        this.f16146f = i5;
        this.f16147g = i6;
        this.f16148h = f6;
        this.f16149i = i7;
        this.f16150j = f8;
        this.f16151k = f9;
        this.f16152l = z4;
        this.f16153m = i9;
        this.f16154n = i8;
        this.f16155o = f7;
        this.f16156p = i10;
        this.f16157q = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36, types: [android.text.SpannableString, android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static w1.C1658b a(android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w1.C1658b.a(android.os.Bundle):w1.b");
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f16141a;
        if (charSequence != null) {
            bundle.putCharSequence(f16132r, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = AbstractC1660d.f16163a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (f fVar : (f[]) spanned.getSpans(0, spanned.length(), f.class)) {
                    fVar.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(f.f16168c, fVar.f16170a);
                    bundle2.putInt(f.f16169d, fVar.f16171b);
                    arrayList.add(AbstractC1660d.a(spanned, fVar, 1, bundle2));
                }
                for (g gVar : (g[]) spanned.getSpans(0, spanned.length(), g.class)) {
                    gVar.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(g.f16172d, gVar.f16175a);
                    bundle3.putInt(g.f16173e, gVar.f16176b);
                    bundle3.putInt(g.f16174f, gVar.f16177c);
                    arrayList.add(AbstractC1660d.a(spanned, gVar, 2, bundle3));
                }
                for (C1661e c1661e : (C1661e[]) spanned.getSpans(0, spanned.length(), C1661e.class)) {
                    arrayList.add(AbstractC1660d.a(spanned, c1661e, 3, null));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(f16133s, arrayList);
                }
            }
        }
        bundle.putSerializable(f16134t, this.f16142b);
        bundle.putSerializable(f16135u, this.f16143c);
        bundle.putFloat(f16138x, this.f16145e);
        bundle.putInt(f16139y, this.f16146f);
        bundle.putInt(f16140z, this.f16147g);
        bundle.putFloat(f16124A, this.f16148h);
        bundle.putInt(f16125B, this.f16149i);
        bundle.putInt(f16126C, this.f16154n);
        bundle.putFloat(f16127D, this.f16155o);
        bundle.putFloat(f16128E, this.f16150j);
        bundle.putFloat(f16129F, this.f16151k);
        bundle.putBoolean(H, this.f16152l);
        bundle.putInt(f16130G, this.f16153m);
        bundle.putInt(I, this.f16156p);
        bundle.putFloat(f16131J, this.f16157q);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1658b.class != obj.getClass()) {
            return false;
        }
        C1658b c1658b = (C1658b) obj;
        if (TextUtils.equals(this.f16141a, c1658b.f16141a) && this.f16142b == c1658b.f16142b && this.f16143c == c1658b.f16143c) {
            Bitmap bitmap = c1658b.f16144d;
            Bitmap bitmap2 = this.f16144d;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.f16145e == c1658b.f16145e && this.f16146f == c1658b.f16146f && this.f16147g == c1658b.f16147g && this.f16148h == c1658b.f16148h && this.f16149i == c1658b.f16149i && this.f16150j == c1658b.f16150j && this.f16151k == c1658b.f16151k && this.f16152l == c1658b.f16152l && this.f16153m == c1658b.f16153m && this.f16154n == c1658b.f16154n && this.f16155o == c1658b.f16155o && this.f16156p == c1658b.f16156p && this.f16157q == c1658b.f16157q) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16141a, this.f16142b, this.f16143c, this.f16144d, Float.valueOf(this.f16145e), Integer.valueOf(this.f16146f), Integer.valueOf(this.f16147g), Float.valueOf(this.f16148h), Integer.valueOf(this.f16149i), Float.valueOf(this.f16150j), Float.valueOf(this.f16151k), Boolean.valueOf(this.f16152l), Integer.valueOf(this.f16153m), Integer.valueOf(this.f16154n), Float.valueOf(this.f16155o), Integer.valueOf(this.f16156p), Float.valueOf(this.f16157q)});
    }
}
