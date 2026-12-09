package o2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import w1.C1658b;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f13046a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13047b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f13048c;

    /* renamed from: d, reason: collision with root package name */
    public int f13049d;

    /* renamed from: e, reason: collision with root package name */
    public int f13050e;

    /* renamed from: f, reason: collision with root package name */
    public int f13051f;

    /* renamed from: g, reason: collision with root package name */
    public int f13052g;

    /* renamed from: h, reason: collision with root package name */
    public int f13053h;

    public b(int i5, int i6) {
        ArrayList arrayList = new ArrayList();
        this.f13046a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f13047b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.f13048c = sb;
        this.f13052g = i5;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.f13049d = 15;
        this.f13050e = 0;
        this.f13051f = 0;
        this.f13053h = i6;
    }

    public final void a(char c5) {
        StringBuilder sb = this.f13048c;
        if (sb.length() < 32) {
            sb.append(c5);
        }
    }

    public final void b() {
        StringBuilder sb = this.f13048c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.f13046a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C1224a c1224a = (C1224a) arrayList.get(size);
                int i5 = c1224a.f13045c;
                if (i5 != length) {
                    return;
                }
                c1224a.f13045c = i5 - 1;
            }
        }
    }

    public final C1658b c(int i5) {
        float f5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f13047b;
            if (i6 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i6));
            spannableStringBuilder.append('\n');
            i6++;
        }
        spannableStringBuilder.append((CharSequence) d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i7 = this.f13050e + this.f13051f;
        int length = (32 - i7) - spannableStringBuilder.length();
        int i8 = i7 - length;
        int i9 = i5 != Integer.MIN_VALUE ? i5 : (this.f13052g != 2 || (Math.abs(i8) >= 3 && length >= 0)) ? (this.f13052g != 2 || i8 <= 0) ? 0 : 2 : 1;
        if (i9 != 1) {
            if (i9 == 2) {
                i7 = 32 - length;
            }
            f5 = ((i7 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f5 = 0.5f;
        }
        int i10 = this.f13049d;
        if (i10 > 7) {
            i10 -= 17;
        } else if (this.f13052g == 1) {
            i10 -= this.f13053h - 1;
        }
        return new C1658b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i10, 1, Integer.MIN_VALUE, f5, i9, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13048c);
        int length = spannableStringBuilder.length();
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = 0;
        int i10 = 0;
        boolean z4 = false;
        while (true) {
            ArrayList arrayList = this.f13046a;
            if (i9 >= arrayList.size()) {
                break;
            }
            C1224a c1224a = (C1224a) arrayList.get(i9);
            boolean z5 = c1224a.f13044b;
            int i11 = c1224a.f13043a;
            if (i11 != 8) {
                boolean z6 = i11 == 7;
                if (i11 != 7) {
                    i8 = c.f13055B[i11];
                }
                z4 = z6;
            }
            int i12 = c1224a.f13045c;
            i9++;
            if (i12 != (i9 < arrayList.size() ? ((C1224a) arrayList.get(i9)).f13045c : length)) {
                if (i5 != -1 && !z5) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i5, i12, 33);
                    i5 = -1;
                } else if (i5 == -1 && z5) {
                    i5 = i12;
                }
                if (i6 != -1 && !z4) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i6, i12, 33);
                    i6 = -1;
                } else if (i6 == -1 && z4) {
                    i6 = i12;
                }
                if (i8 != i7) {
                    if (i7 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i7), i10, i12, 33);
                    }
                    i7 = i8;
                    i10 = i12;
                }
            }
        }
        if (i5 != -1 && i5 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i5, length, 33);
        }
        if (i6 != -1 && i6 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i6, length, 33);
        }
        if (i10 != length && i7 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i7), i10, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f13046a.isEmpty() && this.f13047b.isEmpty() && this.f13048c.length() == 0;
    }
}
