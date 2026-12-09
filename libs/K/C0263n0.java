package K;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import p3.C1314v;

/* renamed from: K.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0263n0 extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4064o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f4065p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0263n0(B3.a aVar, int i5) {
        super(0);
        this.f4064o = i5;
        this.f4065p = aVar;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f4064o) {
            case 0:
                this.f4065p.a();
                return Boolean.TRUE;
            case 1:
                this.f4065p.a();
                return Boolean.TRUE;
            case 2:
                return Float.valueOf(m4.d.p(((Number) this.f4065p.a()).floatValue(), 0.0f, 1.0f));
            case 3:
                return Float.valueOf(m4.d.p(((Number) this.f4065p.a()).floatValue(), 0.0f, 1.0f));
            case 4:
                return this.f4065p.a();
            default:
                try {
                    return (List) this.f4065p.a();
                } catch (SSLPeerUnverifiedException unused) {
                    return C1314v.f13647n;
                }
        }
    }
}
