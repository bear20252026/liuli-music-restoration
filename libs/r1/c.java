package r1;

import C3.f;
import C3.l;
import C3.x;
import androidx.lifecycle.O;
import androidx.lifecycle.Q;
import e3.g;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class c implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final e[] f14066a;

    public c(e... eVarArr) {
        l.f(eVarArr, "initializers");
        this.f14066a = eVarArr;
    }

    @Override // androidx.lifecycle.Q
    public final O b(Class cls, d dVar) {
        O o5;
        e eVar;
        B3.c cVar;
        f a5 = x.a(cls);
        e[] eVarArr = this.f14066a;
        e[] eVarArr2 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length);
        l.f(eVarArr2, "initializers");
        int length = eVarArr2.length;
        int i5 = 0;
        while (true) {
            o5 = null;
            if (i5 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArr2[i5];
            if (l.a(eVar.f14067a, a5)) {
                break;
            }
            i5++;
        }
        if (eVar != null && (cVar = eVar.f14068b) != null) {
            o5 = (O) cVar.invoke(dVar);
        }
        if (o5 != null) {
            return o5;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + g.D(a5)).toString());
    }
}
