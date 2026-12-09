package o;

import N.C0364m;
import N.C0372q;
import android.view.ViewConfiguration;
import h1.C0792h;
import p.C1272x;
import z0.AbstractC1819g0;

/* renamed from: o.Z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1186Z {

    /* renamed from: a, reason: collision with root package name */
    public static final float f12879a = ViewConfiguration.getScrollFriction();

    public static final C1272x a(C0372q c0372q) {
        T0.b bVar = (T0.b) c0372q.l(AbstractC1819g0.f17535f);
        boolean d5 = c0372q.d(bVar.a());
        Object N4 = c0372q.N();
        if (d5 || N4 == C0364m.f5651a) {
            N4 = new C1272x(new C0792h(bVar));
            c0372q.h0(N4);
        }
        return (C1272x) N4;
    }
}
