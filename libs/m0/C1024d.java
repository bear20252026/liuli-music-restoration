package m0;

import g0.C0743u;
import g0.U;
import java.util.ArrayList;

/* renamed from: m0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1024d {

    /* renamed from: a, reason: collision with root package name */
    public final String f11728a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11729b;

    /* renamed from: c, reason: collision with root package name */
    public final float f11730c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11731d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11732e;

    /* renamed from: f, reason: collision with root package name */
    public final long f11733f;

    /* renamed from: g, reason: collision with root package name */
    public final int f11734g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f11735h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f11736i;

    /* renamed from: j, reason: collision with root package name */
    public final C1023c f11737j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11738k;

    public C1024d(String str, float f5, float f6, float f7, float f8, long j5, int i5, boolean z4, int i6) {
        String str2 = (i6 & 1) != 0 ? "" : str;
        long j6 = (i6 & 32) != 0 ? C0743u.f9687g : j5;
        int i7 = (i6 & 64) != 0 ? 5 : i5;
        this.f11728a = str2;
        this.f11729b = f5;
        this.f11730c = f6;
        this.f11731d = f7;
        this.f11732e = f8;
        this.f11733f = j6;
        this.f11734g = i7;
        this.f11735h = z4;
        ArrayList arrayList = new ArrayList();
        this.f11736i = arrayList;
        C1023c c1023c = new C1023c(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.f11737j = c1023c;
        arrayList.add(c1023c);
    }

    public static void a(C1024d c1024d, ArrayList arrayList, U u4) {
        c1024d.c();
        ((C1023c) c1024d.f11736i.get(r0.size() - 1)).f11727j.add(new C1020I("", arrayList, 0, u4, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final C1025e b() {
        c();
        while (true) {
            ArrayList arrayList = this.f11736i;
            if (arrayList.size() <= 1) {
                C1023c c1023c = this.f11737j;
                C1025e c1025e = new C1025e(this.f11728a, this.f11729b, this.f11730c, this.f11731d, this.f11732e, new C1016E(c1023c.f11718a, c1023c.f11719b, c1023c.f11720c, c1023c.f11721d, c1023c.f11722e, c1023c.f11723f, c1023c.f11724g, c1023c.f11725h, c1023c.f11726i, c1023c.f11727j), this.f11733f, this.f11734g, this.f11735h);
                this.f11738k = true;
                return c1025e;
            }
            c();
            C1023c c1023c2 = (C1023c) arrayList.remove(arrayList.size() - 1);
            ((C1023c) arrayList.get(arrayList.size() - 1)).f11727j.add(new C1016E(c1023c2.f11718a, c1023c2.f11719b, c1023c2.f11720c, c1023c2.f11721d, c1023c2.f11722e, c1023c2.f11723f, c1023c2.f11724g, c1023c2.f11725h, c1023c2.f11726i, c1023c2.f11727j));
        }
    }

    public final void c() {
        if (!this.f11738k) {
            return;
        }
        e3.d.Y("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    }
}
