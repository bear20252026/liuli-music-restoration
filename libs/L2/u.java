package L2;

import android.graphics.ColorSpace;
import f1.AbstractC0703a;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4967a;

    /* renamed from: b, reason: collision with root package name */
    public final A f4968b;

    /* renamed from: c, reason: collision with root package name */
    public final K2.l f4969c;

    public u(Object obj, A a5, K2.l lVar) {
        this.f4967a = obj;
        this.f4968b = a5;
        this.f4969c = lVar;
    }

    public final boolean equals(Object obj) {
        boolean a5;
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            Object obj2 = uVar.f4967a;
            this.f4968b.getClass();
            Object obj3 = this.f4967a;
            if (obj3 != obj2) {
                if ((obj3 instanceof V2.i) && (obj2 instanceof V2.i)) {
                    V2.i iVar = (V2.i) obj3;
                    V2.i iVar2 = (V2.i) obj2;
                    if (!C3.l.a(iVar.f7441a, iVar2.f7441a) || !C3.l.a(iVar.f7442b, iVar2.f7442b) || !C3.l.a(iVar.f7434E, iVar2.f7434E) || !C3.l.a(iVar.f7445e, iVar2.f7445e) || !C3.l.a(iVar.f7446f, iVar2.f7446f) || iVar.f7447g != iVar2.f7447g || !C3.l.a(iVar.f7448h, iVar2.f7448h) || !C3.l.a(iVar.f7452l, iVar2.f7452l) || !C3.l.a(iVar.f7454n, iVar2.f7454n) || iVar.f7456p != iVar2.f7456p || iVar.f7457q != iVar2.f7457q || iVar.f7458r != iVar2.f7458r || iVar.f7459s != iVar2.f7459s || iVar.f7460t != iVar2.f7460t || iVar.f7461u != iVar2.f7461u || iVar.f7462v != iVar2.f7462v || !C3.l.a(iVar.f7431B, iVar2.f7431B) || iVar.f7432C != iVar2.f7432C || iVar.f7449i != iVar2.f7449i || !C3.l.a(iVar.f7433D, iVar2.f7433D)) {
                        a5 = false;
                    }
                } else {
                    a5 = C3.l.a(obj3, obj2);
                }
                if (a5 && C3.l.a(this.f4969c, uVar.f4969c)) {
                    return true;
                }
            }
            a5 = true;
            if (a5) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        this.f4968b.getClass();
        Object obj = this.f4967a;
        if (obj instanceof V2.i) {
            V2.i iVar = (V2.i) obj;
            int hashCode = (iVar.f7442b.hashCode() + (iVar.f7441a.hashCode() * 31)) * 31;
            T2.b bVar = iVar.f7434E;
            int hashCode2 = (hashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
            T2.b bVar2 = iVar.f7445e;
            int hashCode3 = (hashCode2 + (bVar2 != null ? bVar2.hashCode() : 0)) * 31;
            String str = iVar.f7446f;
            int hashCode4 = (iVar.f7447g.hashCode() + ((hashCode3 + (str != null ? str.hashCode() : 0)) * 31)) * 31;
            ColorSpace colorSpace = iVar.f7448h;
            r3 = iVar.f7433D.f7485n.hashCode() + ((iVar.f7449i.hashCode() + ((iVar.f7432C.hashCode() + ((iVar.f7431B.hashCode() + ((iVar.f7462v.hashCode() + ((iVar.f7461u.hashCode() + ((iVar.f7460t.hashCode() + AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d(AbstractC0703a.d((AbstractC0703a.c((hashCode4 + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31, 31, iVar.f7452l) + Arrays.hashCode(iVar.f7454n.f9425n)) * 31, 31, iVar.f7456p), 31, iVar.f7457q), 31, iVar.f7458r), 31, iVar.f7459s)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        } else if (obj != null) {
            r3 = obj.hashCode();
        }
        return this.f4969c.hashCode() + (r3 * 31);
    }
}
