package K;

import N.C0346d;
import N.C0349e0;
import N.C0351f0;
import N.C0357i0;
import N3.AbstractC0419y;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class D1 implements s.Y {

    /* renamed from: A, reason: collision with root package name */
    public final C0349e0 f3490A;

    /* renamed from: B, reason: collision with root package name */
    public final C1 f3491B;

    /* renamed from: C, reason: collision with root package name */
    public final q.q0 f3492C;

    /* renamed from: n, reason: collision with root package name */
    public final int f3493n;

    /* renamed from: o, reason: collision with root package name */
    public B3.a f3494o;

    /* renamed from: p, reason: collision with root package name */
    public final H3.a f3495p;

    /* renamed from: q, reason: collision with root package name */
    public final C0349e0 f3496q;

    /* renamed from: r, reason: collision with root package name */
    public B3.c f3497r;

    /* renamed from: s, reason: collision with root package name */
    public final float[] f3498s;

    /* renamed from: t, reason: collision with root package name */
    public final C0351f0 f3499t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f3500u;

    /* renamed from: v, reason: collision with root package name */
    public final C0349e0 f3501v;

    /* renamed from: w, reason: collision with root package name */
    public final C0349e0 f3502w;

    /* renamed from: x, reason: collision with root package name */
    public final C0357i0 f3503x;

    /* renamed from: y, reason: collision with root package name */
    public final A.b f3504y;

    /* renamed from: z, reason: collision with root package name */
    public final C0349e0 f3505z;

    public D1(float f5, int i5, B3.a aVar, H3.a aVar2) {
        float[] fArr;
        this.f3493n = i5;
        this.f3494o = aVar;
        this.f3495p = aVar2;
        this.f3496q = C0346d.N(f5);
        if (i5 == 0) {
            fArr = new float[0];
        } else {
            int i6 = i5 + 2;
            float[] fArr2 = new float[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                fArr2[i7] = i7 / (i5 + 1);
            }
            fArr = fArr2;
        }
        this.f3498s = fArr;
        this.f3499t = C0346d.O(0);
        this.f3501v = C0346d.N(0.0f);
        this.f3502w = C0346d.N(0.0f);
        this.f3503x = C0346d.Q(Boolean.FALSE, N.V.f5595s);
        this.f3504y = new A.b(15, this);
        H3.a aVar3 = this.f3495p;
        float f6 = aVar3.f3022a;
        float f7 = aVar3.f3023b - f6;
        this.f3505z = C0346d.N(E3.a.Z(0.0f, 0.0f, m4.d.p(f7 == 0.0f ? 0.0f : (f5 - f6) / f7, 0.0f, 1.0f)));
        this.f3490A = C0346d.N(0.0f);
        this.f3491B = new C1(0, this);
        this.f3492C = new q.q0();
    }

    @Override // s.Y
    public final Object a(s.U u4, InterfaceC1488d interfaceC1488d) {
        Object f5 = AbstractC0419y.f(new B1(this, u4, null), interfaceC1488d);
        return f5 == t3.a.f14864n ? f5 : o3.z.f13166a;
    }

    public final void b(float f5) {
        float j5 = this.f3499t.j();
        C0349e0 c0349e0 = this.f3502w;
        float f6 = 2;
        float max = Math.max(j5 - (c0349e0.j() / f6), 0.0f);
        float min = Math.min(c0349e0.j() / f6, max);
        C0349e0 c0349e02 = this.f3505z;
        float j6 = c0349e02.j() + f5;
        C0349e0 c0349e03 = this.f3490A;
        c0349e02.k(c0349e03.j() + j6);
        c0349e03.k(0.0f);
        float e5 = A1.e(c0349e02.j(), min, max, this.f3498s);
        H3.a aVar = this.f3495p;
        float f7 = max - min;
        float Z4 = E3.a.Z(aVar.f3022a, aVar.f3023b, m4.d.p(f7 == 0.0f ? 0.0f : (e5 - min) / f7, 0.0f, 1.0f));
        if (Z4 == this.f3496q.j()) {
            return;
        }
        B3.c cVar = this.f3497r;
        if (cVar != null) {
            cVar.invoke(Float.valueOf(Z4));
        } else {
            d(Z4);
        }
    }

    public final float c() {
        H3.a aVar = this.f3495p;
        float f5 = aVar.f3022a;
        float j5 = this.f3496q.j();
        float f6 = aVar.f3022a;
        float f7 = aVar.f3023b;
        float p4 = m4.d.p(j5, f6, f7);
        float f8 = f7 - f5;
        return m4.d.p(f8 == 0.0f ? 0.0f : (p4 - f5) / f8, 0.0f, 1.0f);
    }

    public final void d(float f5) {
        H3.a aVar = this.f3495p;
        float f6 = aVar.f3022a;
        float f7 = aVar.f3023b;
        this.f3496q.k(A1.e(m4.d.p(f5, f6, f7), aVar.f3022a, f7, this.f3498s));
    }
}
