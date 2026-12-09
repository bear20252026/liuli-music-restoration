package V;

import B3.g;
import C.C0086m;
import C.K;
import C3.l;
import C3.z;
import N.C0372q;
import N.C0374r0;
import java.util.ArrayList;
import o3.InterfaceC1230e;

/* loaded from: classes.dex */
public final class a implements B3.e, B3.f, g, InterfaceC1230e {

    /* renamed from: n, reason: collision with root package name */
    public final int f7319n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f7320o;

    /* renamed from: p, reason: collision with root package name */
    public Object f7321p;

    /* renamed from: q, reason: collision with root package name */
    public C0374r0 f7322q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f7323r;

    public a(int i5, Object obj, boolean z4) {
        this.f7319n = i5;
        this.f7320o = z4;
        this.f7321p = obj;
    }

    public final Object b(Object obj, C0372q c0372q, int i5) {
        c0372q.Z(this.f7319n);
        e(c0372q);
        int a5 = c0372q.g(this) ? f.a(2, 1) : f.a(1, 1);
        Object obj2 = this.f7321p;
        l.d(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        z.d(3, obj2);
        Object c5 = ((B3.f) obj2).c(obj, c0372q, Integer.valueOf(a5 | i5));
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0086m(this, obj, i5, 6);
        }
        return c5;
    }

    @Override // B3.f
    public final /* bridge */ /* synthetic */ Object c(Object obj, Object obj2, Object obj3) {
        return b(obj, (C0372q) obj2, ((Number) obj3).intValue());
    }

    public final Object d(Object obj, Object obj2, C0372q c0372q, int i5) {
        c0372q.Z(this.f7319n);
        e(c0372q);
        int a5 = c0372q.g(this) ? f.a(2, 2) : f.a(1, 2);
        Object obj3 = this.f7321p;
        l.d(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = 'p1')] kotlin.Any?, @[ParameterName(name = 'p2')] kotlin.Any?, @[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        z.d(4, obj3);
        Object i6 = ((g) obj3).i(obj, obj2, c0372q, Integer.valueOf(a5 | i5));
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new K(i5, 3, this, obj, obj2);
        }
        return i6;
    }

    public final void e(C0372q c0372q) {
        C0374r0 A4;
        if (!this.f7320o || (A4 = c0372q.A()) == null) {
            return;
        }
        c0372q.getClass();
        A4.f5712a |= 1;
        if (f.c(this.f7322q, A4)) {
            this.f7322q = A4;
            return;
        }
        ArrayList arrayList = this.f7323r;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f7323r = arrayList2;
            arrayList2.add(A4);
            return;
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (f.c((C0374r0) arrayList.get(i5), A4)) {
                arrayList.set(i5, A4);
                return;
            }
        }
        arrayList.add(A4);
    }

    @Override // B3.g
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        return d(obj, obj2, (C0372q) obj3, ((Number) obj4).intValue());
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        int intValue = ((Number) obj2).intValue();
        c0372q.Z(this.f7319n);
        e(c0372q);
        int a5 = intValue | (c0372q.g(this) ? f.a(2, 0) : f.a(1, 0));
        Object obj3 = this.f7321p;
        l.d(obj3, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = 'c')] androidx.compose.runtime.Composer, @[ParameterName(name = 'changed')] kotlin.Int, kotlin.Any?>");
        z.d(2, obj3);
        Object invoke = ((B3.e) obj3).invoke(c0372q, Integer.valueOf(a5));
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            z.d(2, this);
            u4.f5715d = this;
        }
        return invoke;
    }
}
