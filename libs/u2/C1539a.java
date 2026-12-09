package u2;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import b3.AbstractC0545d;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import f1.AbstractC0703a;
import java.nio.charset.Charset;
import java.util.List;
import n2.C1146a;
import n2.l;
import n2.m;
import w1.C1658b;
import x1.c;
import x1.e;
import x1.r;
import x1.y;

/* renamed from: u2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1539a implements m {

    /* renamed from: n, reason: collision with root package name */
    public final r f15554n = new r();

    /* renamed from: o, reason: collision with root package name */
    public final boolean f15555o;

    /* renamed from: p, reason: collision with root package name */
    public final int f15556p;

    /* renamed from: q, reason: collision with root package name */
    public final int f15557q;

    /* renamed from: r, reason: collision with root package name */
    public final String f15558r;

    /* renamed from: s, reason: collision with root package name */
    public final float f15559s;

    /* renamed from: t, reason: collision with root package name */
    public final int f15560t;

    public C1539a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f15556p = 0;
            this.f15557q = -1;
            this.f15558r = "sans-serif";
            this.f15555o = false;
            this.f15559s = 0.85f;
            this.f15560t = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f15556p = bArr[24];
        this.f15557q = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f15558r = "Serif".equals(new String(bArr, 43, bArr.length - 43, AbstractC0545d.f8670c)) ? "serif" : "sans-serif";
        int i5 = bArr[25] * 20;
        this.f15560t = i5;
        boolean z4 = (bArr[0] & 32) != 0;
        this.f15555o = z4;
        if (z4) {
            this.f15559s = y.h(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i5, 0.0f, 0.95f);
        } else {
            this.f15559s = 0.85f;
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i5, int i6, int i7, int i8, int i9) {
        if (i5 != i6) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i5 >>> 8) | ((i5 & 255) << 24)), i7, i8, i9 | 33);
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, int i5, int i6, int i7, int i8, int i9) {
        if (i5 != i6) {
            int i10 = i9 | 33;
            boolean z4 = (i5 & 1) != 0;
            boolean z5 = (i5 & 2) != 0;
            if (z4) {
                if (z5) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i7, i8, i10);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i7, i8, i10);
                }
            } else if (z5) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i7, i8, i10);
            }
            boolean z6 = (i5 & 4) != 0;
            if (z6) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i7, i8, i10);
            }
            if (z6 || z4 || z5) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i7, i8, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n2.m
    public final void k(byte[] bArr, int i5, int i6, l lVar, e eVar) {
        String s5;
        int i7 = 1;
        r rVar = this.f15554n;
        rVar.E(bArr, i5 + i6);
        rVar.G(i5);
        int i8 = 2;
        int i9 = 0;
        c.d(rVar.a() >= 2);
        int A4 = rVar.A();
        if (A4 == 0) {
            s5 = "";
        } else {
            int i10 = rVar.f16707b;
            Charset C4 = rVar.C();
            int i11 = A4 - (rVar.f16707b - i10);
            if (C4 == null) {
                C4 = AbstractC0545d.f8670c;
            }
            s5 = rVar.s(i11, C4);
        }
        if (s5.isEmpty()) {
            C0580I c0580i = AbstractC0582K.f8806o;
            eVar.b(new C1146a(f0.f8859r, -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s5);
        c(spannableStringBuilder, this.f15556p, 0, 0, spannableStringBuilder.length(), 16711680);
        b(spannableStringBuilder, this.f15557q, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f15558r;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f5 = this.f15559s;
        while (rVar.a() >= 8) {
            int i12 = rVar.f16707b;
            int g5 = rVar.g();
            int g6 = rVar.g();
            if (g6 == 1937013100) {
                c.d(rVar.a() >= i8 ? i7 : i9);
                int A5 = rVar.A();
                int i13 = i9;
                while (i13 < A5) {
                    c.d(rVar.a() >= 12 ? i7 : i9);
                    int A6 = rVar.A();
                    int A7 = rVar.A();
                    rVar.H(i8);
                    int u4 = rVar.u();
                    rVar.H(i7);
                    int g7 = rVar.g();
                    if (A7 > spannableStringBuilder.length()) {
                        StringBuilder j5 = AbstractC0703a.j("Truncating styl end (", A7, ") to cueText.length() (");
                        j5.append(spannableStringBuilder.length());
                        j5.append(").");
                        c.x("Tx3gParser", j5.toString());
                        A7 = spannableStringBuilder.length();
                    }
                    if (A6 >= A7) {
                        c.x("Tx3gParser", "Ignoring styl with start (" + A6 + ") >= end (" + A7 + ").");
                    } else {
                        int i14 = A7;
                        c(spannableStringBuilder, u4, this.f15556p, A6, i14, 0);
                        b(spannableStringBuilder, g7, this.f15557q, A6, i14, 0);
                    }
                    i7 = 1;
                    i13++;
                    i8 = 2;
                    i9 = 0;
                }
            } else if (g6 == 1952608120 && this.f15555o) {
                i8 = 2;
                c.d(rVar.a() >= 2 ? i7 : 0);
                f5 = y.h(rVar.A() / this.f15560t, 0.0f, 0.95f);
            } else {
                i8 = 2;
            }
            rVar.G(i12 + g5);
            i9 = 0;
        }
        eVar.b(new C1146a(AbstractC0582K.p(new C1658b(spannableStringBuilder, null, null, null, f5, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f)), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // n2.m
    public final int m() {
        return 2;
    }
}
