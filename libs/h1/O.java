package h1;

import android.graphics.Insets;
import android.view.WindowInsets;
import c1.C0563c;

/* loaded from: classes.dex */
public class O extends M {

    /* renamed from: n, reason: collision with root package name */
    public C0563c f9906n;

    /* renamed from: o, reason: collision with root package name */
    public C0563c f9907o;

    /* renamed from: p, reason: collision with root package name */
    public C0563c f9908p;

    public O(U u4, WindowInsets windowInsets) {
        super(u4, windowInsets);
        this.f9906n = null;
        this.f9907o = null;
        this.f9908p = null;
    }

    @Override // h1.Q
    public C0563c h() {
        Insets mandatorySystemGestureInsets;
        if (this.f9907o == null) {
            mandatorySystemGestureInsets = this.f9900c.getMandatorySystemGestureInsets();
            this.f9907o = C0563c.c(mandatorySystemGestureInsets);
        }
        return this.f9907o;
    }

    @Override // h1.Q
    public C0563c j() {
        Insets systemGestureInsets;
        if (this.f9906n == null) {
            systemGestureInsets = this.f9900c.getSystemGestureInsets();
            this.f9906n = C0563c.c(systemGestureInsets);
        }
        return this.f9906n;
    }

    @Override // h1.Q
    public C0563c l() {
        Insets tappableElementInsets;
        if (this.f9908p == null) {
            tappableElementInsets = this.f9900c.getTappableElementInsets();
            this.f9908p = C0563c.c(tappableElementInsets);
        }
        return this.f9908p;
    }

    @Override // h1.L, h1.Q
    public void r(C0563c c0563c) {
    }
}
