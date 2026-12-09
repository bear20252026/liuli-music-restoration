package t;

import B2.C;
import C3.t;
import N3.InterfaceC0417w;
import java.util.List;
import o3.z;
import p.AbstractC1244d;
import p.B0;
import p.C0;
import p.C1262m;
import p.C1263n;
import p.C1272x;
import p3.AbstractC1291E;
import s.A0;
import s.EnumC1418c0;
import s.InterfaceC1426g0;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import y.C1745j;
import y.D;
import y.x;

/* loaded from: classes.dex */
public final class d extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public t f14754n;

    /* renamed from: o, reason: collision with root package name */
    public int f14755o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ g f14756p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f14757q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.c f14758r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1426g0 f14759s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, float f5, B3.c cVar, A0 a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f14756p = gVar;
        this.f14757q = f5;
        this.f14758r = cVar;
        this.f14759s = a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new d(this.f14756p, this.f14757q, this.f14758r, (A0) this.f14759s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [C3.t, java.lang.Object] */
    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar;
        float f5;
        Object b5;
        t3.a aVar2;
        t tVar;
        float f6;
        float f7;
        d dVar = this;
        t3.a aVar3 = t3.a.f14864n;
        int i5 = dVar.f14755o;
        InterfaceC1426g0 interfaceC1426g0 = dVar.f14759s;
        B3.c cVar = dVar.f14758r;
        g gVar = dVar.f14756p;
        if (i5 == 0) {
            e3.d.a0(obj);
            C1272x c1272x = gVar.f14767b;
            B0 b02 = C0.f13182a;
            D2.a aVar4 = new D2.a(c1272x.f13553a);
            C1263n c1263n = new C1263n(0.0f);
            float f8 = dVar.f14757q;
            float f9 = ((C1263n) aVar4.y(c1263n, new C1263n(f8))).f13438a;
            C c5 = gVar.f14766a;
            D d5 = (D) c5.f450o;
            int m2 = ((x) d5.f16807o.getValue()).f16924c + d5.m();
            if (m2 == 0) {
                aVar = aVar3;
                f5 = 0.0f;
            } else {
                int i6 = f8 < 0.0f ? d5.f16796d + 1 : d5.f16796d;
                int q5 = m4.d.q(((int) (f9 / m2)) + i6, 0, d5.l());
                d5.m();
                int i7 = ((x) d5.f16807o.getValue()).f16924c;
                long j5 = i6;
                aVar = aVar3;
                long j6 = ((y.z) c5.f452q).f16942a;
                int l5 = (int) m4.d.l(j5 - j6);
                long j7 = j5 + j6;
                if (j7 > 2147483647L) {
                    j7 = 2147483647L;
                }
                int abs = Math.abs((m4.d.q(m4.d.q(q5, l5, (int) j7), 0, d5.l()) - i6) * m2) - m2;
                if (abs < 0) {
                    abs = 0;
                }
                f5 = abs == 0 ? abs : Math.signum(f8) * abs;
            }
            if (!(!Float.isNaN(f5))) {
                throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.".toString());
            }
            ?? obj2 = new Object();
            float signum = Math.signum(f8) * Math.abs(f5);
            obj2.f1298n = signum;
            cVar.invoke(new Float(signum));
            float f10 = obj2.f1298n;
            c cVar2 = new c(obj2, cVar, 1);
            dVar = this;
            dVar.f14754n = obj2;
            dVar.f14755o = 1;
            b5 = g.b(dVar.f14756p, (A0) interfaceC1426g0, f10, dVar.f14757q, cVar2, this);
            aVar2 = aVar;
            tVar = obj2;
            if (b5 == aVar2) {
                return aVar2;
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e3.d.a0(obj);
                return obj;
            }
            t tVar2 = dVar.f14754n;
            e3.d.a0(obj);
            tVar = tVar2;
            aVar2 = aVar3;
            b5 = obj;
        }
        C1262m c1262m = (C1262m) b5;
        C c6 = gVar.f14766a;
        float floatValue = ((Number) c1262m.a()).floatValue();
        D d6 = (D) c6.f450o;
        l lVar = d6.k().f16936o;
        List list = d6.k().f16922a;
        int size = list.size();
        int i8 = 0;
        float f11 = Float.NEGATIVE_INFINITY;
        float f12 = Float.POSITIVE_INFINITY;
        while (i8 < size) {
            C1745j c1745j = (C1745j) list.get(i8);
            x k5 = d6.k();
            List list2 = list;
            EnumC1418c0 enumC1418c0 = k5.f16926e;
            int i9 = size;
            EnumC1418c0 enumC1418c02 = EnumC1418c0.f14418n;
            k5.a();
            int i10 = d6.k().f16927f;
            int i11 = d6.k().f16925d;
            int i12 = d6.k().f16923b;
            int i13 = c1745j.f16886m;
            d6.l();
            lVar.getClass();
            float f13 = i13 - 0;
            if (f13 <= 0.0f && f13 > f11) {
                f11 = f13;
            }
            if (f13 >= 0.0f && f13 < f12) {
                f12 = f13;
            }
            i8++;
            list = list2;
            size = i9;
        }
        if (f11 == Float.NEGATIVE_INFINITY) {
            f11 = f12;
        }
        if (f12 == Float.POSITIVE_INFINITY) {
            f12 = f11;
        }
        boolean z4 = !(AbstractC1291E.o(d6) == 0.0f);
        if (!d6.c()) {
            if (z4 && AbstractC1291E.s(d6)) {
                f11 = 0.0f;
            }
            f12 = 0.0f;
        }
        if (d6.a()) {
            f6 = f11;
            f7 = f12;
        } else if (!z4 || AbstractC1291E.s(d6)) {
            f7 = f12;
            f6 = 0.0f;
        } else {
            f6 = 0.0f;
            f7 = 0.0f;
        }
        float floatValue2 = ((Number) ((B3.f) c6.f451p).c(Float.valueOf(floatValue), Float.valueOf(f6), Float.valueOf(f7))).floatValue();
        if (floatValue2 != f6 && floatValue2 != f7 && floatValue2 != 0.0f) {
            throw new IllegalStateException(("Final Snapping Offset Should Be one of " + f6 + ", " + f7 + " or 0.0").toString());
        }
        float f14 = (floatValue2 == Float.POSITIVE_INFINITY || floatValue2 == Float.NEGATIVE_INFINITY) ? 0.0f : floatValue2;
        if (!(!Float.isNaN(f14))) {
            throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.".toString());
        }
        tVar.f1298n = f14;
        C1262m l6 = AbstractC1244d.l(c1262m, 0.0f, 0.0f, 30);
        c cVar3 = new c(tVar, cVar, 0);
        dVar.f14754n = null;
        dVar.f14755o = 2;
        Object b6 = k.b((A0) interfaceC1426g0, f14, f14, l6, gVar.f14768c, cVar3, this);
        return b6 == aVar2 ? aVar2 : b6;
    }
}
