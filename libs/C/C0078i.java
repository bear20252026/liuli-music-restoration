package C;

import G.C0188q;
import N.C0346d;
import N.C0372q;
import g0.AbstractC0739p;

/* renamed from: C.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0078i extends C3.m implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ B3.c f889A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ u.l f890B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ AbstractC0739p f891C;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ B3.f f892D;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ int f893E;

    /* renamed from: F, reason: collision with root package name */
    public final /* synthetic */ int f894F;

    /* renamed from: G, reason: collision with root package name */
    public final /* synthetic */ int f895G;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f896o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.c f897p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f898q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f899r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f900s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ H0.J f901t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0079i0 f902u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C0077h0 f903v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f904w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f905x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f906y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ C0188q f907z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0078i(String str, B3.c cVar, Z.o oVar, boolean z4, boolean z5, H0.J j5, C0079i0 c0079i0, C0077h0 c0077h0, boolean z6, int i5, int i6, C0188q c0188q, B3.c cVar2, u.l lVar, AbstractC0739p abstractC0739p, B3.f fVar, int i7, int i8, int i9) {
        super(2);
        this.f896o = str;
        this.f897p = cVar;
        this.f898q = oVar;
        this.f899r = z4;
        this.f900s = z5;
        this.f901t = j5;
        this.f902u = c0079i0;
        this.f903v = c0077h0;
        this.f904w = z6;
        this.f905x = i5;
        this.f906y = i6;
        this.f907z = c0188q;
        this.f889A = cVar2;
        this.f890B = lVar;
        this.f891C = abstractC0739p;
        this.f892D = fVar;
        this.f893E = i7;
        this.f894F = i8;
        this.f895G = i9;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f893E | 1);
        int c03 = C0346d.c0(this.f894F);
        AbstractC0739p abstractC0739p = this.f891C;
        B3.f fVar = this.f892D;
        AbstractC0080j.a(this.f896o, this.f897p, this.f898q, this.f899r, this.f900s, this.f901t, this.f902u, this.f903v, this.f904w, this.f905x, this.f906y, this.f907z, this.f889A, this.f890B, abstractC0739p, fVar, (C0372q) obj, c02, c03, this.f895G);
        return o3.z.f13166a;
    }
}
