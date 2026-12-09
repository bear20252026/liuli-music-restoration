package e4;

import h1.C0792h;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1308p;
import p3.C1314v;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9426a;

    /* renamed from: b, reason: collision with root package name */
    public int f9427b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f9428c;

    /* renamed from: d, reason: collision with root package name */
    public Object f9429d;

    /* renamed from: e, reason: collision with root package name */
    public Object f9430e;

    /* renamed from: f, reason: collision with root package name */
    public Object f9431f;

    /* renamed from: g, reason: collision with root package name */
    public Object f9432g;

    /* renamed from: h, reason: collision with root package name */
    public Object f9433h;

    /* renamed from: i, reason: collision with root package name */
    public List f9434i;

    public r(C0689a c0689a, C0792h c0792h, InterfaceC0694f interfaceC0694f, C0690b c0690b) {
        List l5;
        this.f9426a = 1;
        C3.l.f(c0689a, "address");
        C3.l.f(c0792h, "routeDatabase");
        C3.l.f(interfaceC0694f, "call");
        C3.l.f(c0690b, "eventListener");
        this.f9429d = c0689a;
        this.f9430e = c0792h;
        this.f9431f = interfaceC0694f;
        this.f9432g = c0690b;
        C1314v c1314v = C1314v.f13647n;
        this.f9433h = c1314v;
        this.f9434i = c1314v;
        this.f9428c = new ArrayList();
        s sVar = c0689a.f9352h;
        C3.l.f(sVar, "url");
        URI g5 = sVar.g();
        if (g5.getHost() == null) {
            l5 = f4.b.l(Proxy.NO_PROXY);
        } else {
            List<Proxy> select = c0689a.f9351g.select(g5);
            if (select != null && !select.isEmpty()) {
                l5 = f4.b.x(select);
            } else {
                l5 = f4.b.l(Proxy.NO_PROXY);
            }
        }
        this.f9433h = l5;
        this.f9427b = 0;
    }

    public s a() {
        ArrayList arrayList;
        String str = (String) this.f9429d;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String f5 = C0690b.f((String) this.f9430e, 0, 0, false, 7);
        String f6 = C0690b.f((String) this.f9431f, 0, 0, false, 7);
        String str2 = (String) this.f9432g;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int b5 = b();
        ArrayList arrayList2 = this.f9428c;
        ArrayList arrayList3 = new ArrayList(AbstractC1308p.c0(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C0690b.f((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = (ArrayList) this.f9434i;
        if (arrayList4 != null) {
            arrayList = new ArrayList(AbstractC1308p.c0(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? C0690b.f(str3, 0, 0, true, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = (String) this.f9433h;
        return new s(str, f5, f6, str2, b5, arrayList3, arrayList, str4 != null ? C0690b.f(str4, 0, 0, false, 7) : null, toString());
    }

    public int b() {
        int i5 = this.f9427b;
        if (i5 != -1) {
            return i5;
        }
        String str = (String) this.f9429d;
        C3.l.c(str);
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public boolean c() {
        return (this.f9427b < ((List) this.f9433h).size()) || (this.f9428c.isEmpty() ^ true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0291, code lost:
    
        if (r1 < 65536) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0079, code lost:
    
        if (r7 == ':') goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x025a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014c  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(e4.s r34, java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 1135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.r.d(e4.s, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a9, code lost:
    
        if (r1 != r3) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.r.toString():java.lang.String");
    }

    public r() {
        this.f9426a = 0;
        this.f9430e = "";
        this.f9431f = "";
        this.f9427b = -1;
        ArrayList arrayList = new ArrayList();
        this.f9428c = arrayList;
        arrayList.add("");
    }
}
