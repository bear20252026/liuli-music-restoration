package z0;

import N.C0346d;
import N.C0357i0;
import N.C0372q;
import N.C0374r0;
import android.content.Context;

/* renamed from: z0.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1817f0 extends AbstractC1806a {

    /* renamed from: v, reason: collision with root package name */
    public final C0357i0 f17527v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17528w;

    public C1817f0(Context context) {
        super(context, null, 0);
        this.f17527v = C0346d.Q(null, N.V.f5595s);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // z0.AbstractC1806a
    public final void a(int i5, C0372q c0372q) {
        int i6;
        c0372q.Z(420213850);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(this) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i6 & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            B3.e eVar = (B3.e) this.f17527v.getValue();
            if (eVar == null) {
                c0372q.X(358373017);
            } else {
                c0372q.X(150107752);
                eVar.invoke(c0372q, 0);
            }
            c0372q.q(false);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.S(i5, 11, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C1817f0.class.getName();
    }

    @Override // z0.AbstractC1806a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f17528w;
    }

    public final void setContent(B3.e eVar) {
        this.f17528w = true;
        this.f17527v.setValue(eVar);
        if (isAttachedToWindow()) {
            c();
        }
    }
}
