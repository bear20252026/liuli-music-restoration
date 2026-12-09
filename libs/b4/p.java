package b4;

import java.util.List;
import p3.AbstractC1291E;
import p3.C1314v;

/* loaded from: classes.dex */
public final class p implements Y3.g {

    /* renamed from: a, reason: collision with root package name */
    public final o3.o f8743a;

    public p(B3.a aVar) {
        this.f8743a = AbstractC1291E.u(aVar);
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        return h().a(str);
    }

    @Override // Y3.g
    public final String b() {
        return h().b();
    }

    @Override // Y3.g
    public final m4.l c() {
        return h().c();
    }

    @Override // Y3.g
    public final List d() {
        return C1314v.f13647n;
    }

    @Override // Y3.g
    public final int e() {
        return h().e();
    }

    @Override // Y3.g
    public final String f(int i5) {
        return h().f(i5);
    }

    @Override // Y3.g
    public final boolean g() {
        return false;
    }

    public final Y3.g h() {
        return (Y3.g) this.f8743a.getValue();
    }

    @Override // Y3.g
    public final boolean i() {
        return false;
    }

    @Override // Y3.g
    public final List j(int i5) {
        return h().j(i5);
    }

    @Override // Y3.g
    public final Y3.g k(int i5) {
        return h().k(i5);
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        return h().l(i5);
    }
}
