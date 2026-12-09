package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class j extends h4.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f11433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f11434f = false;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B f11435g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, k kVar, B b5) {
        super(str, true);
        this.f11433e = kVar;
        this.f11435g = b5;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [C3.w, java.lang.Object] */
    @Override // h4.a
    public final long a() {
        long a5;
        int i5;
        x[] xVarArr;
        k kVar = this.f11433e;
        boolean z4 = this.f11434f;
        B b5 = this.f11435g;
        kVar.getClass();
        C3.l.f(b5, "settings");
        ?? obj = new Object();
        p pVar = (p) kVar.f11438p;
        synchronized (pVar.f11462L) {
            synchronized (pVar) {
                try {
                    B b6 = pVar.f11458F;
                    if (!z4) {
                        B b7 = new B();
                        b7.b(b6);
                        b7.b(b5);
                        b5 = b7;
                    }
                    obj.f1301n = b5;
                    a5 = b5.a() - b6.a();
                    if (a5 != 0 && !pVar.f11467p.isEmpty()) {
                        xVarArr = (x[]) pVar.f11467p.values().toArray(new x[0]);
                        B b8 = (B) obj.f1301n;
                        C3.l.f(b8, "<set-?>");
                        pVar.f11458F = b8;
                        pVar.f11475x.c(new h(pVar.f11468q + " onSettings", pVar, obj, 0), 0L);
                    }
                    xVarArr = null;
                    B b82 = (B) obj.f1301n;
                    C3.l.f(b82, "<set-?>");
                    pVar.f11458F = b82;
                    pVar.f11475x.c(new h(pVar.f11468q + " onSettings", pVar, obj, 0), 0L);
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                pVar.f11462L.b((B) obj.f1301n);
            } catch (IOException e5) {
                pVar.b(2, 2, e5);
            }
        }
        if (xVarArr == null) {
            return -1L;
        }
        for (x xVar : xVarArr) {
            synchronized (xVar) {
                xVar.f11513f += a5;
                if (a5 > 0) {
                    xVar.notifyAll();
                }
            }
        }
        return -1L;
    }
}
