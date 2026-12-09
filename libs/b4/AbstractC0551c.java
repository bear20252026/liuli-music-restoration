package b4;

import A2.C0032v;
import d.F;
import p3.C1303k;

/* renamed from: b4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0551c {

    /* renamed from: d, reason: collision with root package name */
    public static final C0550b f8696d = new AbstractC0551c(new k(false, false, false, false, false, true, "    ", false, false, "type", false, true, false, false, false, EnumC0549a.f8694o), d4.a.f9175a);

    /* renamed from: a, reason: collision with root package name */
    public final k f8697a;

    /* renamed from: b, reason: collision with root package name */
    public final F f8698b;

    /* renamed from: c, reason: collision with root package name */
    public final C0032v f8699c = new C0032v(28);

    public AbstractC0551c(k kVar, F f5) {
        this.f8697a = kVar;
        this.f8698b = f5;
    }

    public final Object a(String str, W3.a aVar) {
        C3.l.f(aVar, "deserializer");
        C3.l.f(str, "string");
        C3.l.f(this, "json");
        C3.l.f(str, "source");
        c4.u uVar = !this.f8697a.f8738o ? new c4.u(str) : new c4.u(str);
        Object u4 = new c4.r(this, c4.x.f8991p, uVar, aVar.getDescriptor(), null).u(aVar);
        if (uVar.g() == 10) {
            return u4;
        }
        c4.u.q(uVar, "Expected EOF after parsing, but had " + ((String) uVar.f8987r).charAt(uVar.f8984o - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String b(W3.a aVar, Object obj) {
        char[] cArr;
        C3.l.f(aVar, "serializer");
        I1.A a5 = new I1.A(5);
        c4.b bVar = c4.b.f8934c;
        synchronized (bVar) {
            C1303k c1303k = bVar.f8935a;
            cArr = null;
            char[] cArr2 = (char[]) (c1303k.isEmpty() ? null : c1303k.q());
            if (cArr2 != null) {
                bVar.f8936b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        a5.f3101p = cArr;
        try {
            c4.m.g(this, a5, aVar, obj);
            return a5.toString();
        } finally {
            a5.p();
        }
    }
}
