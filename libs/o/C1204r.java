package o;

import p.v0;

/* renamed from: o.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1204r extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12955o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f12956p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1204r(v0 v0Var, int i5) {
        super(0);
        this.f12955o = i5;
        this.f12956p = v0Var;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12955o) {
            case 0:
                v0 v0Var = this.f12956p;
                Object a5 = v0Var.f13531a.a();
                EnumC1162A enumC1162A = EnumC1162A.f12803p;
                return Boolean.valueOf(a5 == enumC1162A && v0Var.f13534d.getValue() == enumC1162A);
            default:
                return Long.valueOf(this.f12956p.b());
        }
    }
}
