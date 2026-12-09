package M1;

import D1.u0;
import u1.o0;
import x1.y;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f5412a;

    /* renamed from: b, reason: collision with root package name */
    public final u0[] f5413b;

    /* renamed from: c, reason: collision with root package name */
    public final r[] f5414c;

    /* renamed from: d, reason: collision with root package name */
    public final o0 f5415d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f5416e;

    public v(u0[] u0VarArr, r[] rVarArr, o0 o0Var, s sVar) {
        x1.c.d(u0VarArr.length == rVarArr.length);
        this.f5413b = u0VarArr;
        this.f5414c = (r[]) rVarArr.clone();
        this.f5415d = o0Var;
        this.f5416e = sVar;
        this.f5412a = u0VarArr.length;
    }

    public final boolean a(v vVar, int i5) {
        return vVar != null && y.a(this.f5413b[i5], vVar.f5413b[i5]) && y.a(this.f5414c[i5], vVar.f5414c[i5]);
    }

    public final boolean b(int i5) {
        return this.f5413b[i5] != null;
    }
}
