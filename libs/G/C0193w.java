package G;

import A2.C0032v;
import C.InterfaceC0100t0;
import s0.C1473h;
import s3.InterfaceC1488d;
import u3.AbstractC1547h;

/* renamed from: G.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0193w extends AbstractC1547h implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public int f2670o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f2671p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0032v f2672q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0182k f2673r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0100t0 f2674s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0193w(C0032v c0032v, C0182k c0182k, InterfaceC0100t0 interfaceC0100t0, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f2672q = c0032v;
        this.f2673r = c0182k;
        this.f2674s = interfaceC0100t0;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0193w c0193w = new C0193w(this.f2672q, this.f2673r, this.f2674s, interfaceC1488d);
        c0193w.f2671p = obj;
        return c0193w;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0193w) create((s0.z) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        s0.z zVar;
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f2670o;
        if (i5 == 0) {
            e3.d.a0(obj);
            zVar = (s0.z) this.f2671p;
            this.f2671p = zVar;
            this.f2670o = 1;
            obj = m4.l.c(zVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2 && i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
                return o3.z.f13166a;
            }
            zVar = (s0.z) this.f2671p;
            e3.d.a0(obj);
        }
        C1473h c1473h = (C1473h) obj;
        if (m4.l.E(c1473h) && (c1473h.f14624b & 33) != 0) {
            int size = c1473h.f14623a.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (!((s0.q) r5.get(i6)).b()) {
                }
            }
            this.f2671p = null;
            this.f2670o = 2;
            if (m4.l.g(zVar, this.f2672q, this.f2673r, c1473h, this) == aVar) {
                return aVar;
            }
            return o3.z.f13166a;
        }
        if (!m4.l.E(c1473h)) {
            this.f2671p = null;
            this.f2670o = 3;
            if (m4.l.h(zVar, this.f2674s, c1473h, this) == aVar) {
                return aVar;
            }
        }
        return o3.z.f13166a;
    }
}
