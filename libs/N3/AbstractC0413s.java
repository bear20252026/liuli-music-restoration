package N3;

import L2.C0337c;
import s3.AbstractC1485a;
import s3.C1489e;
import s3.C1494j;
import s3.InterfaceC1490f;
import s3.InterfaceC1491g;
import s3.InterfaceC1492h;
import s3.InterfaceC1493i;

/* renamed from: N3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0413s extends AbstractC1485a implements InterfaceC1490f {

    /* renamed from: o, reason: collision with root package name */
    public static final r f6095o = new r(C1489e.f14695n, new C0337c(2));

    public AbstractC0413s() {
        super(C1489e.f14695n);
    }

    public abstract void S(InterfaceC1493i interfaceC1493i, Runnable runnable);

    public void T(InterfaceC1493i interfaceC1493i, Runnable runnable) {
        S(interfaceC1493i, runnable);
    }

    public boolean U(InterfaceC1493i interfaceC1493i) {
        return !(this instanceof u0);
    }

    public AbstractC0413s V(int i5, String str) {
        S3.a.c(i5);
        return new S3.g(this, i5, str);
    }

    @Override // s3.AbstractC1485a, s3.InterfaceC1493i
    public final InterfaceC1491g i(InterfaceC1492h interfaceC1492h) {
        C3.l.f(interfaceC1492h, "key");
        if (!(interfaceC1492h instanceof r)) {
            if (C1489e.f14695n == interfaceC1492h) {
                return this;
            }
            return null;
        }
        r rVar = (r) interfaceC1492h;
        InterfaceC1492h interfaceC1492h2 = this.f14689n;
        C3.l.f(interfaceC1492h2, "key");
        if (interfaceC1492h2 != rVar && rVar.f6093o != interfaceC1492h2) {
            return null;
        }
        InterfaceC1491g interfaceC1491g = (InterfaceC1491g) rVar.f6092n.invoke(this);
        if (interfaceC1491g instanceof InterfaceC1491g) {
            return interfaceC1491g;
        }
        return null;
    }

    @Override // s3.AbstractC1485a, s3.InterfaceC1493i
    public final InterfaceC1493i q(InterfaceC1492h interfaceC1492h) {
        C3.l.f(interfaceC1492h, "key");
        boolean z4 = interfaceC1492h instanceof r;
        C1494j c1494j = C1494j.f14697n;
        if (z4) {
            r rVar = (r) interfaceC1492h;
            InterfaceC1492h interfaceC1492h2 = this.f14689n;
            C3.l.f(interfaceC1492h2, "key");
            if ((interfaceC1492h2 == rVar || rVar.f6093o == interfaceC1492h2) && ((InterfaceC1491g) rVar.f6092n.invoke(this)) != null) {
                return c1494j;
            }
        } else if (C1489e.f14695n == interfaceC1492h) {
            return c1494j;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0419y.k(this);
    }
}
