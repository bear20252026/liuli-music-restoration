package B2;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p3.AbstractC1288B;

@a0("navigation")
/* loaded from: classes.dex */
public class L extends c0 {

    /* renamed from: c, reason: collision with root package name */
    public final d0 f489c;

    public L(d0 d0Var) {
        C3.l.f(d0Var, "navigatorProvider");
        this.f489c = d0Var;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [C3.w, java.lang.Object] */
    @Override // B2.c0
    public final void d(List list, P p4) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0049m c0049m = (C0049m) it.next();
            F f5 = c0049m.f597o;
            C3.l.d(f5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            I i5 = (I) f5;
            ?? obj = new Object();
            obj.f1301n = c0049m.g();
            int i6 = i5.f482y;
            String str = i5.f480A;
            if (i6 == 0 && str == null) {
                StringBuilder sb = new StringBuilder("no start destination defined via app:startDestination for ");
                int i7 = i5.f467t;
                sb.append(i7 != 0 ? String.valueOf(i7) : "the root navigation");
                throw new IllegalStateException(sb.toString().toString());
            }
            F g5 = str != null ? i5.g(str, false) : (F) i5.f481x.c(i6);
            if (g5 == null) {
                if (i5.f483z == null) {
                    String str2 = i5.f480A;
                    if (str2 == null) {
                        str2 = String.valueOf(i5.f482y);
                    }
                    i5.f483z = str2;
                }
                String str3 = i5.f483z;
                C3.l.c(str3);
                throw new IllegalArgumentException(B1.s.i("navigation destination ", str3, " is not a direct child of this NavGraph"));
            }
            if (str != null) {
                if (!str.equals(g5.f468u)) {
                    D e5 = g5.e(str);
                    Bundle bundle = e5 != null ? e5.f454o : null;
                    if (bundle != null && !bundle.isEmpty()) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putAll(bundle);
                        Bundle bundle3 = (Bundle) obj.f1301n;
                        if (bundle3 != null) {
                            bundle2.putAll(bundle3);
                        }
                        obj.f1301n = bundle2;
                    }
                }
                LinkedHashMap linkedHashMap = g5.f466s;
                if (!AbstractC1288B.L(linkedHashMap).isEmpty()) {
                    ArrayList c02 = E3.a.c0(AbstractC1288B.L(linkedHashMap), new K(obj, 0));
                    if (!c02.isEmpty()) {
                        throw new IllegalArgumentException(("Cannot navigate to startDestination " + g5 + ". Missing required arguments [" + c02 + ']').toString());
                    }
                } else {
                    continue;
                }
            }
            c0 b5 = this.f489c.b(g5.f461n);
            C0052p b6 = b();
            Bundle a5 = g5.a((Bundle) obj.f1301n);
            M m2 = b6.f621h;
            b5.d(e4.l.G(C0045i.M(m2.f494a, g5, a5, m2.h(), m2.f509p)), p4);
        }
    }

    @Override // B2.c0
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public I a() {
        return new I(this);
    }
}
