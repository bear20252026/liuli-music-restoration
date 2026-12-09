package I0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f3082a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3083b;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3085d;

    /* renamed from: e, reason: collision with root package name */
    public J0.g f3086e;

    /* renamed from: f, reason: collision with root package name */
    public final Layout f3087f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3088g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3089h;

    /* renamed from: i, reason: collision with root package name */
    public final int f3090i;

    /* renamed from: j, reason: collision with root package name */
    public final float f3091j;

    /* renamed from: k, reason: collision with root package name */
    public final float f3092k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f3093l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f3094m;

    /* renamed from: n, reason: collision with root package name */
    public final int f3095n;

    /* renamed from: o, reason: collision with root package name */
    public final K0.h[] f3096o;

    /* renamed from: q, reason: collision with root package name */
    public H0.p f3098q;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3084c = true;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f3097p = new Rect();

    /* JADX WARN: Removed duplicated region for block: B:60:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public z(java.lang.CharSequence r40, float r41, android.text.TextPaint r42, int r43, android.text.TextUtils.TruncateAt r44, int r45, boolean r46, int r47, int r48, int r49, int r50, int r51, int r52, I0.n r53) {
        /*
            Method dump skipped, instructions count: 853
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.z.<init>(java.lang.CharSequence, float, android.text.TextPaint, int, android.text.TextUtils$TruncateAt, int, boolean, int, int, int, int, int, int, I0.n):void");
    }

    public final int a() {
        boolean z4 = this.f3085d;
        Layout layout = this.f3087f;
        return (z4 ? layout.getLineBottom(this.f3088g - 1) : layout.getHeight()) + this.f3089h + this.f3090i + this.f3095n;
    }

    public final float b(int i5) {
        if (i5 == this.f3088g - 1) {
            return this.f3091j + this.f3092k;
        }
        return 0.0f;
    }

    public final H0.p c() {
        H0.p pVar = this.f3098q;
        if (pVar != null) {
            C3.l.c(pVar);
            return pVar;
        }
        H0.p pVar2 = new H0.p(this.f3087f);
        this.f3098q = pVar2;
        return pVar2;
    }

    public final float d(int i5) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f3089h + ((i5 != this.f3088g + (-1) || (fontMetricsInt = this.f3094m) == null) ? this.f3087f.getLineBaseline(i5) : g(i5) - fontMetricsInt.ascent);
    }

    public final float e(int i5) {
        Paint.FontMetricsInt fontMetricsInt;
        int i6 = this.f3088g;
        int i7 = i6 - 1;
        Layout layout = this.f3087f;
        if (i5 != i7 || (fontMetricsInt = this.f3094m) == null) {
            return this.f3089h + layout.getLineBottom(i5) + (i5 == i6 + (-1) ? this.f3090i : 0);
        }
        return layout.getLineBottom(i5 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i5) {
        Layout layout = this.f3087f;
        return layout.getEllipsisStart(i5) == 0 ? layout.getLineEnd(i5) : layout.getText().length();
    }

    public final float g(int i5) {
        return this.f3087f.getLineTop(i5) + (i5 == 0 ? 0 : this.f3089h);
    }

    public final float h(int i5, boolean z4) {
        return b(this.f3087f.getLineForOffset(i5)) + c().i(i5, true, z4);
    }

    public final float i(int i5, boolean z4) {
        return b(this.f3087f.getLineForOffset(i5)) + c().i(i5, false, z4);
    }

    public final J0.g j() {
        J0.g gVar = this.f3086e;
        if (gVar != null) {
            return gVar;
        }
        Layout layout = this.f3087f;
        J0.g gVar2 = new J0.g(layout.getText(), layout.getText().length(), this.f3082a.getTextLocale());
        this.f3086e = gVar2;
        return gVar2;
    }
}
