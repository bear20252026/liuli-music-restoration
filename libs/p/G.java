package p;

import N.C0346d;
import N.C0357i0;
import N.U0;

/* loaded from: classes.dex */
public final class G implements U0 {

    /* renamed from: n, reason: collision with root package name */
    public Object f13201n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13202o;

    /* renamed from: p, reason: collision with root package name */
    public final B0 f13203p;

    /* renamed from: q, reason: collision with root package name */
    public final C0357i0 f13204q;

    /* renamed from: r, reason: collision with root package name */
    public o0 f13205r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f13206s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13207t;

    /* renamed from: u, reason: collision with root package name */
    public long f13208u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ J f13209v;

    public G(J j5, Number number, Number number2, B0 b02, InterfaceC1260l interfaceC1260l) {
        this.f13209v = j5;
        this.f13201n = number;
        this.f13202o = number2;
        this.f13203p = b02;
        this.f13204q = C0346d.Q(number, N.V.f5595s);
        this.f13205r = new o0(interfaceC1260l, b02, this.f13201n, this.f13202o, null);
    }

    @Override // N.U0
    public final Object getValue() {
        return this.f13204q.getValue();
    }
}
