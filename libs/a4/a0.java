package a4;

import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class a0 implements Y3.g, InterfaceC0490j {

    /* renamed from: a, reason: collision with root package name */
    public final Y3.g f8106a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8107b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f8108c;

    public a0(Y3.g gVar) {
        C3.l.f(gVar, "original");
        this.f8106a = gVar;
        this.f8107b = gVar.b() + '?';
        this.f8108c = S.b(gVar);
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        return this.f8106a.a(str);
    }

    @Override // Y3.g
    public final String b() {
        return this.f8107b;
    }

    @Override // Y3.g
    public final m4.l c() {
        return this.f8106a.c();
    }

    @Override // Y3.g
    public final List d() {
        return this.f8106a.d();
    }

    @Override // Y3.g
    public final int e() {
        return this.f8106a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            return C3.l.a(this.f8106a, ((a0) obj).f8106a);
        }
        return false;
    }

    @Override // Y3.g
    public final String f(int i5) {
        return this.f8106a.f(i5);
    }

    @Override // Y3.g
    public final boolean g() {
        return this.f8106a.g();
    }

    @Override // a4.InterfaceC0490j
    public final Set h() {
        return this.f8108c;
    }

    public final int hashCode() {
        return this.f8106a.hashCode() * 31;
    }

    @Override // Y3.g
    public final boolean i() {
        return true;
    }

    @Override // Y3.g
    public final List j(int i5) {
        return this.f8106a.j(i5);
    }

    @Override // Y3.g
    public final Y3.g k(int i5) {
        return this.f8106a.k(i5);
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        return this.f8106a.l(i5);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8106a);
        sb.append('?');
        return sb.toString();
    }
}
