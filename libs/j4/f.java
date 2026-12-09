package j4;

import B1.n;
import C3.l;
import e4.A;
import e4.D;
import e4.t;
import e4.u;
import i4.h;
import java.util.List;

/* loaded from: classes.dex */
public final class f implements t {

    /* renamed from: a, reason: collision with root package name */
    public final h f10528a;

    /* renamed from: b, reason: collision with root package name */
    public final List f10529b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10530c;

    /* renamed from: d, reason: collision with root package name */
    public final n f10531d;

    /* renamed from: e, reason: collision with root package name */
    public final A f10532e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10533f;

    /* renamed from: g, reason: collision with root package name */
    public final int f10534g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10535h;

    /* renamed from: i, reason: collision with root package name */
    public int f10536i;

    public f(h hVar, List list, int i5, n nVar, A a5, int i6, int i7, int i8) {
        l.f(hVar, "call");
        l.f(list, "interceptors");
        l.f(a5, "request");
        this.f10528a = hVar;
        this.f10529b = list;
        this.f10530c = i5;
        this.f10531d = nVar;
        this.f10532e = a5;
        this.f10533f = i6;
        this.f10534g = i7;
        this.f10535h = i8;
    }

    public static f a(f fVar, int i5, n nVar, A a5, int i6) {
        if ((i6 & 1) != 0) {
            i5 = fVar.f10530c;
        }
        int i7 = i5;
        if ((i6 & 2) != 0) {
            nVar = fVar.f10531d;
        }
        n nVar2 = nVar;
        if ((i6 & 4) != 0) {
            a5 = fVar.f10532e;
        }
        A a6 = a5;
        int i8 = fVar.f10533f;
        int i9 = fVar.f10534g;
        int i10 = fVar.f10535h;
        fVar.getClass();
        l.f(a6, "request");
        return new f(fVar.f10528a, fVar.f10529b, i7, nVar2, a6, i8, i9, i10);
    }

    public final D b(A a5) {
        l.f(a5, "request");
        List list = this.f10529b;
        int size = list.size();
        int i5 = this.f10530c;
        if (i5 >= size) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f10536i++;
        n nVar = this.f10531d;
        if (nVar != null) {
            if (!((i4.d) nVar.f410e).b(a5.f9294a)) {
                throw new IllegalStateException(("network interceptor " + list.get(i5 - 1) + " must retain the same host and port").toString());
            }
            if (this.f10536i != 1) {
                throw new IllegalStateException(("network interceptor " + list.get(i5 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i6 = i5 + 1;
        f a6 = a(this, i6, null, a5, 58);
        u uVar = (u) list.get(i5);
        D intercept = uVar.intercept(a6);
        if (intercept == null) {
            throw new NullPointerException("interceptor " + uVar + " returned null");
        }
        if (nVar != null && i6 < list.size() && a6.f10536i != 1) {
            throw new IllegalStateException(("network interceptor " + uVar + " must call proceed() exactly once").toString());
        }
        if (intercept.f9324t != null) {
            return intercept;
        }
        throw new IllegalStateException(("interceptor " + uVar + " returned a response with no body").toString());
    }
}
