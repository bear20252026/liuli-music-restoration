package o;

import p.InterfaceC1233B;
import p.r0;

/* renamed from: o.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1169H extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12827o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1170I f12828p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1169H(C1170I c1170i, int i5) {
        super(1);
        this.f12827o = i5;
        this.f12828p = c1170i;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        InterfaceC1233B interfaceC1233B;
        InterfaceC1233B interfaceC1233B2;
        switch (this.f12827o) {
            case 0:
                r0 r0Var = (r0) obj;
                EnumC1162A enumC1162A = EnumC1162A.f12801n;
                EnumC1162A enumC1162A2 = EnumC1162A.f12802o;
                boolean b5 = r0Var.b(enumC1162A, enumC1162A2);
                Object obj2 = null;
                C1170I c1170i = this.f12828p;
                if (b5) {
                    C1209w c1209w = c1170i.f12833E.f12840a.f12884c;
                    if (c1209w != null) {
                        obj2 = c1209w.f12972c;
                    }
                } else if (r0Var.b(enumC1162A2, EnumC1162A.f12803p)) {
                    C1209w c1209w2 = c1170i.f12834F.f12843a.f12884c;
                    if (c1209w2 != null) {
                        obj2 = c1209w2.f12972c;
                    }
                } else {
                    obj2 = AbstractC1166E.f12818d;
                }
                return obj2 == null ? AbstractC1166E.f12818d : obj2;
            default:
                r0 r0Var2 = (r0) obj;
                EnumC1162A enumC1162A3 = EnumC1162A.f12801n;
                EnumC1162A enumC1162A4 = EnumC1162A.f12802o;
                boolean b6 = r0Var2.b(enumC1162A3, enumC1162A4);
                C1170I c1170i2 = this.f12828p;
                if (b6) {
                    C1185Y c1185y = c1170i2.f12833E.f12840a.f12883b;
                    return (c1185y == null || (interfaceC1233B2 = c1185y.f12878b) == null) ? AbstractC1166E.f12817c : interfaceC1233B2;
                }
                if (!r0Var2.b(enumC1162A4, EnumC1162A.f12803p)) {
                    return AbstractC1166E.f12817c;
                }
                C1185Y c1185y2 = c1170i2.f12834F.f12843a.f12883b;
                return (c1185y2 == null || (interfaceC1233B = c1185y2.f12878b) == null) ? AbstractC1166E.f12817c : interfaceC1233B;
        }
    }
}
