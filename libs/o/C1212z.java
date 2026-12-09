package o;

import p.v0;
import p.y0;

/* renamed from: o.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1212z extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12985o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f12986p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1212z(v0 v0Var, int i5) {
        super(1);
        this.f12985o = i5;
        this.f12986p = v0Var;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f12985o) {
            case 0:
                return Boolean.valueOf(!C3.l.a(obj, this.f12986p.f13534d.getValue()));
            case 1:
                return new y0(this.f12986p, 0);
            default:
                return new y0(this.f12986p, 1);
        }
    }
}
