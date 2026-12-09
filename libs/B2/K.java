package B2;

import android.os.Bundle;
import java.util.List;
import p3.AbstractC1307o;
import s0.C1476k;
import x.C1687H;
import x.C1699U;
import y0.n0;
import y0.o0;

/* loaded from: classes.dex */
public final class K extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f487o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C3.w f488p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(C3.w wVar, int i5) {
        super(1);
        this.f487o = i5;
        this.f488p = wVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f487o) {
            case 0:
                String str = (String) obj;
                C3.l.f(str, "key");
                Object obj2 = this.f488p.f1301n;
                boolean z4 = true;
                if (obj2 != null && ((Bundle) obj2).containsKey(str)) {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            case 1:
                C1476k c1476k = (C1476k) obj;
                C3.w wVar = this.f488p;
                Object obj3 = wVar.f1301n;
                if (obj3 == null && c1476k.f14632C) {
                    wVar.f1301n = c1476k;
                } else if (obj3 != null && c1476k.f14631B && c1476k.f14632C) {
                    wVar.f1301n = c1476k;
                }
                return Boolean.TRUE;
            case 2:
                C1476k c1476k2 = (C1476k) obj;
                n0 n0Var = n0.f17185n;
                if (!c1476k2.f14632C) {
                    return n0Var;
                }
                this.f488p.f1301n = c1476k2;
                return c1476k2.f14631B ? n0.f17186o : n0Var;
            case 3:
                C1476k c1476k3 = (C1476k) obj;
                if (c1476k3.f14631B && c1476k3.f14632C) {
                    this.f488p.f1301n = c1476k3;
                }
                return Boolean.TRUE;
            default:
                o0 o0Var = (o0) obj;
                C3.l.d(o0Var, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                C1687H c1687h = ((C1699U) o0Var).f16574A;
                C3.w wVar2 = this.f488p;
                List list = (List) wVar2.f1301n;
                if (list != null) {
                    list.add(c1687h);
                } else {
                    list = AbstractC1307o.Y(c1687h);
                }
                wVar2.f1301n = list;
                return n0.f17186o;
        }
    }
}
