package Q1;

import G.C0188q;
import K1.C0308n;
import N.C0367n0;
import android.net.Uri;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import j2.C0849d;
import java.util.ArrayList;
import java.util.HashMap;
import k2.C0887j;
import v.AbstractC1557c;
import w2.C1666E;
import w2.C1670a;
import w2.C1672c;
import w2.C1673d;

/* loaded from: classes.dex */
public final class l implements r {

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f6626r = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* renamed from: s, reason: collision with root package name */
    public static final E.v f6627s = new E.v(new C0188q(15));

    /* renamed from: t, reason: collision with root package name */
    public static final E.v f6628t = new E.v(new C0188q(16));

    /* renamed from: n, reason: collision with root package name */
    public f0 f6629n;

    /* renamed from: q, reason: collision with root package name */
    public int f6632q;

    /* renamed from: p, reason: collision with root package name */
    public n2.k f6631p = new d.F(17);

    /* renamed from: o, reason: collision with root package name */
    public boolean f6630o = true;

    public final void a(int i5, ArrayList arrayList) {
        switch (i5) {
            case 0:
                arrayList.add(new C1670a());
                return;
            case 1:
                arrayList.add(new C1672c());
                return;
            case 2:
                arrayList.add(new C1673d());
                return;
            case 3:
                arrayList.add(new R1.a());
                return;
            case 4:
                o s5 = f6627s.s(0);
                if (s5 != null) {
                    arrayList.add(s5);
                    return;
                } else {
                    arrayList.add(new V1.b());
                    return;
                }
            case AbstractC1557c.f15657f /* 5 */:
                arrayList.add(new W1.b());
                return;
            case AbstractC1557c.f15655d /* 6 */:
                arrayList.add(new i2.d(this.f6630o ? 0 : 2, this.f6631p));
                return;
            case 7:
                arrayList.add(new C0849d());
                return;
            case 8:
                arrayList.add(new C0887j(this.f6630o ? 0 : 32, this.f6631p));
                arrayList.add(new k2.m(this.f6630o ? 0 : 16, this.f6631p));
                return;
            case AbstractC1557c.f15654c /* 9 */:
                arrayList.add(new Object());
                return;
            case AbstractC1557c.f15656e /* 10 */:
                arrayList.add(new w2.z());
                return;
            case 11:
                if (this.f6629n == null) {
                    C0580I c0580i = AbstractC0582K.f8806o;
                    this.f6629n = f0.f8859r;
                }
                arrayList.add(new C1666E(!this.f6630o ? 1 : 0, this.f6631p, new x1.w(0L), new C0367n0(this.f6629n)));
                return;
            case 12:
                arrayList.add(new x2.d());
                return;
            case 13:
            default:
                return;
            case 14:
                arrayList.add(new C0308n(this.f6632q));
                return;
            case 15:
                o s6 = f6628t.s(new Object[0]);
                if (s6 != null) {
                    arrayList.add(s6);
                    return;
                }
                return;
            case 16:
                arrayList.add(new S1.b(!this.f6630o ? 1 : 0, this.f6631p));
                return;
            case 17:
                arrayList.add(new U1.a(1));
                return;
            case 18:
                arrayList.add(new T1.a(2));
                return;
            case 19:
                arrayList.add(new U1.a(0));
                return;
            case 20:
                arrayList.add(new T1.a(1));
                return;
            case 21:
                arrayList.add(new T1.a(0));
                return;
        }
    }

    @Override // Q1.r
    public final void c(d.F f5) {
        synchronized (this) {
            this.f6631p = f5;
        }
    }

    @Override // Q1.r
    public final synchronized o[] e() {
        return j(Uri.EMPTY, new HashMap());
    }

    @Override // Q1.r
    public final void i(boolean z4) {
        synchronized (this) {
            this.f6630o = z4;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0231 A[Catch: all -> 0x024e, TRY_ENTER, TryCatch #0 {all -> 0x024e, blocks: (B:4:0x001f, B:6:0x0032, B:9:0x0039, B:13:0x0231, B:14:0x0234, B:17:0x023c, B:20:0x0242, B:23:0x0248, B:25:0x024b, B:29:0x0250, B:30:0x0256, B:32:0x025c, B:34:0x0266, B:36:0x026e, B:38:0x0276, B:40:0x027e, B:42:0x0286, B:44:0x028e, B:45:0x0296, B:52:0x0046), top: B:3:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x023a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0242 A[Catch: all -> 0x024e, TryCatch #0 {all -> 0x024e, blocks: (B:4:0x001f, B:6:0x0032, B:9:0x0039, B:13:0x0231, B:14:0x0234, B:17:0x023c, B:20:0x0242, B:23:0x0248, B:25:0x024b, B:29:0x0250, B:30:0x0256, B:32:0x025c, B:34:0x0266, B:36:0x026e, B:38:0x0276, B:40:0x027e, B:42:0x0286, B:44:0x028e, B:45:0x0296, B:52:0x0046), top: B:3:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x025c A[Catch: all -> 0x024e, TryCatch #0 {all -> 0x024e, blocks: (B:4:0x001f, B:6:0x0032, B:9:0x0039, B:13:0x0231, B:14:0x0234, B:17:0x023c, B:20:0x0242, B:23:0x0248, B:25:0x024b, B:29:0x0250, B:30:0x0256, B:32:0x025c, B:34:0x0266, B:36:0x026e, B:38:0x0276, B:40:0x027e, B:42:0x0286, B:44:0x028e, B:45:0x0296, B:52:0x0046), top: B:3:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0046 A[Catch: all -> 0x024e, TRY_LEAVE, TryCatch #0 {all -> 0x024e, blocks: (B:4:0x001f, B:6:0x0032, B:9:0x0039, B:13:0x0231, B:14:0x0234, B:17:0x023c, B:20:0x0242, B:23:0x0248, B:25:0x024b, B:29:0x0250, B:30:0x0256, B:32:0x025c, B:34:0x0266, B:36:0x026e, B:38:0x0276, B:40:0x027e, B:42:0x0286, B:44:0x028e, B:45:0x0296, B:52:0x0046), top: B:3:0x001f }] */
    @Override // Q1.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized Q1.o[] j(android.net.Uri r22, java.util.Map r23) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.l.j(android.net.Uri, java.util.Map):Q1.o[]");
    }
}
