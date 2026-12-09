package R0;

import N.C0346d;
import N.C0357i0;
import N.F;
import N.V;
import P0.k;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import f0.C0702f;
import g0.P;

/* loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a, reason: collision with root package name */
    public final P f6921a;

    /* renamed from: b, reason: collision with root package name */
    public final float f6922b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f6923c = C0346d.Q(new C0702f(9205357640488583168L), V.f5595s);

    /* renamed from: d, reason: collision with root package name */
    public final F f6924d = C0346d.F(new A.b(21, this));

    public b(P p4, float f5) {
        this.f6921a = p4;
        this.f6922b = f5;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        k.c(textPaint, this.f6922b);
        textPaint.setShader((Shader) this.f6924d.getValue());
    }
}
