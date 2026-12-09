package s;

import p.AbstractC1244d;
import p.C1270v;
import p.InterfaceC1260l;

/* renamed from: s.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1425g implements InterfaceC1421e {

    /* renamed from: b, reason: collision with root package name */
    public final p.A0 f14462b = AbstractC1244d.r(125, 0, new C1270v(0.25f, 0.1f, 0.25f), 2);

    @Override // s.InterfaceC1421e
    public final float a(float f5, float f6, float f7) {
        float abs = Math.abs((f6 + f5) - f5);
        float f8 = (0.3f * f7) - (0.0f * abs);
        float f9 = f7 - f8;
        if ((abs <= f7) && f9 < abs) {
            f8 = f7 - abs;
        }
        return f5 - f8;
    }

    @Override // s.InterfaceC1421e
    public final InterfaceC1260l b() {
        return this.f14462b;
    }
}
