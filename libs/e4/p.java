package e4;

import K.C0263n0;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1291E;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final G f9421a;

    /* renamed from: b, reason: collision with root package name */
    public final j f9422b;

    /* renamed from: c, reason: collision with root package name */
    public final List f9423c;

    /* renamed from: d, reason: collision with root package name */
    public final o3.o f9424d;

    public p(G g5, j jVar, List list, B3.a aVar) {
        this.f9421a = g5;
        this.f9422b = jVar;
        this.f9423c = list;
        this.f9424d = AbstractC1291E.u(new C0263n0(aVar, 5));
    }

    public final List a() {
        return (List) this.f9424d.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (pVar.f9421a == this.f9421a && C3.l.a(pVar.f9422b, this.f9422b) && C3.l.a(pVar.a(), a()) && C3.l.a(pVar.f9423c, this.f9423c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f9423c.hashCode() + ((a().hashCode() + ((this.f9422b.hashCode() + ((this.f9421a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> a5 = a();
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(a5, 10));
        for (Certificate certificate : a5) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                C3.l.e(type2, "type");
            }
            arrayList.add(type2);
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f9421a);
        sb.append(" cipherSuite=");
        sb.append(this.f9422b);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f9423c;
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                C3.l.e(type, "type");
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
