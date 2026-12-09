package R3;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;
import u3.AbstractC1540a;

/* renamed from: R3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0463c {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1488d[] f6958a = new InterfaceC1488d[0];

    /* renamed from: b, reason: collision with root package name */
    public static final Q1.n f6959b = new Q1.n("NULL", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final Q1.n f6960c = new Q1.n("UNINITIALIZED", 1);

    public static final Object a(InterfaceC1493i interfaceC1493i, Object obj, Object obj2, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        Object invoke;
        Object n5 = S3.a.n(interfaceC1493i, obj2);
        try {
            C c5 = new C(interfaceC1488d, interfaceC1493i);
            if (eVar instanceof AbstractC1540a) {
                C3.z.d(2, eVar);
                invoke = eVar.invoke(obj, c5);
            } else {
                invoke = e4.l.S(eVar, obj, c5);
            }
            S3.a.i(interfaceC1493i, n5);
            if (invoke == t3.a.f14864n) {
                C3.l.f(interfaceC1488d, "frame");
            }
            return invoke;
        } catch (Throwable th) {
            S3.a.i(interfaceC1493i, n5);
            throw th;
        }
    }
}
