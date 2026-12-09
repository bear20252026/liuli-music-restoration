package e4;

import java.util.regex.Pattern;
import r4.InterfaceC1394j;

/* loaded from: classes.dex */
public final class E extends M2.n {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9331n;

    /* renamed from: o, reason: collision with root package name */
    public final long f9332o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC1394j f9333p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f9334q;

    public /* synthetic */ E(Object obj, long j5, InterfaceC1394j interfaceC1394j, int i5) {
        this.f9331n = i5;
        this.f9334q = obj;
        this.f9332o = j5;
        this.f9333p = interfaceC1394j;
    }

    @Override // M2.n
    public final long c() {
        switch (this.f9331n) {
            case 0:
                return this.f9332o;
            default:
                return this.f9332o;
        }
    }

    @Override // M2.n
    public final v f() {
        Object obj = this.f9334q;
        switch (this.f9331n) {
            case 0:
                return (v) obj;
            default:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = v.f9445c;
                try {
                    return e3.d.M(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
        }
    }

    @Override // M2.n
    public final InterfaceC1394j i() {
        switch (this.f9331n) {
            case 0:
                return this.f9333p;
            default:
                return this.f9333p;
        }
    }
}
