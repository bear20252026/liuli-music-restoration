package L;

import N.C0357i0;

/* renamed from: L.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0331l extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4800o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ t f4801p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0331l(t tVar, int i5) {
        super(0);
        this.f4800o = i5;
        this.f4801p = tVar;
    }

    @Override // B3.a
    public final Object a() {
        Object b5;
        switch (this.f4800o) {
            case 0:
                return this.f4801p.d();
            case 1:
                t tVar = this.f4801p;
                return new o3.j(tVar.d(), tVar.f4832h.getValue());
            case 2:
                t tVar2 = this.f4801p;
                Object value = tVar2.f4836l.getValue();
                if (value != null) {
                    return value;
                }
                float j5 = tVar2.f4834j.j();
                boolean isNaN = Float.isNaN(j5);
                C0357i0 c0357i0 = tVar2.f4831g;
                if (isNaN) {
                    return c0357i0.getValue();
                }
                Object value2 = c0357i0.getValue();
                B d5 = tVar2.d();
                float d6 = d5.d(value2);
                if (d6 != j5 && !Float.isNaN(d6) && (d6 >= j5 ? (b5 = d5.b(j5, false)) != null : (b5 = d5.b(j5, true)) != null)) {
                    value2 = b5;
                }
                return value2;
            case 3:
                t tVar3 = this.f4801p;
                float d7 = tVar3.d().d(tVar3.f4831g.getValue());
                float d8 = tVar3.d().d(tVar3.f4833i.getValue()) - d7;
                float abs = Math.abs(d8);
                float f5 = 1.0f;
                if (!Float.isNaN(abs) && abs > 1.0E-6f) {
                    float g5 = (tVar3.g() - d7) / d8;
                    if (g5 < 1.0E-6f) {
                        f5 = 0.0f;
                    } else if (g5 <= 0.999999f) {
                        f5 = g5;
                    }
                }
                return Float.valueOf(f5);
            default:
                t tVar4 = this.f4801p;
                Object value3 = tVar4.f4836l.getValue();
                if (value3 != null) {
                    return value3;
                }
                float j6 = tVar4.f4834j.j();
                boolean isNaN2 = Float.isNaN(j6);
                C0357i0 c0357i02 = tVar4.f4831g;
                return !isNaN2 ? tVar4.c(j6, 0.0f, c0357i02.getValue()) : c0357i02.getValue();
        }
    }
}
