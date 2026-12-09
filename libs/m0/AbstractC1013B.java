package m0;

import B2.b0;
import i0.InterfaceC0811d;

/* renamed from: m0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1013B {

    /* renamed from: a, reason: collision with root package name */
    public B3.c f11651a;

    public abstract void a(InterfaceC0811d interfaceC0811d);

    public B3.c b() {
        return this.f11651a;
    }

    public final void c() {
        B3.c b5 = b();
        if (b5 != null) {
            b5.invoke(this);
        }
    }

    public void d(b0 b0Var) {
        this.f11651a = b0Var;
    }
}
