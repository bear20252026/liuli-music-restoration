package a4;

import f1.AbstractC0703a;
import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public abstract class I implements Y3.g {

    /* renamed from: a, reason: collision with root package name */
    public final Y3.g f8073a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8074b = 1;

    public I(Y3.g gVar) {
        this.f8073a = gVar;
    }

    @Override // Y3.g
    public final int a(String str) {
        C3.l.f(str, "name");
        Integer i02 = K3.v.i0(str);
        if (i02 != null) {
            return i02.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    @Override // Y3.g
    public final m4.l c() {
        return Y3.k.f7899n;
    }

    @Override // Y3.g
    public final List d() {
        return C1314v.f13647n;
    }

    @Override // Y3.g
    public final int e() {
        return this.f8074b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i5 = (I) obj;
        return C3.l.a(this.f8073a, i5.f8073a) && C3.l.a(b(), i5.b());
    }

    @Override // Y3.g
    public final String f(int i5) {
        return String.valueOf(i5);
    }

    @Override // Y3.g
    public final boolean g() {
        return false;
    }

    public final int hashCode() {
        return b().hashCode() + (this.f8073a.hashCode() * 31);
    }

    @Override // Y3.g
    public final boolean i() {
        return false;
    }

    @Override // Y3.g
    public final List j(int i5) {
        if (i5 >= 0) {
            return C1314v.f13647n;
        }
        StringBuilder j5 = AbstractC0703a.j("Illegal index ", i5, ", ");
        j5.append(b());
        j5.append(" expects only non-negative indices");
        throw new IllegalArgumentException(j5.toString().toString());
    }

    @Override // Y3.g
    public final Y3.g k(int i5) {
        if (i5 >= 0) {
            return this.f8073a;
        }
        StringBuilder j5 = AbstractC0703a.j("Illegal index ", i5, ", ");
        j5.append(b());
        j5.append(" expects only non-negative indices");
        throw new IllegalArgumentException(j5.toString().toString());
    }

    @Override // Y3.g
    public final boolean l(int i5) {
        if (i5 >= 0) {
            return false;
        }
        StringBuilder j5 = AbstractC0703a.j("Illegal index ", i5, ", ");
        j5.append(b());
        j5.append(" expects only non-negative indices");
        throw new IllegalArgumentException(j5.toString().toString());
    }

    public final String toString() {
        return b() + '(' + this.f8073a + ')';
    }
}
