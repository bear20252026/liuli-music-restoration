package i4;

import I1.A;
import e4.C0689a;
import e4.C0690b;
import e4.F;
import e4.r;
import e4.s;
import java.io.IOException;
import l4.C;
import l4.C0984a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final k f10157a;

    /* renamed from: b, reason: collision with root package name */
    public final C0689a f10158b;

    /* renamed from: c, reason: collision with root package name */
    public final h f10159c;

    /* renamed from: d, reason: collision with root package name */
    public final C0690b f10160d;

    /* renamed from: e, reason: collision with root package name */
    public A f10161e;

    /* renamed from: f, reason: collision with root package name */
    public r f10162f;

    /* renamed from: g, reason: collision with root package name */
    public int f10163g;

    /* renamed from: h, reason: collision with root package name */
    public int f10164h;

    /* renamed from: i, reason: collision with root package name */
    public int f10165i;

    /* renamed from: j, reason: collision with root package name */
    public F f10166j;

    public d(k kVar, C0689a c0689a, h hVar) {
        C0690b c0690b = C0690b.f9358d;
        C3.l.f(kVar, "connectionPool");
        C3.l.f(hVar, "call");
        this.f10157a = kVar;
        this.f10158b = c0689a;
        this.f10159c = hVar;
        this.f10160d = c0690b;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x035d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final i4.j a(int r14, int r15, int r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.d.a(int, int, int, boolean, boolean):i4.j");
    }

    public final boolean b(s sVar) {
        C3.l.f(sVar, "url");
        s sVar2 = this.f10158b.f9352h;
        return sVar.f9440e == sVar2.f9440e && C3.l.a(sVar.f9439d, sVar2.f9439d);
    }

    public final void c(IOException iOException) {
        C3.l.f(iOException, "e");
        this.f10166j = null;
        if ((iOException instanceof C) && ((C) iOException).f11400n == 8) {
            this.f10163g++;
        } else if (iOException instanceof C0984a) {
            this.f10164h++;
        } else {
            this.f10165i++;
        }
    }
}
