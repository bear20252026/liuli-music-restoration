package C;

import B2.C0049m;
import N.InterfaceC0341a0;
import f0.C0699c;
import java.util.ArrayList;
import java.util.List;
import p.C1264o;
import v.AbstractC1557c;
import w.C1602i;
import x.InterfaceC1725z;

/* renamed from: C.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0090o extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f968o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N.U0 f969p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0090o(N.U0 u02, int i5) {
        super(0);
        this.f968o = i5;
        this.f969p = u02;
    }

    @Override // B3.a
    public final Object a() {
        N.U0 u02 = this.f969p;
        switch (this.f968o) {
            case 0:
                Boolean bool = (Boolean) ((InterfaceC0341a0) u02).getValue();
                bool.booleanValue();
                return bool;
            case 1:
                List list = (List) u02.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (C3.l.a(((C0049m) obj).f597o.f461n, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 2:
                return new C0699c(((C0699c) u02.getValue()).f9515a);
            case 3:
                C1264o c1264o = G.G.f2526a;
                return new C0699c(((C0699c) u02.getValue()).f9515a);
            case 4:
                return (J.h) u02.getValue();
            case AbstractC1557c.f15657f /* 5 */:
                return Boolean.valueOf(((Number) u02.getValue()).floatValue() > 0.0f);
            case AbstractC1557c.f15655d /* 6 */:
                return Boolean.valueOf(((Number) u02.getValue()).floatValue() > 0.0f);
            case 7:
                return new C1602i((B3.c) u02.getValue());
            default:
                return (InterfaceC1725z) ((B3.a) u02.getValue()).a();
        }
    }
}
