package Y3;

import java.util.List;

/* loaded from: classes.dex */
public final class b implements g {

    /* renamed from: a, reason: collision with root package name */
    public final g f7867a;

    /* renamed from: b, reason: collision with root package name */
    public final I3.b f7868b;

    /* renamed from: c, reason: collision with root package name */
    public final String f7869c;

    public b(h hVar, I3.b bVar) {
        C3.l.f(bVar, "kClass");
        this.f7867a = hVar;
        this.f7868b = bVar;
        this.f7869c = hVar.f7881a + '<' + ((C3.f) bVar).b() + '>';
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        return this.f7867a.a(str);
    }

    @Override // Y3.g
    public final String b() {
        return this.f7869c;
    }

    @Override // Y3.g
    public final m4.l c() {
        return this.f7867a.c();
    }

    @Override // Y3.g
    public final List d() {
        return this.f7867a.d();
    }

    @Override // Y3.g
    public final int e() {
        return this.f7867a.e();
    }

    public final boolean equals(Object obj) {
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && C3.l.a(this.f7867a, bVar.f7867a) && C3.l.a(bVar.f7868b, this.f7868b);
    }

    @Override // Y3.g
    public final String f(int i5) {
        return this.f7867a.f(i5);
    }

    @Override // Y3.g
    public final boolean g() {
        return this.f7867a.g();
    }

    public final int hashCode() {
        return this.f7869c.hashCode() + (((C3.f) this.f7868b).hashCode() * 31);
    }

    @Override // Y3.g
    public final boolean i() {
        return this.f7867a.i();
    }

    @Override // Y3.g
    public final List j(int i5) {
        return this.f7867a.j(i5);
    }

    @Override // Y3.g
    public final g k(int i5) {
        return this.f7867a.k(i5);
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        return this.f7867a.l(i5);
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f7868b + ", original: " + this.f7867a + ')';
    }
}
