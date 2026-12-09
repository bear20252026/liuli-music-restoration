package A1;

import android.content.Context;
import android.net.Uri;

/* renamed from: A1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0010k implements x1.b {

    /* renamed from: p, reason: collision with root package name */
    public static final b3.i f62p = E3.a.b0(new C0008i(0));

    /* renamed from: n, reason: collision with root package name */
    public final g3.x f63n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0006g f64o;

    public C0010k(Context context) {
        g3.x xVar = (g3.x) f62p.get();
        x1.c.j(xVar);
        E.v vVar = new E.v(context, 1);
        this.f63n = xVar;
        this.f64o = vVar;
    }

    @Override // x1.b
    public final g3.w g(byte[] bArr) {
        return ((g3.y) this.f63n).a(new CallableC0009j(this, bArr, 0));
    }

    @Override // x1.b
    public final g3.w p(Uri uri) {
        return ((g3.y) this.f63n).a(new CallableC0009j(this, uri, 1));
    }
}
