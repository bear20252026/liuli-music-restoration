package J3;

import java.io.File;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3408a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3409b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3410c;

    public j(File file) {
        z3.g gVar = z3.g.f18345n;
        C3.l.f(file, "start");
        this.f3409b = file;
        this.f3410c = gVar;
    }

    @Override // J3.k
    public final Iterator iterator() {
        switch (this.f3408a) {
            case 0:
                return new i(this);
            default:
                return new z3.e(this);
        }
    }

    public j(B3.a aVar, B3.c cVar) {
        C3.l.f(cVar, "getNextValue");
        this.f3409b = aVar;
        this.f3410c = cVar;
    }
}
