package m3;

import p3.AbstractC1306n;

/* renamed from: m3.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1080f1 implements B3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12372n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w.x f12373o;

    public /* synthetic */ C1080f1(w.x xVar, int i5) {
        this.f12372n = i5;
        this.f12373o = xVar;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f12372n) {
            case 0:
                return Boolean.valueOf(this.f12373o.f15973d.b() > 0);
            case 1:
                w.q qVar = (w.q) AbstractC1306n.u0(this.f12373o.g().f15927j);
                return Integer.valueOf(qVar != null ? qVar.f15935a : 0);
            default:
                return Float.valueOf(this.f12373o.f15973d.b() == 0 ? m4.d.p(r0.f15973d.c() / 460.0f, 0.0f, 1.0f) : 1.0f);
        }
    }
}
