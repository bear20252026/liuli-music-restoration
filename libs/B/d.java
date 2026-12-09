package B;

import C3.l;
import T0.k;
import e1.AbstractC0672c;
import e3.f;
import f0.C0700d;
import f0.C0701e;
import f0.C0702f;
import g0.G;
import g0.H;
import g0.I;
import g0.S;

/* loaded from: classes.dex */
public final class d implements S {

    /* renamed from: n, reason: collision with root package name */
    public final a f334n;

    /* renamed from: o, reason: collision with root package name */
    public final a f335o;

    /* renamed from: p, reason: collision with root package name */
    public final a f336p;

    /* renamed from: q, reason: collision with root package name */
    public final a f337q;

    public d(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f334n = aVar;
        this.f335o = aVar2;
        this.f336p = aVar3;
        this.f337q = aVar4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [B.a] */
    /* JADX WARN: Type inference failed for: r3v2, types: [B.a] */
    public static d a(d dVar, b bVar, b bVar2, b bVar3, int i5) {
        b bVar4 = bVar;
        if ((i5 & 1) != 0) {
            bVar4 = dVar.f334n;
        }
        a aVar = dVar.f335o;
        b bVar5 = bVar2;
        if ((i5 & 4) != 0) {
            bVar5 = dVar.f336p;
        }
        dVar.getClass();
        return new d(bVar4, aVar, bVar5, bVar3);
    }

    @Override // g0.S
    public final I d(long j5, k kVar, T0.b bVar) {
        float a5 = this.f334n.a(j5, bVar);
        float a6 = this.f335o.a(j5, bVar);
        float a7 = this.f336p.a(j5, bVar);
        float a8 = this.f337q.a(j5, bVar);
        float c5 = C0702f.c(j5);
        float f5 = a5 + a8;
        if (f5 > c5) {
            float f6 = c5 / f5;
            a5 *= f6;
            a8 *= f6;
        }
        float f7 = a6 + a7;
        if (f7 > c5) {
            float f8 = c5 / f7;
            a6 *= f8;
            a7 *= f8;
        }
        if (a5 < 0.0f || a6 < 0.0f || a7 < 0.0f || a8 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + a5 + ", topEnd = " + a6 + ", bottomEnd = " + a7 + ", bottomStart = " + a8 + ")!").toString());
        }
        if (a5 + a6 + a7 + a8 == 0.0f) {
            return new G(f.f(0L, j5));
        }
        C0700d f9 = f.f(0L, j5);
        k kVar2 = k.f7205n;
        float f10 = kVar == kVar2 ? a5 : a6;
        long b5 = AbstractC0672c.b(f10, f10);
        if (kVar == kVar2) {
            a5 = a6;
        }
        long b6 = AbstractC0672c.b(a5, a5);
        float f11 = kVar == kVar2 ? a7 : a8;
        long b7 = AbstractC0672c.b(f11, f11);
        if (kVar != kVar2) {
            a8 = a7;
        }
        return new H(new C0701e(f9.f9517a, f9.f9518b, f9.f9519c, f9.f9520d, b5, b6, b7, AbstractC0672c.b(a8, a8)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!l.a(this.f334n, dVar.f334n)) {
            return false;
        }
        if (!l.a(this.f335o, dVar.f335o)) {
            return false;
        }
        if (l.a(this.f336p, dVar.f336p)) {
            return l.a(this.f337q, dVar.f337q);
        }
        return false;
    }

    public final int hashCode() {
        return this.f337q.hashCode() + ((this.f336p.hashCode() + ((this.f335o.hashCode() + (this.f334n.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f334n + ", topEnd = " + this.f335o + ", bottomEnd = " + this.f336p + ", bottomStart = " + this.f337q + ')';
    }
}
