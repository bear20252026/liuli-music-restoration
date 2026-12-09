package s4;

import C.G0;
import C3.l;
import C3.m;
import C3.w;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import Z.o;
import f1.AbstractC0703a;
import java.io.IOException;
import o3.z;
import p.B0;
import p.C0;
import p.InterfaceC1233B;
import p.t0;
import p.v0;
import p.z0;
import r4.B;
import r4.InterfaceC1394j;
import v.AbstractC1569o;
import w0.InterfaceC1616J;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class h extends m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14731o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f14732p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f14733q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f14734r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f14735s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(w wVar, B b5, w wVar2, w wVar3) {
        super(2);
        this.f14733q = wVar;
        this.f14732p = b5;
        this.f14734r = wVar2;
        this.f14735s = wVar3;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f14731o) {
            case 0:
                int intValue = ((Number) obj).intValue();
                long longValue = ((Number) obj2).longValue();
                if (intValue == 1) {
                    w wVar = (w) this.f14733q;
                    if (wVar.f1301n != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (longValue != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    InterfaceC1394j interfaceC1394j = (InterfaceC1394j) this.f14732p;
                    wVar.f1301n = Long.valueOf(interfaceC1394j.D());
                    ((w) this.f14734r).f1301n = Long.valueOf(interfaceC1394j.D());
                    ((w) this.f14735s).f1301n = Long.valueOf(interfaceC1394j.D());
                }
                return z.f13166a;
            case 1:
                int intValue2 = ((Number) obj).intValue();
                long longValue2 = ((Number) obj2).longValue();
                if (intValue2 == 21589) {
                    if (longValue2 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    InterfaceC1394j interfaceC1394j2 = (InterfaceC1394j) this.f14732p;
                    byte readByte = interfaceC1394j2.readByte();
                    boolean z4 = (readByte & 1) == 1;
                    boolean z5 = (readByte & 2) == 2;
                    boolean z6 = (readByte & 4) == 4;
                    long j5 = z4 ? 5L : 1L;
                    if (z5) {
                        j5 += 4;
                    }
                    if (z6) {
                        j5 += 4;
                    }
                    if (longValue2 < j5) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z4) {
                        ((w) this.f14733q).f1301n = Integer.valueOf(interfaceC1394j2.t());
                    }
                    if (z5) {
                        ((w) this.f14734r).f1301n = Integer.valueOf(interfaceC1394j2.t());
                    }
                    if (z6) {
                        ((w) this.f14735s).f1301n = Integer.valueOf(interfaceC1394j2.t());
                    }
                }
                return z.f13166a;
            default:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    B0 b02 = C0.f13182a;
                    v0 v0Var = (v0) this.f14733q;
                    Object a5 = v0Var.f13531a.a();
                    c0372q.X(-438678252);
                    Object obj3 = this.f14735s;
                    float f5 = l.a(a5, obj3) ? 1.0f : 0.0f;
                    c0372q.q(false);
                    Float valueOf = Float.valueOf(f5);
                    Object value = v0Var.f13534d.getValue();
                    c0372q.X(-438678252);
                    float f6 = l.a(value, obj3) ? 1.0f : 0.0f;
                    c0372q.q(false);
                    Float valueOf2 = Float.valueOf(f6);
                    v0Var.f();
                    c0372q.X(438406499);
                    c0372q.q(false);
                    t0 b5 = z0.b(v0Var, valueOf, valueOf2, (InterfaceC1233B) this.f14734r, b02, c0372q, 0);
                    Z.l lVar = Z.l.f7932b;
                    boolean g5 = c0372q.g(b5);
                    Object N4 = c0372q.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new G0(b5, 4);
                        c0372q.h0(N4);
                    }
                    o a6 = androidx.compose.ui.graphics.a.a(lVar, (B3.c) N4);
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, false);
                    int i5 = c0372q.f5679P;
                    InterfaceC0365m0 n5 = c0372q.n();
                    o d5 = Z.a.d(c0372q, a6);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q.b0();
                    if (c0372q.f5678O) {
                        c0372q.m(c1761n);
                    } else {
                        c0372q.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q, e5);
                    C0346d.Y(C1756i.f17173d, c0372q, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q.f5678O || !l.a(c0372q.N(), Integer.valueOf(i5))) {
                        AbstractC0703a.l(i5, c0372q, i5, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q, d5);
                    ((B3.f) this.f14732p).c(obj3, c0372q, 0);
                    c0372q.q(true);
                }
                return z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(v0 v0Var, InterfaceC1233B interfaceC1233B, Object obj, V.a aVar) {
        super(2);
        this.f14733q = v0Var;
        this.f14734r = interfaceC1233B;
        this.f14735s = obj;
        this.f14732p = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(B b5, w wVar, w wVar2, w wVar3) {
        super(2);
        this.f14732p = b5;
        this.f14733q = wVar;
        this.f14734r = wVar2;
        this.f14735s = wVar3;
    }
}
