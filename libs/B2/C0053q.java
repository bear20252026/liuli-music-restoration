package B2;

import p3.C1303k;

/* renamed from: B2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0053q extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3.s f622o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C3.s f623p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ M f624q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f625r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1303k f626s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0053q(C3.s sVar, C3.s sVar2, M m2, boolean z4, C1303k c1303k) {
        super(1);
        this.f622o = sVar;
        this.f623p = sVar2;
        this.f624q = m2;
        this.f625r = z4;
        this.f626s = c1303k;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        C0049m c0049m = (C0049m) obj;
        C3.l.f(c0049m, "entry");
        this.f622o.f1297n = true;
        this.f623p.f1297n = true;
        this.f624q.p(c0049m, this.f625r, this.f626s);
        return o3.z.f13166a;
    }
}
