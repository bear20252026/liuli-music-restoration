package z;

import android.graphics.Rect;
import android.view.View;
import f0.C0700d;
import o3.z;
import s3.InterfaceC1488d;
import y0.AbstractC1753f;
import y0.InterfaceC1759l;
import y0.Y;

/* renamed from: z.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1787j implements InterfaceC1778a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1759l f17294n;

    public C1787j(InterfaceC1759l interfaceC1759l) {
        this.f17294n = interfaceC1759l;
    }

    @Override // z.InterfaceC1778a
    public final Object e0(Y y2, B3.a aVar, InterfaceC1488d interfaceC1488d) {
        View v4 = AbstractC1753f.v(this.f17294n);
        long Z4 = y2.Z(0L);
        C0700d c0700d = (C0700d) aVar.a();
        C0700d i5 = c0700d != null ? c0700d.i(Z4) : null;
        if (i5 != null) {
            v4.requestRectangleOnScreen(new Rect((int) i5.f9517a, (int) i5.f9518b, (int) i5.f9519c, (int) i5.f9520d), false);
        }
        return z.f13166a;
    }
}
