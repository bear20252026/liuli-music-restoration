package m1;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import d.F;
import java.util.stream.IntStream;

/* loaded from: classes.dex */
public final class w implements Spannable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11891a = false;

    /* renamed from: b, reason: collision with root package name */
    public Spannable f11892b;

    public w(Spannable spannable) {
        this.f11892b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f11892b;
        if (!this.f11891a) {
            if ((Build.VERSION.SDK_INT < 28 ? new F(11) : new F(11)).A(spannable)) {
                this.f11892b = new SpannableString(spannable);
            }
        }
        this.f11891a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i5) {
        return this.f11892b.charAt(i5);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f11892b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f11892b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f11892b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f11892b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f11892b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i5, int i6, Class cls) {
        return this.f11892b.getSpans(i5, i6, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f11892b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i5, int i6, Class cls) {
        return this.f11892b.nextSpanTransition(i5, i6, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f11892b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i5, int i6, int i7) {
        a();
        this.f11892b.setSpan(obj, i5, i6, i7);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i5, int i6) {
        return this.f11892b.subSequence(i5, i6);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f11892b.toString();
    }
}
