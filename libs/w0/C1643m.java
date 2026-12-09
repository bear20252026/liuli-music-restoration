package w0;

/* renamed from: w0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1643m implements InterfaceC1615I {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f16078n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC1615I f16079o;

    /* renamed from: p, reason: collision with root package name */
    public final int f16080p;

    /* renamed from: q, reason: collision with root package name */
    public final int f16081q;

    public /* synthetic */ C1643m(InterfaceC1615I interfaceC1615I, int i5, int i6, int i7) {
        this.f16078n = i7;
        this.f16079o = interfaceC1615I;
        this.f16080p = i5;
        this.f16081q = i6;
    }

    @Override // w0.InterfaceC1615I
    public final int a0(int i5) {
        switch (this.f16078n) {
            case 0:
                return this.f16079o.a0(i5);
            case 1:
                return this.f16079o.a0(i5);
            default:
                return this.f16079o.a0(i5);
        }
    }

    @Override // w0.InterfaceC1615I
    public final AbstractC1624S b(long j5) {
        switch (this.f16078n) {
            case 0:
                int i5 = this.f16081q;
                int i6 = this.f16080p;
                InterfaceC1615I interfaceC1615I = this.f16079o;
                if (i5 == 1) {
                    return new C1645o(i6 == 2 ? interfaceC1615I.e0(T0.a.g(j5)) : interfaceC1615I.a0(T0.a.g(j5)), T0.a.c(j5) ? T0.a.g(j5) : 32767, 0);
                }
                return new C1645o(T0.a.d(j5) ? T0.a.h(j5) : 32767, i6 == 2 ? interfaceC1615I.c(T0.a.h(j5)) : interfaceC1615I.g0(T0.a.h(j5)), 0);
            case 1:
                int i7 = this.f16081q;
                int i8 = this.f16080p;
                InterfaceC1615I interfaceC1615I2 = this.f16079o;
                if (i7 == 1) {
                    return new C1645o(i8 == 2 ? interfaceC1615I2.e0(T0.a.g(j5)) : interfaceC1615I2.a0(T0.a.g(j5)), T0.a.c(j5) ? T0.a.g(j5) : 32767, 1);
                }
                return new C1645o(T0.a.d(j5) ? T0.a.h(j5) : 32767, i8 == 2 ? interfaceC1615I2.c(T0.a.h(j5)) : interfaceC1615I2.g0(T0.a.h(j5)), 1);
            default:
                int i9 = this.f16081q;
                int i10 = this.f16080p;
                InterfaceC1615I interfaceC1615I3 = this.f16079o;
                if (i9 == 1) {
                    return new C1645o(i10 == 2 ? interfaceC1615I3.e0(T0.a.g(j5)) : interfaceC1615I3.a0(T0.a.g(j5)), T0.a.c(j5) ? T0.a.g(j5) : 32767, 2);
                }
                return new C1645o(T0.a.d(j5) ? T0.a.h(j5) : 32767, i10 == 2 ? interfaceC1615I3.c(T0.a.h(j5)) : interfaceC1615I3.g0(T0.a.h(j5)), 2);
        }
    }

    @Override // w0.InterfaceC1615I
    public final int c(int i5) {
        switch (this.f16078n) {
            case 0:
                return this.f16079o.c(i5);
            case 1:
                return this.f16079o.c(i5);
            default:
                return this.f16079o.c(i5);
        }
    }

    @Override // w0.InterfaceC1615I
    public final int e0(int i5) {
        switch (this.f16078n) {
            case 0:
                return this.f16079o.e0(i5);
            case 1:
                return this.f16079o.e0(i5);
            default:
                return this.f16079o.e0(i5);
        }
    }

    @Override // w0.InterfaceC1615I
    public final int g0(int i5) {
        switch (this.f16078n) {
            case 0:
                return this.f16079o.g0(i5);
            case 1:
                return this.f16079o.g0(i5);
            default:
                return this.f16079o.g0(i5);
        }
    }

    @Override // w0.InterfaceC1615I
    public final Object h() {
        switch (this.f16078n) {
            case 0:
                return this.f16079o.h();
            case 1:
                return this.f16079o.h();
            default:
                return this.f16079o.h();
        }
    }
}
