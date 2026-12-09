package L;

import N.InterfaceC0341a0;
import z0.C1842s;

/* loaded from: classes.dex */
public final /* synthetic */ class F extends C3.o implements I3.c {

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f4711u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(int i5, int i6, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i5);
        this.f4711u = i6;
    }

    @Override // B3.a
    public final Object a() {
        return get();
    }

    @Override // C3.d
    public final I3.a b() {
        C3.x.f1302a.getClass();
        return this;
    }

    @Override // I3.c
    public final Object get() {
        switch (this.f4711u) {
            case 0:
                return ((InterfaceC0341a0) this.f1282o).getValue();
            default:
                return ((C1842s) this.f1282o).getLayoutDirection();
        }
    }
}
