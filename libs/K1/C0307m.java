package K1;

import A1.InterfaceC0006g;
import D1.C0129n;
import N.C0346d;
import N.C0349e0;
import android.content.Context;
import f1.AbstractC0703a;
import java.lang.reflect.GenericDeclaration;
import java.util.HashMap;
import x.C1682C;

/* renamed from: K1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0307m {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4576a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4577b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4578c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4579d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4580e;

    /* renamed from: f, reason: collision with root package name */
    public Object f4581f;

    public C0307m(int i5, float f5, y.D d5) {
        this.f4577b = d5;
        this.f4578c = C0346d.O(i5);
        this.f4579d = C0346d.N(f5);
        this.f4581f = new C1682C(i5);
    }

    public float a() {
        return ((C0349e0) this.f4579d).j();
    }

    public InterfaceC0319z b(int i5) {
        HashMap hashMap = (HashMap) this.f4579d;
        InterfaceC0319z interfaceC0319z = (InterfaceC0319z) hashMap.get(Integer.valueOf(i5));
        if (interfaceC0319z != null) {
            return interfaceC0319z;
        }
        InterfaceC0319z interfaceC0319z2 = (InterfaceC0319z) c(i5).get();
        interfaceC0319z2.c((d.F) ((n2.k) this.f4581f));
        interfaceC0319z2.d(this.f4576a);
        hashMap.put(Integer.valueOf(i5), interfaceC0319z2);
        return interfaceC0319z2;
    }

    public b3.i c(int i5) {
        b3.i iVar;
        final int i6 = 3;
        final int i7 = 1;
        final int i8 = 2;
        HashMap hashMap = (HashMap) this.f4578c;
        b3.i iVar2 = (b3.i) hashMap.get(Integer.valueOf(i5));
        if (iVar2 != null) {
            return iVar2;
        }
        final InterfaceC0006g interfaceC0006g = (InterfaceC0006g) this.f4580e;
        interfaceC0006g.getClass();
        if (i5 == 0) {
            final GenericDeclaration asSubclass = Class.forName("androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(InterfaceC0319z.class);
            final int i9 = 0;
            iVar = new b3.i() { // from class: K1.l
                @Override // b3.i
                public final Object get() {
                    switch (i9) {
                        case 0:
                            return C0309o.a((Class) asSubclass, interfaceC0006g);
                        case 1:
                            return C0309o.a((Class) asSubclass, interfaceC0006g);
                        case 2:
                            return C0309o.a((Class) asSubclass, interfaceC0006g);
                        default:
                            return new P(interfaceC0006g, (Q1.r) ((C0307m) asSubclass).f4577b);
                    }
                }
            };
        } else if (i5 == 1) {
            final GenericDeclaration asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC0319z.class);
            iVar = new b3.i() { // from class: K1.l
                @Override // b3.i
                public final Object get() {
                    switch (i7) {
                        case 0:
                            return C0309o.a((Class) asSubclass2, interfaceC0006g);
                        case 1:
                            return C0309o.a((Class) asSubclass2, interfaceC0006g);
                        case 2:
                            return C0309o.a((Class) asSubclass2, interfaceC0006g);
                        default:
                            return new P(interfaceC0006g, (Q1.r) ((C0307m) asSubclass2).f4577b);
                    }
                }
            };
        } else if (i5 == 2) {
            final GenericDeclaration asSubclass3 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(InterfaceC0319z.class);
            iVar = new b3.i() { // from class: K1.l
                @Override // b3.i
                public final Object get() {
                    switch (i8) {
                        case 0:
                            return C0309o.a((Class) asSubclass3, interfaceC0006g);
                        case 1:
                            return C0309o.a((Class) asSubclass3, interfaceC0006g);
                        case 2:
                            return C0309o.a((Class) asSubclass3, interfaceC0006g);
                        default:
                            return new P(interfaceC0006g, (Q1.r) ((C0307m) asSubclass3).f4577b);
                    }
                }
            };
        } else if (i5 == 3) {
            iVar = new C0129n(i8, Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC0319z.class));
        } else {
            if (i5 != 4) {
                throw new IllegalArgumentException(AbstractC0703a.g("Unrecognized contentType: ", i5));
            }
            iVar = new b3.i() { // from class: K1.l
                @Override // b3.i
                public final Object get() {
                    switch (i6) {
                        case 0:
                            return C0309o.a((Class) this, interfaceC0006g);
                        case 1:
                            return C0309o.a((Class) this, interfaceC0006g);
                        case 2:
                            return C0309o.a((Class) this, interfaceC0006g);
                        default:
                            return new P(interfaceC0006g, (Q1.r) ((C0307m) this).f4577b);
                    }
                }
            };
        }
        hashMap.put(Integer.valueOf(i5), iVar);
        return iVar;
    }

    public C0307m(Context context, O1.p pVar) {
        this.f4577b = context.getApplicationContext();
        this.f4578c = pVar;
        this.f4581f = x1.t.f16712a;
    }

    public C0307m(Q1.l lVar, d.F f5) {
        this.f4577b = lVar;
        this.f4581f = f5;
        this.f4578c = new HashMap();
        this.f4579d = new HashMap();
        this.f4576a = true;
    }
}
