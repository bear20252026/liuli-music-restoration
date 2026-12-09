package X;

/* renamed from: X.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0472g {

    /* renamed from: a, reason: collision with root package name */
    public l f7724a;

    /* renamed from: b, reason: collision with root package name */
    public int f7725b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7726c;

    /* renamed from: d, reason: collision with root package name */
    public int f7727d;

    public AbstractC0472g(int i5, l lVar) {
        int i6;
        int numberOfTrailingZeros;
        this.f7724a = lVar;
        this.f7725b = i5;
        if (i5 != 0) {
            l e5 = e();
            B2.C c5 = n.f7748a;
            int[] iArr = e5.f7744q;
            if (iArr != null) {
                i5 = iArr[0];
            } else {
                long j5 = e5.f7742o;
                int i7 = e5.f7743p;
                if (j5 != 0) {
                    numberOfTrailingZeros = Long.numberOfTrailingZeros(j5);
                } else {
                    long j6 = e5.f7741n;
                    if (j6 != 0) {
                        i7 += 64;
                        numberOfTrailingZeros = Long.numberOfTrailingZeros(j6);
                    }
                }
                i5 = numberOfTrailingZeros + i7;
            }
            synchronized (n.f7749b) {
                i6 = n.f7752e.a(i5);
            }
        } else {
            i6 = -1;
        }
        this.f7727d = i6;
    }

    public static void p(AbstractC0472g abstractC0472g) {
        n.f7748a.V(abstractC0472g);
    }

    public final void a() {
        synchronized (n.f7749b) {
            b();
            o();
        }
    }

    public void b() {
        n.f7750c = n.f7750c.d(d());
    }

    public abstract void c();

    public int d() {
        return this.f7725b;
    }

    public l e() {
        return this.f7724a;
    }

    public abstract B3.c f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract B3.c i();

    public final AbstractC0472g j() {
        B2.C c5 = n.f7748a;
        AbstractC0472g abstractC0472g = (AbstractC0472g) c5.H();
        c5.V(this);
        return abstractC0472g;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(B b5);

    public void o() {
        int i5 = this.f7727d;
        if (i5 >= 0) {
            n.u(i5);
            this.f7727d = -1;
        }
    }

    public void q(int i5) {
        this.f7725b = i5;
    }

    public void r(l lVar) {
        this.f7724a = lVar;
    }

    public void s(int i5) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot".toString());
    }

    public abstract AbstractC0472g t(B3.c cVar);
}
