package W0;

import o3.z;

/* loaded from: classes.dex */
public final class t extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3.v f7604o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u f7605p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ T0.i f7606q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f7607r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f7608s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(C3.v vVar, u uVar, T0.i iVar, long j5, long j6) {
        super(0);
        this.f7604o = vVar;
        this.f7605p = uVar;
        this.f7606q = iVar;
        this.f7607r = j5;
        this.f7608s = j6;
    }

    @Override // B3.a
    public final Object a() {
        u uVar = this.f7605p;
        x positionProvider = uVar.getPositionProvider();
        T0.k parentLayoutDirection = uVar.getParentLayoutDirection();
        this.f7604o.f1300n = positionProvider.a(this.f7606q, this.f7607r, parentLayoutDirection, this.f7608s);
        return z.f13166a;
    }
}
