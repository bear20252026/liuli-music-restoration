package x;

import s.C1415b;
import s.EnumC1418c0;
import w0.AbstractC1629X;
import w0.AbstractC1638h;
import x0.C1732g;
import x0.InterfaceC1730e;

/* renamed from: x.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1715p implements InterfaceC1730e {

    /* renamed from: g, reason: collision with root package name */
    public static final C1713n f16629g = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1716q f16630b;

    /* renamed from: c, reason: collision with root package name */
    public final C1415b f16631c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16632d;

    /* renamed from: e, reason: collision with root package name */
    public final T0.k f16633e;

    /* renamed from: f, reason: collision with root package name */
    public final EnumC1418c0 f16634f;

    public C1715p(InterfaceC1716q interfaceC1716q, C1415b c1415b, boolean z4, T0.k kVar, EnumC1418c0 enumC1418c0) {
        this.f16630b = interfaceC1716q;
        this.f16631c = c1415b;
        this.f16632d = z4;
        this.f16633e = kVar;
        this.f16634f = enumC1418c0;
    }

    @Override // x0.InterfaceC1730e
    public final C1732g getKey() {
        return AbstractC1638h.f16071a;
    }

    @Override // x0.InterfaceC1730e
    public final Object getValue() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x002e, code lost:
    
        if (r3 == s.EnumC1418c0.f14418n) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r3 == s.EnumC1418c0.f14419o) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(x.C1712m r5, int r6) {
        /*
            r4 = this;
            r0 = 5
            boolean r0 = w0.AbstractC1629X.f(r6, r0)
            r1 = 1
            if (r0 == 0) goto La
            r0 = r1
            goto Lf
        La:
            r0 = 6
            boolean r0 = w0.AbstractC1629X.f(r6, r0)
        Lf:
            r2 = 0
            s.c0 r3 = r4.f16634f
            if (r0 == 0) goto L1c
            s.c0 r0 = s.EnumC1418c0.f14419o
            if (r3 != r0) goto L1a
        L18:
            r0 = r1
            goto L41
        L1a:
            r0 = r2
            goto L41
        L1c:
            r0 = 3
            boolean r0 = w0.AbstractC1629X.f(r6, r0)
            if (r0 == 0) goto L25
            r0 = r1
            goto L2a
        L25:
            r0 = 4
            boolean r0 = w0.AbstractC1629X.f(r6, r0)
        L2a:
            if (r0 == 0) goto L31
            s.c0 r0 = s.EnumC1418c0.f14418n
            if (r3 != r0) goto L1a
            goto L18
        L31:
            boolean r0 = w0.AbstractC1629X.f(r6, r1)
            if (r0 == 0) goto L39
            r0 = r1
            goto L3e
        L39:
            r0 = 2
            boolean r0 = w0.AbstractC1629X.f(r6, r0)
        L3e:
            if (r0 == 0) goto L5d
            goto L1a
        L41:
            if (r0 == 0) goto L44
            return r2
        L44:
            boolean r6 = r4.k(r6)
            if (r6 == 0) goto L58
            int r5 = r5.f16625b
            x.q r6 = r4.f16630b
            int r6 = r6.a()
            int r6 = r6 - r1
            if (r5 >= r6) goto L56
            goto L5c
        L56:
            r1 = r2
            goto L5c
        L58:
            int r5 = r5.f16624a
            if (r5 <= 0) goto L56
        L5c:
            return r1
        L5d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Lazy list does not support beyond bounds layout for the specified direction"
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: x.C1715p.j(x.m, int):boolean");
    }

    public final boolean k(int i5) {
        if (!AbstractC1629X.f(i5, 1)) {
            if (AbstractC1629X.f(i5, 2)) {
                return true;
            }
            boolean f5 = AbstractC1629X.f(i5, 5);
            boolean z4 = this.f16632d;
            if (!f5) {
                if (!AbstractC1629X.f(i5, 6)) {
                    boolean f6 = AbstractC1629X.f(i5, 3);
                    T0.k kVar = this.f16633e;
                    if (f6) {
                        int ordinal = kVar.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                throw new RuntimeException();
                            }
                            if (!z4) {
                                return true;
                            }
                        }
                    } else {
                        if (!AbstractC1629X.f(i5, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                        }
                        int ordinal2 = kVar.ordinal();
                        if (ordinal2 != 0) {
                            if (ordinal2 != 1) {
                                throw new RuntimeException();
                            }
                        } else if (!z4) {
                            return true;
                        }
                    }
                } else if (!z4) {
                    return true;
                }
            }
            return z4;
        }
        return false;
    }
}
