package K;

import N.C0346d;
import N.C0372q;

/* renamed from: K.n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0264n1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0267o1 f4066o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D1 f4067p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f4068q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f4069r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C0246h1 f4070s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.e f4071t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.f f4072u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f4073v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f4074w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f4075x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0264n1(C0267o1 c0267o1, D1 d12, Z.o oVar, boolean z4, C0246h1 c0246h1, B3.e eVar, B3.f fVar, float f5, float f6, int i5) {
        super(2);
        this.f4066o = c0267o1;
        this.f4067p = d12;
        this.f4068q = oVar;
        this.f4069r = z4;
        this.f4070s = c0246h1;
        this.f4071t = eVar;
        this.f4072u = fVar;
        this.f4073v = f5;
        this.f4074w = f6;
        this.f4075x = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f4075x | 1);
        B3.e eVar = this.f4071t;
        B3.f fVar = this.f4072u;
        this.f4066o.b(this.f4067p, this.f4068q, this.f4069r, this.f4070s, eVar, fVar, this.f4073v, this.f4074w, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
