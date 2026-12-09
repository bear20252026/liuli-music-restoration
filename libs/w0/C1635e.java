package w0;

import java.util.Map;
import y0.C1771y;

/* renamed from: w0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1635e implements InterfaceC1618L, InterfaceC1647q {

    /* renamed from: n, reason: collision with root package name */
    public final C1771y f16067n;

    public C1635e(C1771y c1771y) {
        this.f16067n = c1771y;
    }

    @Override // T0.b
    public final long A(long j5) {
        return this.f16067n.A(j5);
    }

    @Override // T0.b
    public final float B(float f5) {
        return this.f16067n.a() * f5;
    }

    @Override // T0.b
    public final float L(long j5) {
        return this.f16067n.L(j5);
    }

    @Override // T0.b
    public final int Q(float f5) {
        return this.f16067n.Q(f5);
    }

    @Override // T0.b
    public final float a() {
        return this.f16067n.a();
    }

    @Override // T0.b
    public final long d0(long j5) {
        return this.f16067n.d0(j5);
    }

    @Override // w0.InterfaceC1647q
    public final T0.k getLayoutDirection() {
        return this.f16067n.f17128y.f16952E;
    }

    @Override // T0.b
    public final float j0(long j5) {
        return this.f16067n.j0(j5);
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K l(int i5, int i6, Map map, B3.c cVar) {
        return this.f16067n.w0(i5, i6, map, cVar);
    }

    @Override // T0.b
    public final float r() {
        return this.f16067n.r();
    }

    @Override // T0.b
    public final long s0(float f5) {
        return this.f16067n.s0(f5);
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K w0(int i5, int i6, Map map, B3.c cVar) {
        if ((i5 & (-16777216)) == 0 && ((-16777216) & i6) == 0) {
            return new C1634d(i5, i6, map, cVar, this, 0);
        }
        e3.d.Y("Size(" + i5 + " x " + i6 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // w0.InterfaceC1647q
    public final boolean x() {
        return false;
    }

    @Override // T0.b
    public final float y0(int i5) {
        return this.f16067n.y0(i5);
    }

    @Override // T0.b
    public final long z(float f5) {
        return this.f16067n.z(f5);
    }

    @Override // T0.b
    public final float z0(float f5) {
        return f5 / this.f16067n.a();
    }
}
