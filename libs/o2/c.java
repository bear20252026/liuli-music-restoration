package o2;

import N.C0367n0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n2.AbstractC1155j;
import w1.C1658b;
import x1.r;

/* loaded from: classes.dex */
public final class c extends h {

    /* renamed from: i, reason: collision with root package name */
    public final int f13063i;

    /* renamed from: j, reason: collision with root package name */
    public final int f13064j;

    /* renamed from: k, reason: collision with root package name */
    public final int f13065k;

    /* renamed from: o, reason: collision with root package name */
    public List f13069o;

    /* renamed from: p, reason: collision with root package name */
    public List f13070p;

    /* renamed from: q, reason: collision with root package name */
    public int f13071q;

    /* renamed from: r, reason: collision with root package name */
    public int f13072r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f13073s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13074t;

    /* renamed from: u, reason: collision with root package name */
    public byte f13075u;

    /* renamed from: v, reason: collision with root package name */
    public byte f13076v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f13078x;

    /* renamed from: y, reason: collision with root package name */
    public long f13079y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f13061z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f13054A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f13055B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f13056C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f13057D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f13058E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: F, reason: collision with root package name */
    public static final int[] f13059F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: G, reason: collision with root package name */
    public static final boolean[] f13060G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: h, reason: collision with root package name */
    public final r f13062h = new r();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f13067m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public b f13068n = new b(0, 4);

    /* renamed from: w, reason: collision with root package name */
    public int f13077w = 0;

    /* renamed from: l, reason: collision with root package name */
    public final long f13066l = 16000000;

    public c(String str, int i5) {
        this.f13063i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i5 == 1) {
            this.f13065k = 0;
            this.f13064j = 0;
        } else if (i5 == 2) {
            this.f13065k = 1;
            this.f13064j = 0;
        } else if (i5 == 3) {
            this.f13065k = 0;
            this.f13064j = 1;
        } else if (i5 != 4) {
            x1.c.x("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f13065k = 0;
            this.f13064j = 0;
        } else {
            this.f13065k = 1;
            this.f13064j = 1;
        }
        m(0);
        l();
        this.f13078x = true;
        this.f13079y = -9223372036854775807L;
    }

    @Override // o2.h, C1.d
    public final void a() {
    }

    @Override // o2.h, C1.d
    public final void flush() {
        super.flush();
        this.f13069o = null;
        this.f13070p = null;
        m(0);
        this.f13072r = 4;
        this.f13068n.f13053h = 4;
        l();
        this.f13073s = false;
        this.f13074t = false;
        this.f13075u = (byte) 0;
        this.f13076v = (byte) 0;
        this.f13077w = 0;
        this.f13078x = true;
        this.f13079y = -9223372036854775807L;
    }

    @Override // o2.h
    public final C0367n0 g() {
        List list = this.f13069o;
        this.f13070p = list;
        list.getClass();
        return new C0367n0(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:125:0x01c5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:160:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085 A[SYNTHETIC] */
    @Override // o2.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(o2.g r15) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.c.h(o2.g):void");
    }

    @Override // o2.h, C1.d
    /* renamed from: i */
    public final AbstractC1155j e() {
        AbstractC1155j abstractC1155j;
        AbstractC1155j e5 = super.e();
        if (e5 != null) {
            return e5;
        }
        long j5 = this.f13066l;
        if (j5 == -9223372036854775807L) {
            return null;
        }
        long j6 = this.f13079y;
        if (j6 == -9223372036854775807L || this.f13129e - j6 < j5 || (abstractC1155j = (AbstractC1155j) this.f13126b.pollFirst()) == null) {
            return null;
        }
        this.f13069o = Collections.emptyList();
        this.f13079y = -9223372036854775807L;
        C0367n0 g5 = g();
        long j7 = this.f13129e;
        abstractC1155j.f1148p = j7;
        abstractC1155j.f12741r = g5;
        abstractC1155j.f12742s = j7;
        return abstractC1155j;
    }

    @Override // o2.h
    public final boolean j() {
        return this.f13069o != this.f13070p;
    }

    public final ArrayList k() {
        ArrayList arrayList = this.f13067m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i5 = 2;
        for (int i6 = 0; i6 < size; i6++) {
            C1658b c5 = ((b) arrayList.get(i6)).c(Integer.MIN_VALUE);
            arrayList2.add(c5);
            if (c5 != null) {
                i5 = Math.min(i5, c5.f16149i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            C1658b c1658b = (C1658b) arrayList2.get(i7);
            if (c1658b != null) {
                if (c1658b.f16149i != i5) {
                    c1658b = ((b) arrayList.get(i7)).c(i5);
                    c1658b.getClass();
                }
                arrayList3.add(c1658b);
            }
        }
        return arrayList3;
    }

    public final void l() {
        b bVar = this.f13068n;
        bVar.f13052g = this.f13071q;
        bVar.f13046a.clear();
        bVar.f13047b.clear();
        bVar.f13048c.setLength(0);
        bVar.f13049d = 15;
        bVar.f13050e = 0;
        bVar.f13051f = 0;
        ArrayList arrayList = this.f13067m;
        arrayList.clear();
        arrayList.add(this.f13068n);
    }

    public final void m(int i5) {
        int i6 = this.f13071q;
        if (i6 == i5) {
            return;
        }
        this.f13071q = i5;
        if (i5 != 3) {
            l();
            if (i6 == 3 || i5 == 1 || i5 == 0) {
                this.f13069o = Collections.emptyList();
                return;
            }
            return;
        }
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f13067m;
            if (i7 >= arrayList.size()) {
                return;
            }
            ((b) arrayList.get(i7)).f13052g = i5;
            i7++;
        }
    }
}
