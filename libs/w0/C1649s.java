package w0;

import java.util.Map;

/* renamed from: w0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1649s implements InterfaceC1618L, InterfaceC1647q {

    /* renamed from: n, reason: collision with root package name */
    public final T0.k f16088n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1647q f16089o;

    public C1649s(InterfaceC1647q interfaceC1647q, T0.k kVar) {
        this.f16088n = kVar;
        this.f16089o = interfaceC1647q;
    }

    @Override // T0.b
    public final long A(long j5) {
        return this.f16089o.A(j5);
    }

    @Override // T0.b
    public final float B(float f5) {
        return this.f16089o.B(f5);
    }

    @Override // T0.b
    public final float L(long j5) {
        return this.f16089o.L(j5);
    }

    @Override // T0.b
    public final int Q(float f5) {
        return this.f16089o.Q(f5);
    }

    @Override // T0.b
    public final float a() {
        return this.f16089o.a();
    }

    @Override // T0.b
    public final long d0(long j5) {
        return this.f16089o.d0(j5);
    }

    @Override // w0.InterfaceC1647q
    public final T0.k getLayoutDirection() {
        return this.f16088n;
    }

    @Override // T0.b
    public final float j0(long j5) {
        return this.f16089o.j0(j5);
    }

    @Override // T0.b
    public final float r() {
        return this.f16089o.r();
    }

    @Override // T0.b
    public final long s0(float f5) {
        return this.f16089o.s0(f5);
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K w0(int i5, int i6, Map map, B3.c cVar) {
        if (i5 < 0) {
            i5 = 0;
        }
        if (i6 < 0) {
            i6 = 0;
        }
        if ((i5 & (-16777216)) == 0 && ((-16777216) & i6) == 0) {
            return new C1648r(i5, i6, map);
        }
        e3.d.Y("Size(" + i5 + " x " + i6 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // w0.InterfaceC1647q
    public final boolean x() {
        return this.f16089o.x();
    }

    @Override // T0.b
    public final float y0(int i5) {
        return this.f16089o.y0(i5);
    }

    @Override // T0.b
    public final long z(float f5) {
        return this.f16089o.z(f5);
    }

    @Override // T0.b
    public final float z0(float f5) {
        return this.f16089o.z0(f5);
    }
}
