package o;

import p.InterfaceC1233B;
import p.r0;

/* renamed from: o.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1164C extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12811o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1171J f12812p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1172K f12813q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1164C(C1171J c1171j, C1172K c1172k, int i5) {
        super(1);
        this.f12811o = i5;
        this.f12812p = c1171j;
        this.f12813q = c1172k;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        InterfaceC1233B interfaceC1233B;
        InterfaceC1233B interfaceC1233B2;
        InterfaceC1233B interfaceC1233B3;
        InterfaceC1233B interfaceC1233B4;
        switch (this.f12811o) {
            case 0:
                r0 r0Var = (r0) obj;
                EnumC1162A enumC1162A = EnumC1162A.f12801n;
                EnumC1162A enumC1162A2 = EnumC1162A.f12802o;
                if (r0Var.b(enumC1162A, enumC1162A2)) {
                    C1173L c1173l = this.f12812p.f12840a.f12882a;
                    return (c1173l == null || (interfaceC1233B2 = c1173l.f12845b) == null) ? AbstractC1166E.f12816b : interfaceC1233B2;
                }
                if (!r0Var.b(enumC1162A2, EnumC1162A.f12803p)) {
                    return AbstractC1166E.f12816b;
                }
                C1173L c1173l2 = this.f12813q.f12843a.f12882a;
                return (c1173l2 == null || (interfaceC1233B = c1173l2.f12845b) == null) ? AbstractC1166E.f12816b : interfaceC1233B;
            case 1:
                int ordinal = ((EnumC1162A) obj).ordinal();
                float f5 = 1.0f;
                if (ordinal == 0) {
                    C1173L c1173l3 = this.f12812p.f12840a.f12882a;
                    if (c1173l3 != null) {
                        f5 = c1173l3.f12844a;
                    }
                } else if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    C1173L c1173l4 = this.f12813q.f12843a.f12882a;
                    if (c1173l4 != null) {
                        f5 = c1173l4.f12844a;
                    }
                }
                return Float.valueOf(f5);
            case 2:
                r0 r0Var2 = (r0) obj;
                EnumC1162A enumC1162A3 = EnumC1162A.f12801n;
                EnumC1162A enumC1162A4 = EnumC1162A.f12802o;
                if (r0Var2.b(enumC1162A3, enumC1162A4)) {
                    C1178Q c1178q = this.f12812p.f12840a.f12885d;
                    return (c1178q == null || (interfaceC1233B4 = c1178q.f12854c) == null) ? AbstractC1166E.f12816b : interfaceC1233B4;
                }
                if (!r0Var2.b(enumC1162A4, EnumC1162A.f12803p)) {
                    return AbstractC1166E.f12816b;
                }
                C1178Q c1178q2 = this.f12813q.f12843a.f12885d;
                return (c1178q2 == null || (interfaceC1233B3 = c1178q2.f12854c) == null) ? AbstractC1166E.f12816b : interfaceC1233B3;
            default:
                int ordinal2 = ((EnumC1162A) obj).ordinal();
                float f6 = 1.0f;
                if (ordinal2 == 0) {
                    C1178Q c1178q3 = this.f12812p.f12840a.f12885d;
                    if (c1178q3 != null) {
                        f6 = c1178q3.f12852a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new RuntimeException();
                    }
                    C1178Q c1178q4 = this.f12813q.f12843a.f12885d;
                    if (c1178q4 != null) {
                        f6 = c1178q4.f12852a;
                    }
                }
                return Float.valueOf(f6);
        }
    }
}
