package o;

import g0.AbstractC0739p;
import i0.AbstractC0812e;
import i0.InterfaceC0811d;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* renamed from: o.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1167F extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12819o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f12820p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f12821q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f12822r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f12823s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1167F(Object obj, long j5, long j6, Object obj2, int i5) {
        super(1);
        this.f12819o = i5;
        this.f12822r = obj;
        this.f12820p = j5;
        this.f12821q = j6;
        this.f12823s = obj2;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f12819o) {
            case 0:
                AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
                long j5 = this.f12820p;
                long j6 = this.f12821q;
                abstractC1623Q.getClass();
                long a5 = m4.l.a(((int) (j5 >> 32)) + ((int) (j6 >> 32)), ((int) (j5 & 4294967295L)) + ((int) (j6 & 4294967295L)));
                AbstractC1624S abstractC1624S = (AbstractC1624S) this.f12822r;
                AbstractC1623Q.a(abstractC1623Q, abstractC1624S);
                abstractC1624S.k0(T0.h.c(a5, abstractC1624S.f16038r), 0.0f, (B3.c) this.f12823s);
                return o3.z.f13166a;
            default:
                y0.F f5 = (y0.F) obj;
                f5.b();
                InterfaceC0811d.t0(f5, (AbstractC0739p) this.f12822r, this.f12820p, this.f12821q, 0.0f, (AbstractC0812e) this.f12823s, 0, 104);
                return o3.z.f13166a;
        }
    }
}
