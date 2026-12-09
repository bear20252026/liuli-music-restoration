package e4;

import D1.x0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p3.AbstractC1306n;
import r3.C1384a;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final k f9397e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f9398f;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9399a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9400b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f9401c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f9402d;

    static {
        j jVar = j.f9393r;
        j jVar2 = j.f9394s;
        j jVar3 = j.f9395t;
        j jVar4 = j.f9387l;
        j jVar5 = j.f9389n;
        j jVar6 = j.f9388m;
        j jVar7 = j.f9390o;
        j jVar8 = j.f9392q;
        j jVar9 = j.f9391p;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, j.f9385j, j.f9386k, j.f9383h, j.f9384i, j.f9381f, j.f9382g, j.f9380e};
        x0 x0Var = new x0();
        x0Var.b((j[]) Arrays.copyOf(new j[]{jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9}, 9));
        G g5 = G.TLS_1_3;
        G g6 = G.TLS_1_2;
        x0Var.f(g5, g6);
        x0Var.e();
        x0Var.a();
        x0 x0Var2 = new x0();
        x0Var2.b((j[]) Arrays.copyOf(jVarArr, 16));
        x0Var2.f(g5, g6);
        x0Var2.e();
        f9397e = x0Var2.a();
        x0 x0Var3 = new x0();
        x0Var3.b((j[]) Arrays.copyOf(jVarArr, 16));
        x0Var3.f(g5, g6, G.TLS_1_1, G.TLS_1_0);
        x0Var3.e();
        x0Var3.a();
        f9398f = new k(false, false, null, null);
    }

    public k(boolean z4, boolean z5, String[] strArr, String[] strArr2) {
        this.f9399a = z4;
        this.f9400b = z5;
        this.f9401c = strArr;
        this.f9402d = strArr2;
    }

    public final List a() {
        String[] strArr = this.f9401c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(j.f9377b.c(str));
        }
        return AbstractC1306n.F0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f9399a) {
            return false;
        }
        String[] strArr = this.f9402d;
        if (strArr != null && !f4.b.j(strArr, sSLSocket.getEnabledProtocols(), C1384a.f14106o)) {
            return false;
        }
        String[] strArr2 = this.f9401c;
        return strArr2 == null || f4.b.j(strArr2, sSLSocket.getEnabledCipherSuites(), j.f9378c);
    }

    public final List c() {
        String[] strArr = this.f9402d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(l.A(str));
        }
        return AbstractC1306n.F0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        k kVar = (k) obj;
        boolean z4 = kVar.f9399a;
        boolean z5 = this.f9399a;
        if (z5 != z4) {
            return false;
        }
        return !z5 || (Arrays.equals(this.f9401c, kVar.f9401c) && Arrays.equals(this.f9402d, kVar.f9402d) && this.f9400b == kVar.f9400b);
    }

    public final int hashCode() {
        if (!this.f9399a) {
            return 17;
        }
        String[] strArr = this.f9401c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f9402d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f9400b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f9399a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f9400b + ')';
    }
}
