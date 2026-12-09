package K1;

import G.C0182k;
import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: K1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0303i extends AbstractC0295a {

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f4565h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public Handler f4566i;

    /* renamed from: j, reason: collision with root package name */
    public A1.J f4567j;

    @Override // K1.AbstractC0295a
    public final void d() {
        for (C0302h c0302h : this.f4565h.values()) {
            c0302h.f4557a.c(c0302h.f4558b);
        }
    }

    @Override // K1.AbstractC0295a
    public final void f() {
        for (C0302h c0302h : this.f4565h.values()) {
            c0302h.f4557a.e(c0302h.f4558b);
        }
    }

    @Override // K1.AbstractC0295a
    public void j() {
        Iterator it = this.f4565h.values().iterator();
        while (it.hasNext()) {
            ((C0302h) it.next()).f4557a.j();
        }
    }

    @Override // K1.AbstractC0295a
    public void p() {
        HashMap hashMap = this.f4565h;
        for (C0302h c0302h : hashMap.values()) {
            c0302h.f4557a.o(c0302h.f4558b);
            AbstractC0295a abstractC0295a = c0302h.f4557a;
            D2.a aVar = c0302h.f4559c;
            abstractC0295a.r(aVar);
            abstractC0295a.q(aVar);
        }
        hashMap.clear();
    }

    public abstract A t(Object obj, A a5);

    public long u(long j5, Object obj) {
        return j5;
    }

    public int v(int i5, Object obj) {
        return i5;
    }

    public abstract void w(Object obj, AbstractC0295a abstractC0295a, u1.g0 g0Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [K1.B, K1.g] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, K1.D] */
    /* JADX WARN: Type inference failed for: r3v2, types: [G1.k, java.lang.Object] */
    public final void x(final Object obj, AbstractC0295a abstractC0295a) {
        HashMap hashMap = this.f4565h;
        x1.c.d(!hashMap.containsKey(obj));
        ?? r12 = new B() { // from class: K1.g
            @Override // K1.B
            public final void a(AbstractC0295a abstractC0295a2, u1.g0 g0Var) {
                AbstractC0303i.this.w(obj, abstractC0295a2, g0Var);
            }
        };
        D2.a aVar = new D2.a(this, obj);
        hashMap.put(obj, new C0302h(abstractC0295a, r12, aVar));
        Handler handler = this.f4566i;
        handler.getClass();
        abstractC0295a.getClass();
        C0182k c0182k = abstractC0295a.f4485c;
        c0182k.getClass();
        ?? obj2 = new Object();
        obj2.f4342a = handler;
        obj2.f4343b = aVar;
        ((CopyOnWriteArrayList) c0182k.f2632q).add(obj2);
        Handler handler2 = this.f4566i;
        handler2.getClass();
        G1.l lVar = abstractC0295a.f4486d;
        lVar.getClass();
        ?? obj3 = new Object();
        obj3.f2756a = handler2;
        obj3.f2757b = aVar;
        lVar.f2760c.add(obj3);
        A1.J j5 = this.f4567j;
        E1.l lVar2 = this.f4489g;
        x1.c.j(lVar2);
        abstractC0295a.k(r12, j5, lVar2);
        if (!this.f4484b.isEmpty()) {
            return;
        }
        abstractC0295a.c(r12);
    }
}
