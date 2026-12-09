package N3;

import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class c0 extends C0403h {

    /* renamed from: v, reason: collision with root package name */
    public final f0 f6052v;

    public c0(InterfaceC1488d interfaceC1488d, f0 f0Var) {
        super(1, interfaceC1488d);
        this.f6052v = f0Var;
    }

    @Override // N3.C0403h
    public final String A() {
        return "AwaitContinuation";
    }

    @Override // N3.C0403h
    public final Throwable r(f0 f0Var) {
        Throwable c5;
        f0 f0Var2 = this.f6052v;
        f0Var2.getClass();
        Object obj = f0.f6064n.get(f0Var2);
        return (!(obj instanceof e0) || (c5 = ((e0) obj).c()) == null) ? obj instanceof C0411p ? ((C0411p) obj).f6086a : f0Var.C() : c5;
    }
}
