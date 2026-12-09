package x;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.b0;

/* renamed from: x.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1681B implements InterfaceC1618L {

    /* renamed from: n, reason: collision with root package name */
    public final C1723x f16522n;

    /* renamed from: o, reason: collision with root package name */
    public final b0 f16523o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC1725z f16524p;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f16525q = new HashMap();

    public C1681B(C1723x c1723x, b0 b0Var) {
        this.f16522n = c1723x;
        this.f16523o = b0Var;
        this.f16524p = (InterfaceC1725z) c1723x.f16645b.a();
    }

    @Override // T0.b
    public final long A(long j5) {
        return this.f16523o.A(j5);
    }

    @Override // T0.b
    public final float B(float f5) {
        return this.f16523o.B(f5);
    }

    @Override // T0.b
    public final float L(long j5) {
        return this.f16523o.L(j5);
    }

    @Override // T0.b
    public final int Q(float f5) {
        return this.f16523o.Q(f5);
    }

    @Override // T0.b
    public final float a() {
        return this.f16523o.a();
    }

    public final List b(long j5, int i5) {
        HashMap hashMap = this.f16525q;
        List list = (List) hashMap.get(Integer.valueOf(i5));
        if (list != null) {
            return list;
        }
        InterfaceC1725z interfaceC1725z = this.f16524p;
        Object b5 = interfaceC1725z.b(i5);
        List S4 = this.f16523o.S(b5, this.f16522n.a(b5, i5, interfaceC1725z.d(i5)));
        int size = S4.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(((InterfaceC1615I) S4.get(i6)).b(j5));
        }
        hashMap.put(Integer.valueOf(i5), arrayList);
        return arrayList;
    }

    @Override // T0.b
    public final long d0(long j5) {
        return this.f16523o.d0(j5);
    }

    @Override // w0.InterfaceC1647q
    public final T0.k getLayoutDirection() {
        return this.f16523o.getLayoutDirection();
    }

    @Override // T0.b
    public final float j0(long j5) {
        return this.f16523o.j0(j5);
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K l(int i5, int i6, Map map, B3.c cVar) {
        return this.f16523o.l(i5, i6, map, cVar);
    }

    @Override // T0.b
    public final float r() {
        return this.f16523o.r();
    }

    @Override // T0.b
    public final long s0(float f5) {
        return this.f16523o.s0(f5);
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K w0(int i5, int i6, Map map, B3.c cVar) {
        return this.f16523o.w0(i5, i6, map, cVar);
    }

    @Override // w0.InterfaceC1647q
    public final boolean x() {
        return this.f16523o.x();
    }

    @Override // T0.b
    public final float y0(int i5) {
        return this.f16523o.y0(i5);
    }

    @Override // T0.b
    public final long z(float f5) {
        return this.f16523o.z(f5);
    }

    @Override // T0.b
    public final float z0(float f5) {
        return this.f16523o.z0(f5);
    }
}
