package Y3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f7860a;

    /* renamed from: b, reason: collision with root package name */
    public List f7861b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f7862c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f7863d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f7864e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f7865f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f7866g;

    public a(String str) {
        C3.l.f(str, "serialName");
        this.f7860a = str;
        this.f7861b = C1314v.f13647n;
        this.f7862c = new ArrayList();
        this.f7863d = new HashSet();
        this.f7864e = new ArrayList();
        this.f7865f = new ArrayList();
        this.f7866g = new ArrayList();
    }

    public static void a(a aVar, String str, g gVar) {
        C1314v c1314v = C1314v.f13647n;
        aVar.getClass();
        C3.l.f(gVar, "descriptor");
        if (aVar.f7863d.add(str)) {
            aVar.f7862c.add(str);
            aVar.f7864e.add(gVar);
            aVar.f7865f.add(c1314v);
            aVar.f7866g.add(false);
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + str + "' is already registered in " + aVar.f7860a).toString());
    }
}
