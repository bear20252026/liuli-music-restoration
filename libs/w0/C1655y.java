package w0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p3.C1314v;

/* renamed from: w0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1655y implements b0, InterfaceC1618L {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1607A f16098n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1612F f16099o;

    public C1655y(C1612F c1612f) {
        this.f16099o = c1612f;
        this.f16098n = c1612f.f16018u;
    }

    @Override // T0.b
    public final long A(long j5) {
        return this.f16098n.A(j5);
    }

    @Override // T0.b
    public final float B(float f5) {
        return this.f16098n.a() * f5;
    }

    @Override // T0.b
    public final float L(long j5) {
        return this.f16098n.L(j5);
    }

    @Override // T0.b
    public final int Q(float f5) {
        return this.f16098n.Q(f5);
    }

    @Override // w0.b0
    public final List S(Object obj, B3.e eVar) {
        C1612F c1612f = this.f16099o;
        y0.D d5 = (y0.D) c1612f.f16017t.get(obj);
        List m2 = d5 != null ? d5.m() : null;
        if (m2 != null) {
            return m2;
        }
        P.d dVar = c1612f.f16023z;
        int i5 = dVar.f6367p;
        int i6 = c1612f.f16015r;
        if (i5 < i6) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.".toString());
        }
        if (i5 == i6) {
            dVar.b(obj);
        } else {
            Object[] objArr = dVar.f6365n;
            Object obj2 = objArr[i6];
            objArr[i6] = obj;
        }
        c1612f.f16015r++;
        HashMap hashMap = c1612f.f16020w;
        if (!hashMap.containsKey(obj)) {
            c1612f.f16022y.put(obj, c1612f.g(obj, eVar));
            y0.D d6 = c1612f.f16011n;
            if (d6.f16955J.f17039c == 3) {
                d6.P(true);
            } else {
                y0.D.Q(d6, true, 6);
            }
        }
        y0.D d7 = (y0.D) hashMap.get(obj);
        if (d7 == null) {
            return C1314v.f13647n;
        }
        List q02 = d7.f16955J.f17054r.q0();
        P.a aVar = (P.a) q02;
        int i7 = aVar.f6359n.f6367p;
        for (int i8 = 0; i8 < i7; i8++) {
            ((y0.J) aVar.get(i8)).f17028T.f17038b = true;
        }
        return q02;
    }

    @Override // T0.b
    public final float a() {
        return this.f16098n.f15996o;
    }

    @Override // T0.b
    public final long d0(long j5) {
        return this.f16098n.d0(j5);
    }

    @Override // w0.InterfaceC1647q
    public final T0.k getLayoutDirection() {
        return this.f16098n.f15995n;
    }

    @Override // T0.b
    public final float j0(long j5) {
        return this.f16098n.j0(j5);
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K l(int i5, int i6, Map map, B3.c cVar) {
        return this.f16098n.w0(i5, i6, map, cVar);
    }

    @Override // T0.b
    public final float r() {
        return this.f16098n.f15997p;
    }

    @Override // T0.b
    public final long s0(float f5) {
        return this.f16098n.s0(f5);
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K w0(int i5, int i6, Map map, B3.c cVar) {
        return this.f16098n.w0(i5, i6, map, cVar);
    }

    @Override // w0.InterfaceC1647q
    public final boolean x() {
        return this.f16098n.x();
    }

    @Override // T0.b
    public final float y0(int i5) {
        return this.f16098n.y0(i5);
    }

    @Override // T0.b
    public final long z(float f5) {
        return this.f16098n.z(f5);
    }

    @Override // T0.b
    public final float z0(float f5) {
        return f5 / this.f16098n.a();
    }
}
