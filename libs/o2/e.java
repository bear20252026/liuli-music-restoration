package o2;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: A, reason: collision with root package name */
    public static final boolean[] f13083A;

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f13084B;

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f13085C;

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f13086D;

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f13087E;

    /* renamed from: v, reason: collision with root package name */
    public static final int f13088v = c(2, 2, 2, 0);

    /* renamed from: w, reason: collision with root package name */
    public static final int f13089w;

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f13090x;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f13091y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f13092z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13093a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f13094b = new SpannableStringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public boolean f13095c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13096d;

    /* renamed from: e, reason: collision with root package name */
    public int f13097e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13098f;

    /* renamed from: g, reason: collision with root package name */
    public int f13099g;

    /* renamed from: h, reason: collision with root package name */
    public int f13100h;

    /* renamed from: i, reason: collision with root package name */
    public int f13101i;

    /* renamed from: j, reason: collision with root package name */
    public int f13102j;

    /* renamed from: k, reason: collision with root package name */
    public int f13103k;

    /* renamed from: l, reason: collision with root package name */
    public int f13104l;

    /* renamed from: m, reason: collision with root package name */
    public int f13105m;

    /* renamed from: n, reason: collision with root package name */
    public int f13106n;

    /* renamed from: o, reason: collision with root package name */
    public int f13107o;

    /* renamed from: p, reason: collision with root package name */
    public int f13108p;

    /* renamed from: q, reason: collision with root package name */
    public int f13109q;

    /* renamed from: r, reason: collision with root package name */
    public int f13110r;

    /* renamed from: s, reason: collision with root package name */
    public int f13111s;

    /* renamed from: t, reason: collision with root package name */
    public int f13112t;

    /* renamed from: u, reason: collision with root package name */
    public int f13113u;

    static {
        int c5 = c(0, 0, 0, 0);
        f13089w = c5;
        int c6 = c(0, 0, 0, 3);
        f13090x = new int[]{0, 0, 0, 0, 0, 2, 0};
        f13091y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f13092z = new int[]{3, 3, 3, 3, 3, 3, 1};
        f13083A = new boolean[]{false, false, false, true, true, true, false};
        f13084B = new int[]{c5, c6, c5, c5, c6, c5, c5};
        f13085C = new int[]{0, 1, 2, 3, 4, 3, 4};
        f13086D = new int[]{0, 0, 0, 0, 0, 3, 3};
        f13087E = new int[]{c5, c5, c5, c5, c5, c6, c6};
    }

    public e() {
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(int r4, int r5, int r6, int r7) {
        /*
            r0 = 4
            x1.c.f(r4, r0)
            x1.c.f(r5, r0)
            x1.c.f(r6, r0)
            x1.c.f(r7, r0)
            r0 = 0
            r1 = 1
            r2 = 255(0xff, float:3.57E-43)
            if (r7 == 0) goto L1b
            if (r7 == r1) goto L1b
            r3 = 2
            if (r7 == r3) goto L1f
            r3 = 3
            if (r7 == r3) goto L1d
        L1b:
            r7 = r2
            goto L21
        L1d:
            r7 = r0
            goto L21
        L1f:
            r7 = 127(0x7f, float:1.78E-43)
        L21:
            if (r4 <= r1) goto L25
            r4 = r2
            goto L26
        L25:
            r4 = r0
        L26:
            if (r5 <= r1) goto L2a
            r5 = r2
            goto L2b
        L2a:
            r5 = r0
        L2b:
            if (r6 <= r1) goto L2e
            r0 = r2
        L2e:
            int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.e.c(int, int, int, int):int");
    }

    public final void a(char c5) {
        SpannableStringBuilder spannableStringBuilder = this.f13094b;
        if (c5 != '\n') {
            spannableStringBuilder.append(c5);
            return;
        }
        ArrayList arrayList = this.f13093a;
        arrayList.add(b());
        spannableStringBuilder.clear();
        if (this.f13107o != -1) {
            this.f13107o = 0;
        }
        if (this.f13108p != -1) {
            this.f13108p = 0;
        }
        if (this.f13109q != -1) {
            this.f13109q = 0;
        }
        if (this.f13111s != -1) {
            this.f13111s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f13102j && arrayList.size() < 15) {
                this.f13113u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13094b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f13107o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f13107o, length, 33);
            }
            if (this.f13108p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f13108p, length, 33);
            }
            if (this.f13109q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f13110r), this.f13109q, length, 33);
            }
            if (this.f13111s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f13112t), this.f13111s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f13093a.clear();
        this.f13094b.clear();
        this.f13107o = -1;
        this.f13108p = -1;
        this.f13109q = -1;
        this.f13111s = -1;
        this.f13113u = 0;
        this.f13095c = false;
        this.f13096d = false;
        this.f13097e = 4;
        this.f13098f = false;
        this.f13099g = 0;
        this.f13100h = 0;
        this.f13101i = 0;
        this.f13102j = 15;
        this.f13103k = 0;
        this.f13104l = 0;
        this.f13105m = 0;
        int i5 = f13089w;
        this.f13106n = i5;
        this.f13110r = f13088v;
        this.f13112t = i5;
    }

    public final void e(boolean z4, boolean z5) {
        int i5 = this.f13107o;
        SpannableStringBuilder spannableStringBuilder = this.f13094b;
        if (i5 != -1) {
            if (!z4) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f13107o, spannableStringBuilder.length(), 33);
                this.f13107o = -1;
            }
        } else if (z4) {
            this.f13107o = spannableStringBuilder.length();
        }
        if (this.f13108p == -1) {
            if (z5) {
                this.f13108p = spannableStringBuilder.length();
            }
        } else {
            if (z5) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f13108p, spannableStringBuilder.length(), 33);
            this.f13108p = -1;
        }
    }

    public final void f(int i5, int i6) {
        int i7 = this.f13109q;
        SpannableStringBuilder spannableStringBuilder = this.f13094b;
        if (i7 != -1 && this.f13110r != i5) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f13110r), this.f13109q, spannableStringBuilder.length(), 33);
        }
        if (i5 != f13088v) {
            this.f13109q = spannableStringBuilder.length();
            this.f13110r = i5;
        }
        if (this.f13111s != -1 && this.f13112t != i6) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f13112t), this.f13111s, spannableStringBuilder.length(), 33);
        }
        if (i6 != f13089w) {
            this.f13111s = spannableStringBuilder.length();
            this.f13112t = i6;
        }
    }
}
