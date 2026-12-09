package Z2;

import N.U0;
import N3.InterfaceC0401f;
import e4.D;
import e4.InterfaceC0694f;
import e4.InterfaceC0695g;
import g0.O;
import java.io.IOException;
import o3.z;

/* loaded from: classes.dex */
public final class f implements InterfaceC0695g, B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8013n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8014o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f8015p;

    public /* synthetic */ f(Object obj, int i5, Object obj2) {
        this.f8013n = i5;
        this.f8014o = obj;
        this.f8015p = obj2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f8013n) {
            case 0:
                try {
                    ((i4.h) ((InterfaceC0694f) this.f8014o)).d();
                } catch (Throwable unused) {
                }
                return z.f13166a;
            default:
                O o5 = (O) obj;
                C3.l.f(o5, "$this$graphicsLayer");
                U0 u02 = (U0) this.f8014o;
                o5.i(((Number) u02.getValue()).floatValue());
                o5.k(((Number) u02.getValue()).floatValue());
                o5.b(((Number) ((U0) this.f8015p).getValue()).floatValue());
                return z.f13166a;
        }
    }

    @Override // e4.InterfaceC0695g
    public void onFailure(InterfaceC0694f interfaceC0694f, IOException iOException) {
        if (((i4.h) interfaceC0694f).f10174C) {
            return;
        }
        ((InterfaceC0401f) this.f8015p).resumeWith(e3.d.J(iOException));
    }

    @Override // e4.InterfaceC0695g
    public void onResponse(InterfaceC0694f interfaceC0694f, D d5) {
        ((InterfaceC0401f) this.f8015p).resumeWith(d5);
    }
}
