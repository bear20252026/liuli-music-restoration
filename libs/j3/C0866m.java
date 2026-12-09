package j3;

import N3.C0412q;
import java.util.TreeSet;

/* renamed from: j3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0866m {

    /* renamed from: a, reason: collision with root package name */
    public volatile long f10451a;

    /* renamed from: b, reason: collision with root package name */
    public final TreeSet f10452b = new TreeSet(new I1.w(1, new C0412q(8)));

    /* renamed from: c, reason: collision with root package name */
    public long f10453c;

    public C0866m(long j5) {
        this.f10451a = j5;
    }

    public final void a(B1.b bVar, long j5) {
        Object J4;
        C3.l.f(bVar, "cache");
        while (this.f10453c + j5 > this.f10451a && (!this.f10452b.isEmpty())) {
            try {
                B1.i iVar = (B1.i) this.f10452b.first();
                B1.u uVar = (B1.u) bVar;
                synchronized (uVar) {
                    uVar.l(iVar);
                }
                J4 = o3.z.f13166a;
            } catch (Throwable th) {
                J4 = e3.d.J(th);
            }
            if (o3.m.a(J4) != null) {
                this.f10452b.pollFirst();
            }
        }
    }

    public final void b(B1.b bVar, B1.i iVar) {
        C3.l.f(bVar, "cache");
        this.f10452b.add(iVar);
        this.f10453c += iVar.f383p;
        a(bVar, 0L);
    }

    public final void c(B1.b bVar, B1.i iVar) {
        C3.l.f(bVar, "cache");
        C3.l.f(iVar, "span");
        this.f10452b.remove(iVar);
        this.f10453c -= iVar.f383p;
    }
}
