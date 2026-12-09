package L;

import C.AbstractC0070e;
import G.InterfaceC0184m;
import N.C0346d;
import N.C0372q;

/* loaded from: classes.dex */
public final class D extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4703o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f4704p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4705q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f4706r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4707s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(long j5, H0.J j6, B3.e eVar, int i5, int i6) {
        super(2);
        this.f4703o = i6;
        this.f4704p = j5;
        this.f4705q = j6;
        this.f4706r = eVar;
        this.f4707s = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4703o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f4707s | 1);
                H0.J j5 = (H0.J) this.f4705q;
                B3.e eVar = (B3.e) this.f4706r;
                u.a(this.f4704p, j5, eVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f4707s | 1);
                H0.J j6 = (H0.J) this.f4705q;
                B3.e eVar2 = (B3.e) this.f4706r;
                N.b(this.f4704p, j6, eVar2, (C0372q) obj, c03);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f4707s | 1);
                long j7 = this.f4704p;
                AbstractC0070e.a((InterfaceC0184m) this.f4705q, (Z.o) this.f4706r, j7, (C0372q) obj, c04);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(InterfaceC0184m interfaceC0184m, Z.o oVar, long j5, int i5) {
        super(2);
        this.f4703o = 2;
        this.f4705q = interfaceC0184m;
        this.f4706r = oVar;
        this.f4704p = j5;
        this.f4707s = i5;
    }
}
