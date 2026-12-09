package C;

import A2.C0032v;
import B2.C0049m;
import H0.C0205f;
import K.C0240f1;
import K.C0251j0;
import K.C0257l0;
import N.InterfaceC0341a0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.view.DragEvent;
import androidx.lifecycle.InterfaceC0524t;
import c0.C0560d;
import d.C0625C;
import e.C0650c;
import e.C0656i;
import e4.AbstractC0691c;
import f0.C0700d;
import g0.AbstractC0739p;
import g0.C0743u;
import i0.AbstractC0812e;
import i0.C0814g;
import i0.InterfaceC0811d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import o.C1171J;
import o.C1172K;
import o.C1178Q;
import o.C1201o;
import o.EnumC1162A;
import s.C1435l;
import s.EnumC1418c0;
import v.AbstractC1557c;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1618L;
import y0.AbstractC1753f;
import z0.C1842s;
import z0.ViewOnDragListenerC1829l0;

/* renamed from: C.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0076h extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f878o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f879p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f880q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f881r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0076h(E.v vVar, B3.c cVar, C3.w wVar) {
        super(1);
        this.f878o = 2;
        this.f880q = vVar;
        this.f879p = cVar;
        this.f881r = wVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        boolean booleanValue;
        switch (this.f878o) {
            case 0:
                N0.y yVar = (N0.y) obj;
                ((InterfaceC0341a0) this.f880q).setValue(yVar);
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f881r;
                boolean z4 = !C3.l.a((String) interfaceC0341a0.getValue(), yVar.f5906a.f2873a);
                C0205f c0205f = yVar.f5906a;
                interfaceC0341a0.setValue(c0205f.f2873a);
                if (z4) {
                    ((B3.c) this.f879p).invoke(c0205f.f2873a);
                }
                return o3.z.f13166a;
            case 1:
                InterfaceC0811d interfaceC0811d = (InterfaceC0811d) obj;
                C0081j0 c0081j0 = (C0081j0) this.f879p;
                R0 d5 = c0081j0.d();
                if (d5 != null) {
                    g0.r I = interfaceC0811d.H().I();
                    long j5 = ((H0.I) c0081j0.f938x.getValue()).f2848a;
                    long j6 = ((H0.I) c0081j0.f939y.getValue()).f2848a;
                    long j7 = c0081j0.f937w;
                    boolean b5 = H0.I.b(j5);
                    N0.s sVar = (N0.s) this.f881r;
                    H0.G g5 = d5.f800a;
                    x1.q qVar = c0081j0.f936v;
                    if (!b5) {
                        qVar.j(j7);
                        int b6 = sVar.b(H0.I.e(j5));
                        int b7 = sVar.b(H0.I.d(j5));
                        if (b6 != b7) {
                            I.b(g5.j(b6, b7), qVar);
                        }
                    } else if (H0.I.b(j6)) {
                        N0.y yVar2 = (N0.y) this.f880q;
                        if (!H0.I.b(yVar2.f5907b)) {
                            qVar.j(j7);
                            long j8 = yVar2.f5907b;
                            int b8 = sVar.b(H0.I.e(j8));
                            int b9 = sVar.b(H0.I.d(j8));
                            if (b8 != b9) {
                                I.b(g5.j(b8, b9), qVar);
                            }
                        }
                    } else {
                        long b10 = g5.f2836a.f2827b.b();
                        C0743u c0743u = new C0743u(b10);
                        if (b10 == 16) {
                            c0743u = null;
                        }
                        long j9 = c0743u != null ? c0743u.f9689a : C0743u.f9682b;
                        qVar.j(C0743u.c(C0743u.e(j9) * 0.2f, j9));
                        int b11 = sVar.b(H0.I.e(j6));
                        int b12 = sVar.b(H0.I.d(j6));
                        if (b11 != b12) {
                            I.b(g5.j(b11, b12), qVar);
                        }
                    }
                    long j10 = g5.f2838c;
                    float f5 = (int) (j10 >> 32);
                    H0.n nVar = g5.f2837b;
                    boolean z5 = f5 < nVar.f2899d || nVar.f2898c || ((float) ((int) (j10 & 4294967295L))) < nVar.f2900e;
                    H0.F f6 = g5.f2836a;
                    boolean z6 = z5 && !q0.c.q(f6.f2831f, 3);
                    if (z6) {
                        long j11 = g5.f2838c;
                        C0700d f7 = e3.f.f(0L, AbstractC0691c.i((int) (j11 >> 32), (int) (j11 & 4294967295L)));
                        I.n();
                        g0.r.v(I, f7);
                    }
                    H0.C c5 = f6.f2827b.f2850a;
                    S0.j jVar = c5.f2816m;
                    S0.m mVar = c5.f2804a;
                    if (jVar == null) {
                        jVar = S0.j.f7075b;
                    }
                    S0.j jVar2 = jVar;
                    g0.Q q5 = c5.f2817n;
                    if (q5 == null) {
                        q5 = g0.Q.f9627d;
                    }
                    g0.Q q6 = q5;
                    AbstractC0812e abstractC0812e = c5.f2819p;
                    if (abstractC0812e == null) {
                        abstractC0812e = C0814g.f9978a;
                    }
                    AbstractC0812e abstractC0812e2 = abstractC0812e;
                    try {
                        AbstractC0739p c6 = mVar.c();
                        S0.l lVar = S0.l.f7080a;
                        if (c6 != null) {
                            H0.n.h(g5.f2837b, I, c6, mVar != lVar ? mVar.a() : 1.0f, q6, jVar2, abstractC0812e2);
                        } else {
                            H0.n.g(g5.f2837b, I, mVar != lVar ? mVar.b() : C0743u.f9682b, q6, jVar2, abstractC0812e2);
                        }
                        if (z6) {
                            I.m();
                        }
                    } catch (Throwable th) {
                        if (z6) {
                            I.m();
                        }
                        throw th;
                    }
                }
                return o3.z.f13166a;
            case 2:
                N0.D d6 = (N0.D) ((C3.w) this.f881r).f1301n;
                N0.y n5 = ((E.v) this.f880q).n((List) obj);
                if (d6 != null) {
                    d6.a(null, n5);
                }
                ((B3.c) this.f879p).invoke(n5);
                return o3.z.f13166a;
            case 3:
                X.s sVar2 = (X.s) this.f879p;
                C0049m c0049m = (C0049m) this.f880q;
                sVar2.add(c0049m);
                return new C2.k((C2.r) this.f881r, c0049m, sVar2, 0);
            case 4:
                float floatValue = ((Number) obj).floatValue();
                C0240f1 c0240f1 = (C0240f1) this.f880q;
                AbstractC0419y.s((InterfaceC0417w) this.f879p, null, null, new C0257l0(c0240f1, floatValue, null), 3).B(new C0251j0(c0240f1, (B3.a) this.f881r, 1));
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                boolean x4 = ((InterfaceC1618L) this.f879p).x();
                L.v vVar = (L.v) this.f880q;
                float d7 = x4 ? vVar.f4840A.d().d(vVar.f4840A.f4832h.getValue()) : vVar.f4840A.g();
                EnumC1418c0 enumC1418c0 = vVar.f4842C;
                float f8 = enumC1418c0 == EnumC1418c0.f14419o ? d7 : 0.0f;
                if (enumC1418c0 != EnumC1418c0.f14418n) {
                    d7 = 0.0f;
                }
                AbstractC1623Q.d(abstractC1623Q, (AbstractC1624S) this.f881r, E3.a.g0(f8), E3.a.g0(d7));
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                W.g gVar = (W.g) this.f879p;
                LinkedHashMap linkedHashMap = gVar.f7540b;
                Object obj2 = this.f880q;
                if (!(!linkedHashMap.containsKey(obj2))) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                gVar.f7539a.remove(obj2);
                LinkedHashMap linkedHashMap2 = gVar.f7540b;
                W.f fVar = (W.f) this.f881r;
                linkedHashMap2.put(obj2, fVar);
                return new C2.k(fVar, gVar, obj2, 1);
            case 7:
                y0.o0 o0Var = (y0.o0) obj;
                C0560d c0560d = (C0560d) o0Var;
                if (((ViewOnDragListenerC1829l0) ((C1842s) AbstractC1753f.u((C0560d) this.f880q)).getDragAndDropManager()).f17574b.contains(c0560d)) {
                    DragEvent dragEvent = (DragEvent) ((C0032v) this.f881r).f311n;
                    if (android.support.v4.media.session.b.e(c0560d, e3.d.r(dragEvent.getX(), dragEvent.getY()))) {
                        ((C3.w) this.f879p).f1301n = o0Var;
                        return y0.n0.f17187p;
                    }
                }
                return y0.n0.f17185n;
            case 8:
                C0625C c0625c = (C0625C) this.f879p;
                InterfaceC0524t interfaceC0524t = (InterfaceC0524t) this.f880q;
                C0650c c0650c = (C0650c) this.f881r;
                c0625c.a(interfaceC0524t, c0650c);
                return new r(5, c0650c);
            case AbstractC1557c.f15654c /* 9 */:
                C0625C c0625c2 = (C0625C) this.f879p;
                InterfaceC0524t interfaceC0524t2 = (InterfaceC0524t) this.f880q;
                C0656i c0656i = (C0656i) this.f881r;
                c0625c2.a(interfaceC0524t2, c0656i);
                return new r(6, c0656i);
            case AbstractC1557c.f15656e /* 10 */:
                e0.s sVar3 = (e0.s) obj;
                if (C3.l.a(sVar3, (e0.s) this.f880q)) {
                    booleanValue = false;
                } else {
                    if (C3.l.a(sVar3, ((androidx.compose.ui.focus.b) this.f881r).f8451f)) {
                        throw new IllegalStateException("Focus search landed at the root.".toString());
                    }
                    booleanValue = ((Boolean) ((B3.c) this.f879p).invoke(sVar3)).booleanValue();
                }
                return Boolean.valueOf(booleanValue);
            case 11:
                return new C2.k((X.s) this.f879p, this.f880q, (C1201o) this.f881r);
            case 12:
                g0.O o5 = (g0.O) obj;
                N.U0 u02 = (N.U0) this.f879p;
                o5.b(u02 != null ? ((Number) u02.getValue()).floatValue() : 1.0f);
                N.U0 u03 = (N.U0) this.f880q;
                o5.i(u03 != null ? ((Number) u03.getValue()).floatValue() : 1.0f);
                o5.k(u03 != null ? ((Number) u03.getValue()).floatValue() : 1.0f);
                N.U0 u04 = (N.U0) this.f881r;
                o5.q(u04 != null ? ((g0.X) u04.getValue()).f9653a : g0.X.f9651b);
                return o3.z.f13166a;
            case 13:
                int ordinal = ((EnumC1162A) obj).ordinal();
                g0.X x5 = null;
                C1171J c1171j = (C1171J) this.f880q;
                C1172K c1172k = (C1172K) this.f881r;
                if (ordinal == 0) {
                    C1178Q c1178q = c1171j.f12840a.f12885d;
                    if (c1178q != null) {
                        x5 = new g0.X(c1178q.f12853b);
                    } else {
                        C1178Q c1178q2 = c1172k.f12843a.f12885d;
                        if (c1178q2 != null) {
                            x5 = new g0.X(c1178q2.f12853b);
                        }
                    }
                } else if (ordinal == 1) {
                    x5 = (g0.X) this.f879p;
                } else {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    C1178Q c1178q3 = c1172k.f12843a.f12885d;
                    if (c1178q3 != null) {
                        x5 = new g0.X(c1178q3.f12853b);
                    } else {
                        C1178Q c1178q4 = c1171j.f12840a.f12885d;
                        if (c1178q4 != null) {
                            x5 = new g0.X(c1178q4.f12853b);
                        }
                    }
                }
                return new g0.X(x5 != null ? x5.f9653a : g0.X.f9651b);
            case 14:
                float floatValue2 = ((Number) obj).floatValue();
                C1435l c1435l = (C1435l) this.f879p;
                float f9 = c1435l.f14488C ? 1.0f : -1.0f;
                s.F0 f02 = c1435l.f14487B;
                long d8 = f02.d(f02.g(f9 * floatValue2));
                s.F0 f03 = ((s.C0) this.f881r).f14232a;
                float f10 = f02.f(f02.d(s.F0.a(f03, f03.f14261h, d8, 1))) * f9;
                if (Math.abs(f10) < Math.abs(floatValue2)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + f10 + " < " + floatValue2 + ')');
                    cancellationException.initCause(null);
                    ((N3.Y) this.f880q).c(cancellationException);
                }
                return o3.z.f13166a;
            case 15:
                AbstractC1623Q abstractC1623Q2 = (AbstractC1623Q) obj;
                v.I i5 = (v.I) this.f879p;
                boolean z7 = i5.f15591C;
                AbstractC1624S abstractC1624S = (AbstractC1624S) this.f880q;
                InterfaceC1618L interfaceC1618L = (InterfaceC1618L) this.f881r;
                if (z7) {
                    AbstractC1623Q.f(abstractC1623Q2, abstractC1624S, interfaceC1618L.Q(i5.f15589A), interfaceC1618L.Q(i5.f15590B));
                } else {
                    AbstractC1623Q.d(abstractC1623Q2, abstractC1624S, interfaceC1618L.Q(i5.f15589A), interfaceC1618L.Q(i5.f15590B));
                }
                return o3.z.f13166a;
            case 16:
                AbstractC1623Q abstractC1623Q3 = (AbstractC1623Q) obj;
                v.J j12 = (v.J) this.f879p;
                long j13 = ((T0.h) j12.f15592A.invoke((InterfaceC1618L) this.f880q)).f7198a;
                if (j12.f15593B) {
                    AbstractC1623Q.g(abstractC1623Q3, (AbstractC1624S) this.f881r, (int) (j13 >> 32), (int) (j13 & 4294967295L));
                } else {
                    AbstractC1623Q.i(abstractC1623Q3, (AbstractC1624S) this.f881r, (int) (j13 >> 32), (int) (j13 & 4294967295L), null, 12);
                }
                return o3.z.f13166a;
            case 17:
                AbstractC1623Q abstractC1623Q4 = (AbstractC1623Q) obj;
                v.K k5 = (v.K) this.f879p;
                boolean z8 = k5.f15598E;
                AbstractC1624S abstractC1624S2 = (AbstractC1624S) this.f880q;
                InterfaceC1618L interfaceC1618L2 = (InterfaceC1618L) this.f881r;
                if (z8) {
                    AbstractC1623Q.f(abstractC1623Q4, abstractC1624S2, interfaceC1618L2.Q(k5.f15594A), interfaceC1618L2.Q(k5.f15595B));
                } else {
                    AbstractC1623Q.d(abstractC1623Q4, abstractC1624S2, interfaceC1618L2.Q(k5.f15594A), interfaceC1618L2.Q(k5.f15595B));
                }
                return o3.z.f13166a;
            case 18:
                v.M m2 = (v.M) this.f881r;
                v.L l5 = m2.f15603A;
                InterfaceC1618L interfaceC1618L3 = (InterfaceC1618L) this.f880q;
                AbstractC1623Q.d((AbstractC1623Q) obj, (AbstractC1624S) this.f879p, interfaceC1618L3.Q(l5.b(interfaceC1618L3.getLayoutDirection())), interfaceC1618L3.Q(m2.f15603A.d()));
                return o3.z.f13166a;
            default:
                AbstractC1623Q abstractC1623Q5 = (AbstractC1623Q) obj;
                List list = (List) this.f879p;
                int size = list.size();
                int i6 = 0;
                while (true) {
                    w.q qVar2 = (w.q) this.f881r;
                    if (i6 >= size) {
                        if (qVar2 != null) {
                            qVar2.b(abstractC1623Q5);
                        }
                        ((InterfaceC0341a0) this.f880q).getValue();
                        return o3.z.f13166a;
                    }
                    w.q qVar3 = (w.q) list.get(i6);
                    if (qVar3 != qVar2) {
                        qVar3.b(abstractC1623Q5);
                    }
                    i6++;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0076h(e0.s sVar, androidx.compose.ui.focus.b bVar, B3.c cVar) {
        super(1);
        this.f878o = 10;
        this.f880q = sVar;
        this.f881r = bVar;
        this.f879p = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0076h(Object obj, Object obj2, Object obj3, int i5) {
        super(1);
        this.f878o = i5;
        this.f879p = obj;
        this.f880q = obj2;
        this.f881r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0076h(ArrayList arrayList, w.q qVar, boolean z4, InterfaceC0341a0 interfaceC0341a0) {
        super(1);
        this.f878o = 19;
        this.f879p = arrayList;
        this.f881r = qVar;
        this.f880q = interfaceC0341a0;
    }
}
