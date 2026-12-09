package x;

import p.C1258k;
import p.C1262m;
import s.InterfaceC1426g0;

/* renamed from: x.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1708i extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1711l f16596o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f16597p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f16598q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C3.t f16599r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1426g0 f16600s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C3.s f16601t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f16602u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f16603v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ C3.u f16604w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f16605x = 100;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f16606y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ C3.w f16607z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1708i(InterfaceC1711l interfaceC1711l, int i5, float f5, C3.t tVar, InterfaceC1426g0 interfaceC1426g0, C3.s sVar, boolean z4, float f6, C3.u uVar, int i6, C3.w wVar) {
        super(1);
        this.f16596o = interfaceC1711l;
        this.f16597p = i5;
        this.f16598q = f5;
        this.f16599r = tVar;
        this.f16600s = interfaceC1426g0;
        this.f16601t = sVar;
        this.f16602u = z4;
        this.f16603v = f6;
        this.f16604w = uVar;
        this.f16606y = i6;
        this.f16607z = wVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        C1258k c1258k = (C1258k) obj;
        InterfaceC1711l interfaceC1711l = this.f16596o;
        int i5 = this.f16597p;
        boolean a5 = AbstractC1710k.a(interfaceC1711l, i5);
        C3.s sVar = this.f16601t;
        int i6 = this.f16606y;
        boolean z4 = this.f16602u;
        if (!a5) {
            float f5 = this.f16598q;
            float n5 = f5 > 0.0f ? m4.d.n(((Number) c1258k.f13413e.getValue()).floatValue(), f5) : m4.d.k(((Number) c1258k.f13413e.getValue()).floatValue(), f5);
            C3.t tVar = this.f16599r;
            float f6 = n5 - tVar.f1298n;
            float a6 = this.f16600s.a(f6);
            if (!AbstractC1710k.a(interfaceC1711l, i5) && !C1709j.j(z4, interfaceC1711l, i5, i6)) {
                if (f6 != a6) {
                    c1258k.a();
                    sVar.f1297n = false;
                    return o3.z.f13166a;
                }
                tVar.f1298n += f6;
                float f7 = this.f16603v;
                if (z4) {
                    if (((Number) c1258k.f13413e.getValue()).floatValue() > f7) {
                        c1258k.a();
                    }
                } else if (((Number) c1258k.f13413e.getValue()).floatValue() < (-f7)) {
                    c1258k.a();
                }
                int i7 = this.f16605x;
                C3.u uVar = this.f16604w;
                if (z4) {
                    if (uVar.f1299n >= 2 && i5 - interfaceC1711l.i() > i7) {
                        interfaceC1711l.d(i5 - i7, 0);
                    }
                } else if (uVar.f1299n >= 2 && interfaceC1711l.m() - i5 > i7) {
                    interfaceC1711l.d(i7 + i5, 0);
                }
            }
        }
        if (C1709j.j(z4, interfaceC1711l, i5, i6)) {
            interfaceC1711l.d(i5, i6);
            sVar.f1297n = false;
            c1258k.a();
        } else if (AbstractC1710k.a(interfaceC1711l, i5)) {
            throw new C1707h(E3.a.g0(interfaceC1711l.k(i5)), (C1262m) this.f16607z.f1301n);
        }
        return o3.z.f13166a;
    }
}
