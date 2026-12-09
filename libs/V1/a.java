package V1;

import Q1.C0432d;
import Q1.C0433e;
import Q1.C0439k;
import Q1.InterfaceC0434f;
import Q1.InterfaceC0436h;
import Q1.s;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final C0432d f7331a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0436h f7332b;

    /* renamed from: c, reason: collision with root package name */
    public C0433e f7333c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7334d;

    public a(InterfaceC0434f interfaceC0434f, InterfaceC0436h interfaceC0436h, long j5, long j6, long j7, long j8, long j9, int i5) {
        this.f7332b = interfaceC0436h;
        this.f7334d = i5;
        this.f7331a = new C0432d(interfaceC0434f, j5, j6, j7, j8, j9);
    }

    public static int a(byte[] bArr, int i5) {
        return (bArr[i5 + 3] & 255) | ((bArr[i5] & 255) << 24) | ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5 + 2] & 255) << 8);
    }

    public static int c(C0439k c0439k, long j5, s sVar) {
        if (j5 == c0439k.f6622q) {
            return 0;
        }
        sVar.f6637a = j5;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cf, code lost:
    
        return c(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(Q1.C0439k r28, Q1.s r29) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.a.b(Q1.k, Q1.s):int");
    }

    public final void d(long j5) {
        C0433e c0433e = this.f7333c;
        if (c0433e == null || c0433e.f6594a != j5) {
            C0432d c0432d = this.f7331a;
            this.f7333c = new C0433e(j5, c0432d.f6587a.p(j5), c0432d.f6590d, c0432d.f6591e, c0432d.f6592f, c0432d.f6593g);
        }
    }
}
