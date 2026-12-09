package e4;

import java.util.LinkedHashMap;
import java.util.Map;
import p3.AbstractC1288B;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final s f9294a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9295b;

    /* renamed from: c, reason: collision with root package name */
    public final q f9296c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0691c f9297d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f9298e;

    /* renamed from: f, reason: collision with root package name */
    public C0692d f9299f;

    public A(s sVar, String str, q qVar, AbstractC0691c abstractC0691c, Map map) {
        C3.l.f(sVar, "url");
        C3.l.f(str, "method");
        this.f9294a = sVar;
        this.f9295b = str;
        this.f9296c = qVar;
        this.f9297d = abstractC0691c;
        this.f9298e = map;
    }

    public final C0692d a() {
        C0692d c0692d = this.f9299f;
        if (c0692d != null) {
            return c0692d;
        }
        C0692d c0692d2 = C0692d.f9359n;
        C0692d w4 = AbstractC0691c.w(this.f9296c);
        this.f9299f = w4;
        return w4;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e4.z, java.lang.Object] */
    public final z b() {
        ?? obj = new Object();
        obj.f9506e = new LinkedHashMap();
        obj.f9502a = this.f9294a;
        obj.f9503b = this.f9295b;
        obj.f9505d = this.f9297d;
        Map map = this.f9298e;
        obj.f9506e = map.isEmpty() ? new LinkedHashMap() : AbstractC1288B.M(map);
        obj.f9504c = this.f9296c.e();
        return obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.f9295b);
        sb.append(", url=");
        sb.append(this.f9294a);
        q qVar = this.f9296c;
        if (qVar.size() != 0) {
            sb.append(", headers=[");
            int i5 = 0;
            for (Object obj : qVar) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    AbstractC1307o.b0();
                    throw null;
                }
                o3.j jVar = (o3.j) obj;
                String str = (String) jVar.f13145n;
                String str2 = (String) jVar.f13146o;
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i5 = i6;
            }
            sb.append(']');
        }
        Map map = this.f9298e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
