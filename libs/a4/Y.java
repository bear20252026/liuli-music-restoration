package a4;

import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public final class Y implements Y3.g {

    /* renamed from: a, reason: collision with root package name */
    public final String f8103a;

    /* renamed from: b, reason: collision with root package name */
    public final Y3.f f8104b;

    public Y(String str, Y3.f fVar) {
        C3.l.f(fVar, "kind");
        this.f8103a = str;
        this.f8104b = fVar;
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Y3.g
    public final String b() {
        return this.f8103a;
    }

    @Override // Y3.g
    public final m4.l c() {
        return this.f8104b;
    }

    @Override // Y3.g
    public final List d() {
        return C1314v.f13647n;
    }

    @Override // Y3.g
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y2 = (Y) obj;
        if (C3.l.a(this.f8103a, y2.f8103a)) {
            if (C3.l.a(this.f8104b, y2.f8104b)) {
                return true;
            }
        }
        return false;
    }

    @Override // Y3.g
    public final String f(int i5) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Y3.g
    public final boolean g() {
        return false;
    }

    public final int hashCode() {
        return (this.f8104b.hashCode() * 31) + this.f8103a.hashCode();
    }

    @Override // Y3.g
    public final boolean i() {
        return false;
    }

    @Override // Y3.g
    public final List j(int i5) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Y3.g
    public final Y3.g k(int i5) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return B1.s.k(new StringBuilder("PrimitiveDescriptor("), this.f8103a, ')');
    }
}
