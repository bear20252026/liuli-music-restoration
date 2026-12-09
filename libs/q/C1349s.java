package q;

import f0.AbstractC0697a;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.AbstractC0739p;
import h1.C0792h;
import i0.C0809b;
import i0.C0815h;
import i0.InterfaceC0811d;

/* renamed from: q.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1349s extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f13883o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC0739p f13884p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f13885q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f13886r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f13887s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f13888t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ long f13889u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C0815h f13890v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1349s(boolean z4, AbstractC0739p abstractC0739p, long j5, float f5, float f6, long j6, long j7, C0815h c0815h) {
        super(1);
        this.f13883o = z4;
        this.f13884p = abstractC0739p;
        this.f13885q = j5;
        this.f13886r = f5;
        this.f13887s = f6;
        this.f13888t = j6;
        this.f13889u = j7;
        this.f13890v = c0815h;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        y0.F f5 = (y0.F) obj;
        f5.b();
        if (this.f13883o) {
            InterfaceC0811d.E(f5, this.f13884p, 0L, 0L, this.f13885q, null, 246);
        } else {
            long j5 = this.f13885q;
            float b5 = AbstractC0697a.b(j5);
            float f6 = this.f13886r;
            if (b5 < f6) {
                float f7 = this.f13887s;
                C0809b c0809b = f5.f16988n;
                float d5 = C0702f.d(c0809b.d());
                float f8 = this.f13887s;
                float f9 = d5 - f8;
                float b6 = C0702f.b(c0809b.d()) - f8;
                AbstractC0739p abstractC0739p = this.f13884p;
                long j6 = this.f13885q;
                B2.C c5 = c0809b.f9974o;
                long P4 = c5.P();
                c5.I().n();
                try {
                    ((B2.C) ((C0792h) c5.f450o).f9926o).I().i(f7, f7, f9, b6, 0);
                    InterfaceC0811d.E(f5, abstractC0739p, 0L, 0L, j6, null, 246);
                } finally {
                    AbstractC0703a.o(c5, P4);
                }
            } else {
                InterfaceC0811d.E(f5, this.f13884p, this.f13888t, this.f13889u, e3.d.W(f6, j5), this.f13890v, 208);
            }
        }
        return o3.z.f13166a;
    }
}
