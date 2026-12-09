package a4;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class B extends U {

    /* renamed from: l, reason: collision with root package name */
    public final boolean f8061l;

    public B(String str, C c5) {
        super(str, c5, 1);
        this.f8061l = true;
    }

    @Override // a4.U
    public final boolean equals(Object obj) {
        int i5;
        if (this == obj) {
            return true;
        }
        if (obj instanceof B) {
            Y3.g gVar = (Y3.g) obj;
            if (C3.l.a(this.f8090a, gVar.b())) {
                B b5 = (B) obj;
                if (b5.f8061l && Arrays.equals((Y3.g[]) this.f8099j.getValue(), (Y3.g[]) b5.f8099j.getValue())) {
                    int e5 = gVar.e();
                    int i6 = this.f8092c;
                    if (i6 == e5) {
                        for (0; i5 < i6; i5 + 1) {
                            i5 = (C3.l.a(k(i5).b(), gVar.k(i5).b()) && C3.l.a(k(i5).c(), gVar.k(i5).c())) ? i5 + 1 : 0;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // a4.U, Y3.g
    public final boolean g() {
        return this.f8061l;
    }

    @Override // a4.U
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
