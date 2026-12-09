package p;

import N.C0346d;
import N.C0357i0;
import N.U0;

/* renamed from: p.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1262m implements U0 {

    /* renamed from: n, reason: collision with root package name */
    public final B0 f13427n;

    /* renamed from: o, reason: collision with root package name */
    public final C0357i0 f13428o;

    /* renamed from: p, reason: collision with root package name */
    public r f13429p;

    /* renamed from: q, reason: collision with root package name */
    public long f13430q;

    /* renamed from: r, reason: collision with root package name */
    public long f13431r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f13432s;

    public /* synthetic */ C1262m(B0 b02, Object obj, r rVar, int i5) {
        this(b02, obj, (i5 & 4) != 0 ? null : rVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Object a() {
        return this.f13427n.f13181b.invoke(this.f13429p);
    }

    @Override // N.U0
    public final Object getValue() {
        return this.f13428o.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f13428o.getValue() + ", velocity=" + a() + ", isRunning=" + this.f13432s + ", lastFrameTimeNanos=" + this.f13430q + ", finishedTimeNanos=" + this.f13431r + ')';
    }

    public C1262m(B0 b02, Object obj, r rVar, long j5, long j6, boolean z4) {
        r rVar2;
        this.f13427n = b02;
        this.f13428o = C0346d.Q(obj, N.V.f5595s);
        if (rVar != null) {
            rVar2 = AbstractC1244d.k(rVar);
        } else {
            rVar2 = (r) b02.f13180a.invoke(obj);
            rVar2.d();
        }
        this.f13429p = rVar2;
        this.f13430q = j5;
        this.f13431r = j6;
        this.f13432s = z4;
    }
}
