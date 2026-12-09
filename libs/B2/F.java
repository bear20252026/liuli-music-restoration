package B2;

import android.net.Uri;
import android.os.Bundle;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import m.C0994H;

/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f460w = 0;

    /* renamed from: n, reason: collision with root package name */
    public final String f461n;

    /* renamed from: o, reason: collision with root package name */
    public I f462o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f463p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f464q;

    /* renamed from: r, reason: collision with root package name */
    public final C0994H f465r;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedHashMap f466s;

    /* renamed from: t, reason: collision with root package name */
    public int f467t;

    /* renamed from: u, reason: collision with root package name */
    public String f468u;

    /* renamed from: v, reason: collision with root package name */
    public o3.o f469v;

    static {
        new LinkedHashMap();
    }

    public F(c0 c0Var) {
        C3.l.f(c0Var, "navigator");
        LinkedHashMap linkedHashMap = d0.f575b;
        this.f461n = m4.l.w(c0Var.getClass());
        this.f464q = new ArrayList();
        this.f465r = new C0994H(0);
        this.f466s = new LinkedHashMap();
    }

    public final Bundle a(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = this.f466s;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            C0043g c0043g = (C0043g) entry.getValue();
            c0043g.getClass();
            C3.l.f(str, "name");
            if (c0043g.f585b && (obj = c0043g.f586c) != null) {
                c0043g.f584a.e(bundle2, str, obj);
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                C0043g c0043g2 = (C0043g) entry2.getValue();
                c0043g2.getClass();
                C3.l.f(str2, "name");
                boolean containsKey = bundle2.containsKey(str2);
                Z z4 = c0043g2.f584a;
                if (!containsKey || bundle2.get(str2) != null) {
                    try {
                        z4.a(str2, bundle2);
                    } catch (ClassCastException unused) {
                    }
                }
                throw new IllegalArgumentException(("Wrong argument type for '" + str2 + "' in argument bundle. " + z4.b() + " expected.").toString());
            }
        }
        return bundle2;
    }

    public D d(C c5) {
        ArrayList arrayList = this.f464q;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        D d5 = null;
        while (it.hasNext()) {
            B b5 = (B) it.next();
            LinkedHashMap linkedHashMap = this.f466s;
            Uri uri = (Uri) c5.f450o;
            Bundle d6 = uri != null ? b5.d(uri, linkedHashMap) : null;
            int b6 = b5.b(uri);
            String str = (String) c5.f451p;
            boolean z4 = str != null && str.equals(null);
            if (d6 == null) {
                if (z4) {
                    C3.l.f(linkedHashMap, "arguments");
                    Bundle bundle = new Bundle();
                    if (uri != null) {
                        Pattern pattern = (Pattern) b5.f440d.getValue();
                        Matcher matcher = pattern != null ? pattern.matcher(uri.toString()) : null;
                        if (matcher != null && matcher.matches()) {
                            b5.e(matcher, bundle, linkedHashMap);
                            if (((Boolean) b5.f441e.getValue()).booleanValue()) {
                                b5.f(uri, bundle, linkedHashMap);
                            }
                        }
                    }
                    if (E3.a.c0(linkedHashMap, new A(1, bundle)).isEmpty()) {
                    }
                }
            }
            D d7 = new D(this, d6, b5.f448l, b6, z4);
            if (d5 == null || d7.compareTo(d5) > 0) {
                d5 = d7;
            }
        }
        return d5;
    }

    public final D e(String str) {
        B b5;
        C3.l.f(str, "route");
        o3.o oVar = this.f469v;
        if (oVar == null || (b5 = (B) oVar.getValue()) == null) {
            return null;
        }
        Uri parse = Uri.parse("android-app://androidx.navigation/".concat(str));
        C3.l.b(parse);
        Bundle d5 = b5.d(parse, this.f466s);
        if (d5 == null) {
            return null;
        }
        return new D(this, d5, b5.f448l, b5.b(parse), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            r1 = 0
            if (r9 == 0) goto Lb8
            boolean r2 = r9 instanceof B2.F
            if (r2 != 0) goto Ld
            goto Lb8
        Ld:
            java.util.ArrayList r2 = r8.f464q
            B2.F r9 = (B2.F) r9
            java.util.ArrayList r3 = r9.f464q
            boolean r2 = C3.l.a(r2, r3)
            m.H r3 = r8.f465r
            int r4 = r3.f()
            m.H r5 = r9.f465r
            int r6 = r5.f()
            if (r4 != r6) goto L55
            m.I r4 = new m.I
            r4.<init>(r3)
            J3.k r4 = J3.m.t0(r4)
            J3.a r4 = (J3.a) r4
            java.util.Iterator r4 = r4.iterator()
        L34:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L53
            java.lang.Object r6 = r4.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Object r7 = r3.c(r6)
            java.lang.Object r6 = r5.c(r6)
            boolean r6 = C3.l.a(r7, r6)
            if (r6 != 0) goto L34
            goto L55
        L53:
            r3 = r0
            goto L56
        L55:
            r3 = r1
        L56:
            java.util.LinkedHashMap r4 = r8.f466s
            int r5 = r4.size()
            java.util.LinkedHashMap r6 = r9.f466s
            int r7 = r6.size()
            if (r5 != r7) goto L9e
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.String r5 = "<this>"
            C3.l.f(r4, r5)
            java.util.Iterator r4 = r4.iterator()
        L73:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L9c
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r7 = r5.getKey()
            boolean r7 = r6.containsKey(r7)
            if (r7 == 0) goto L9e
            java.lang.Object r7 = r5.getKey()
            java.lang.Object r7 = r6.get(r7)
            java.lang.Object r5 = r5.getValue()
            boolean r5 = C3.l.a(r7, r5)
            if (r5 == 0) goto L9e
            goto L73
        L9c:
            r4 = r0
            goto L9f
        L9e:
            r4 = r1
        L9f:
            int r5 = r8.f467t
            int r6 = r9.f467t
            if (r5 != r6) goto Lb6
            java.lang.String r5 = r8.f468u
            java.lang.String r9 = r9.f468u
            boolean r9 = C3.l.a(r5, r9)
            if (r9 == 0) goto Lb6
            if (r2 == 0) goto Lb6
            if (r3 == 0) goto Lb6
            if (r4 == 0) goto Lb6
            goto Lb7
        Lb6:
            r0 = r1
        Lb7:
            return r0
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.F.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i5 = this.f467t * 31;
        String str = this.f468u;
        int hashCode = i5 + (str != null ? str.hashCode() : 0);
        Iterator it = this.f464q.iterator();
        while (it.hasNext()) {
            int i6 = hashCode * 31;
            String str2 = ((B) it.next()).f437a;
            hashCode = (i6 + (str2 != null ? str2.hashCode() : 0)) * 961;
        }
        C0994H c0994h = this.f465r;
        C3.l.f(c0994h, "<this>");
        if (c0994h.f() > 0) {
            AbstractC0703a.p(c0994h.g(0));
            throw null;
        }
        LinkedHashMap linkedHashMap = this.f466s;
        for (String str3 : linkedHashMap.keySet()) {
            int a5 = B1.s.a(hashCode * 31, 31, str3);
            Object obj = linkedHashMap.get(str3);
            hashCode = a5 + (obj != null ? obj.hashCode() : 0);
        }
        return hashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append("0x");
        sb.append(Integer.toHexString(this.f467t));
        sb.append(")");
        String str = this.f468u;
        if (str != null && !K3.o.u0(str)) {
            sb.append(" route=");
            sb.append(this.f468u);
        }
        if (this.f463p != null) {
            sb.append(" label=");
            sb.append(this.f463p);
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "sb.toString()");
        return sb2;
    }
}
