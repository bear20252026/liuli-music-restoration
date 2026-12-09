package N3;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1540a;

/* renamed from: N3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0396a extends f0 implements InterfaceC1488d, InterfaceC0417w {

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC1493i f6046p;

    public AbstractC0396a(InterfaceC1493i interfaceC1493i, boolean z4) {
        super(z4);
        S((Y) interfaceC1493i.i(C0414t.f6098o));
        this.f6046p = interfaceC1493i.g(this);
    }

    @Override // N3.f0
    public final String E() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // N3.f0
    public final void R(D0.e eVar) {
        AbstractC0419y.n(eVar, this.f6046p);
    }

    @Override // N3.f0
    public final void a0(Object obj) {
        if (!(obj instanceof C0411p)) {
            j0(obj);
            return;
        }
        C0411p c0411p = (C0411p) obj;
        Throwable th = c0411p.f6086a;
        c0411p.getClass();
        i0(th, C0411p.f6085b.get(c0411p) != 0);
    }

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return this.f6046p;
    }

    public void i0(Throwable th, boolean z4) {
    }

    public void j0(Object obj) {
    }

    public final void k0(EnumC0418x enumC0418x, AbstractC0396a abstractC0396a, B3.e eVar) {
        Object invoke;
        int ordinal = enumC0418x.ordinal();
        o3.z zVar = o3.z.f13166a;
        if (ordinal == 0) {
            try {
                S3.a.j(zVar, e4.l.F(e4.l.v(eVar, abstractC0396a, this)));
                return;
            } finally {
                resumeWith(e3.d.J(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                C3.l.f(eVar, "<this>");
                e4.l.F(e4.l.v(eVar, abstractC0396a, this)).resumeWith(zVar);
                return;
            }
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            try {
                InterfaceC1493i interfaceC1493i = this.f6046p;
                Object n5 = S3.a.n(interfaceC1493i, null);
                try {
                    if (eVar instanceof AbstractC1540a) {
                        C3.z.d(2, eVar);
                        invoke = eVar.invoke(abstractC0396a, this);
                    } else {
                        invoke = e4.l.S(eVar, abstractC0396a, this);
                    }
                    S3.a.i(interfaceC1493i, n5);
                    if (invoke != t3.a.f14864n) {
                        resumeWith(invoke);
                    }
                } catch (Throwable th) {
                    S3.a.i(interfaceC1493i, n5);
                    throw th;
                }
            } catch (Throwable th2) {
            }
        }
    }

    @Override // N3.InterfaceC0417w
    public final InterfaceC1493i o() {
        return this.f6046p;
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        Throwable a5 = o3.m.a(obj);
        if (a5 != null) {
            obj = new C0411p(a5, false);
        }
        Object W4 = W(obj);
        if (W4 == AbstractC0419y.f6115e) {
            return;
        }
        t(W4);
    }
}
