package R0;

import C3.l;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import g0.L;
import i0.AbstractC0812e;
import i0.C0814g;
import i0.C0815h;

/* loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0812e f6920a;

    public a(AbstractC0812e abstractC0812e) {
        this.f6920a = abstractC0812e;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            C0814g c0814g = C0814g.f9978a;
            AbstractC0812e abstractC0812e = this.f6920a;
            if (l.a(abstractC0812e, c0814g)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (abstractC0812e instanceof C0815h) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((C0815h) abstractC0812e).f9979a);
                textPaint.setStrokeMiter(((C0815h) abstractC0812e).f9980b);
                int i5 = ((C0815h) abstractC0812e).f9982d;
                textPaint.setStrokeJoin(L.t(i5, 0) ? Paint.Join.MITER : L.t(i5, 1) ? Paint.Join.ROUND : L.t(i5, 2) ? Paint.Join.BEVEL : Paint.Join.MITER);
                int i6 = ((C0815h) abstractC0812e).f9981c;
                textPaint.setStrokeCap(L.s(i6, 0) ? Paint.Cap.BUTT : L.s(i6, 1) ? Paint.Cap.ROUND : L.s(i6, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT);
                ((C0815h) abstractC0812e).getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
