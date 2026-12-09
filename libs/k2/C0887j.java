package k2;

import B2.C;
import E.v;
import G.C0182k;
import Q1.G;
import Q1.I;
import android.util.SparseArray;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import f1.AbstractC0703a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import u1.C1525l;
import u1.C1526m;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import u1.N;
import x1.y;

/* renamed from: k2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0887j implements Q1.o {
    public static final byte[] H = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final C1530q I;

    /* renamed from: A, reason: collision with root package name */
    public int f10576A;

    /* renamed from: B, reason: collision with root package name */
    public int f10577B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f10578C;

    /* renamed from: D, reason: collision with root package name */
    public Q1.q f10579D;

    /* renamed from: E, reason: collision with root package name */
    public I[] f10580E;

    /* renamed from: F, reason: collision with root package name */
    public I[] f10581F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f10582G;

    /* renamed from: a, reason: collision with root package name */
    public final n2.k f10583a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10584b;

    /* renamed from: c, reason: collision with root package name */
    public final List f10585c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f10586d;

    /* renamed from: e, reason: collision with root package name */
    public final x1.r f10587e;

    /* renamed from: f, reason: collision with root package name */
    public final x1.r f10588f;

    /* renamed from: g, reason: collision with root package name */
    public final x1.r f10589g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f10590h;

    /* renamed from: i, reason: collision with root package name */
    public final x1.r f10591i;

    /* renamed from: j, reason: collision with root package name */
    public final v f10592j;

    /* renamed from: k, reason: collision with root package name */
    public final x1.r f10593k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayDeque f10594l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayDeque f10595m;

    /* renamed from: n, reason: collision with root package name */
    public f0 f10596n;

    /* renamed from: o, reason: collision with root package name */
    public int f10597o;

    /* renamed from: p, reason: collision with root package name */
    public int f10598p;

    /* renamed from: q, reason: collision with root package name */
    public long f10599q;

    /* renamed from: r, reason: collision with root package name */
    public int f10600r;

    /* renamed from: s, reason: collision with root package name */
    public x1.r f10601s;

    /* renamed from: t, reason: collision with root package name */
    public long f10602t;

    /* renamed from: u, reason: collision with root package name */
    public int f10603u;

    /* renamed from: v, reason: collision with root package name */
    public long f10604v;

    /* renamed from: w, reason: collision with root package name */
    public long f10605w;

    /* renamed from: x, reason: collision with root package name */
    public long f10606x;

    /* renamed from: y, reason: collision with root package name */
    public C0886i f10607y;

    /* renamed from: z, reason: collision with root package name */
    public int f10608z;

    static {
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i("application/x-emsg");
        I = c1529p.a();
    }

    public C0887j(int i5, n2.k kVar) {
        C0580I c0580i = AbstractC0582K.f8806o;
        f0 f0Var = f0.f8859r;
        this.f10583a = kVar;
        this.f10584b = i5;
        this.f10585c = Collections.unmodifiableList(f0Var);
        this.f10592j = new v(26);
        this.f10593k = new x1.r(16);
        this.f10587e = new x1.r(y1.g.f17262a);
        this.f10588f = new x1.r(5);
        this.f10589g = new x1.r();
        byte[] bArr = new byte[16];
        this.f10590h = bArr;
        this.f10591i = new x1.r(bArr);
        this.f10594l = new ArrayDeque();
        this.f10595m = new ArrayDeque();
        this.f10586d = new SparseArray();
        this.f10596n = f0Var;
        this.f10605w = -9223372036854775807L;
        this.f10604v = -9223372036854775807L;
        this.f10606x = -9223372036854775807L;
        this.f10579D = Q1.q.f6636i;
        this.f10580E = new I[0];
        this.f10581F = new I[0];
    }

    public static C1526m c(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i5 = 0; i5 < size; i5++) {
            C0879b c0879b = (C0879b) arrayList.get(i5);
            if (c0879b.f1129o == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = c0879b.f10543p.f16706a;
                C0182k g5 = p.g(bArr);
                UUID uuid = g5 == null ? null : (UUID) g5.f2631p;
                if (uuid == null) {
                    x1.c.x("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new C1525l(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C1526m(null, false, (C1525l[]) arrayList2.toArray(new C1525l[0]));
    }

    public static void g(x1.r rVar, int i5, s sVar) {
        rVar.G(i5 + 8);
        int g5 = rVar.g();
        if ((g5 & 1) != 0) {
            throw N.b("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z4 = (g5 & 2) != 0;
        int y2 = rVar.y();
        if (y2 == 0) {
            Arrays.fill(sVar.f10679l, 0, sVar.f10672e, false);
            return;
        }
        if (y2 != sVar.f10672e) {
            StringBuilder j5 = AbstractC0703a.j("Senc sample count ", y2, " is different from fragment sample count");
            j5.append(sVar.f10672e);
            throw N.a(null, j5.toString());
        }
        Arrays.fill(sVar.f10679l, 0, y2, z4);
        int a5 = rVar.a();
        x1.r rVar2 = sVar.f10681n;
        rVar2.D(a5);
        sVar.f10678k = true;
        sVar.f10682o = true;
        rVar.e(rVar2.f16706a, 0, rVar2.f16708c);
        rVar2.G(0);
        sVar.f10682o = false;
    }

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        SparseArray sparseArray = this.f10586d;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((C0886i) sparseArray.valueAt(i5)).d();
        }
        this.f10595m.clear();
        this.f10603u = 0;
        this.f10604v = j6;
        this.f10594l.clear();
        this.f10597o = 0;
        this.f10600r = 0;
    }

    @Override // Q1.o
    public final boolean e(Q1.p pVar) {
        f0 f0Var;
        G j5 = p.j(pVar, true, false);
        if (j5 != null) {
            f0Var = AbstractC0582K.p(j5);
        } else {
            C0580I c0580i = AbstractC0582K.f8806o;
            f0Var = f0.f8859r;
        }
        this.f10596n = f0Var;
        return j5 == null;
    }

    @Override // Q1.o
    public final List f() {
        return this.f10596n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:390:0x07ad, code lost:
    
        r7 = r0;
        r7.f10597o = 0;
        r7.f10600r = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x07b3, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(long r52) {
        /*
            Method dump skipped, instructions count: 1972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C0887j.h(long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x00b5, code lost:
    
        r4 = r28.f10597o;
        r7 = r3.f10565b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x00bb, code lost:
    
        if (r4 != 3) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x00bf, code lost:
    
        if (r3.f10575l != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x00c1, code lost:
    
        r4 = r3.f10567d.f10688d[r3.f10569f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x00d0, code lost:
    
        r28.f10608z = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x00d6, code lost:
    
        if (r3.f10569f >= r3.f10572i) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x00d8, code lost:
    
        ((Q1.C0439k) r0).f(r4);
        r0 = r3.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x00e1, code lost:
    
        if (r0 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x00e4, code lost:
    
        r2 = r7.f10681n;
        r0 = r0.f10666d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x00e8, code lost:
    
        if (r0 == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x00ea, code lost:
    
        r2.H(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00ed, code lost:
    
        r0 = r3.f10569f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x00f1, code lost:
    
        if (r7.f10678k == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x00f7, code lost:
    
        if (r7.f10679l[r0] == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x00f9, code lost:
    
        r2.H(r2.A() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0105, code lost:
    
        if (r3.b() != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0107, code lost:
    
        r28.f10607y = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x010a, code lost:
    
        r28.f10597o = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0116, code lost:
    
        if (r3.f10567d.f10685a.f10658g != r2) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0118, code lost:
    
        r28.f10608z = r4 - 8;
        ((Q1.C0439k) r0).f(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0131, code lost:
    
        if ("audio/ac4".equals(r3.f10567d.f10685a.f10657f.f15478n) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0133, code lost:
    
        r28.f10576A = r3.c(r28.f10608z, 7);
        r4 = r28.f10608z;
        r9 = r28.f10591i;
        Q1.AbstractC0430b.g(r4, r9);
        r3.f10564a.c(r9, 7, 0);
        r28.f10576A += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0156, code lost:
    
        r28.f10608z += r28.f10576A;
        r28.f10597o = 4;
        r28.f10577B = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x014e, code lost:
    
        r28.f10576A = r3.c(r28.f10608z, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x00ca, code lost:
    
        r4 = r7.f10675h[r3.f10569f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0162, code lost:
    
        r4 = r3.f10567d;
        r8 = r4.f10685a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0168, code lost:
    
        if (r3.f10575l != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x016a, code lost:
    
        r9 = r4.f10690f[r3.f10569f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0178, code lost:
    
        r4 = r8.f10661j;
        r11 = r3.f10564a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x017c, code lost:
    
        if (r4 == 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x017e, code lost:
    
        r13 = r28.f10588f;
        r14 = r13.f16706a;
        r14[0] = 0;
        r14[r2] = 0;
        r14[2] = 0;
        r15 = r4 + 1;
        r4 = 4 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0193, code lost:
    
        if (r28.f10576A >= r28.f10608z) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0195, code lost:
    
        r2 = r28.f10577B;
        r6 = r8.f10657f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x019b, code lost:
    
        if (r2 != 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x019d, code lost:
    
        r18 = r8;
        ((Q1.C0439k) r0).a(r14, r4, r15, false);
        r13.G(0);
        r2 = r13.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x01ae, code lost:
    
        if (r2 < 1) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x01b0, code lost:
    
        r28.f10577B = r2 - 1;
        r2 = r28.f10587e;
        r2.G(0);
        r21 = r15;
        r11.c(r2, 4, 0);
        r11.c(r13, 1, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x01c6, code lost:
    
        if (r28.f10581F.length <= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x01c8, code lost:
    
        r2 = r6.f15478n;
        r6 = r14[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x01d2, code lost:
    
        if ("video/avc".equals(r2) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x01d7, code lost:
    
        if ((r6 & 31) == 6) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x01e9, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x01ed, code lost:
    
        r28.f10578C = r2;
        r28.f10576A += 5;
        r28.f10608z += r4;
        r8 = r18;
        r15 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x01df, code lost:
    
        if ("video/hevc".equals(r2) == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x01e7, code lost:
    
        if (((r6 & 126) >> 1) != 39) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x01ec, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0208, code lost:
    
        throw u1.N.a(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0209, code lost:
    
        r18 = r8;
        r21 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0210, code lost:
    
        if (r28.f10578C == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0212, code lost:
    
        r8 = r28.f10589g;
        r8.D(r2);
        r22 = r4;
        r23 = r13;
        ((Q1.C0439k) r0).a(r8.f16706a, 0, r28.f10577B, false);
        r11.c(r8, r28.f10577B, 0);
        r2 = r28.f10577B;
        r4 = y1.g.f(r8.f16706a, r8.f16708c);
        r8.G("video/hevc".equals(r6.f15478n) ? 1 : 0);
        r8.F(r4);
        Q1.AbstractC0430b.d(r9, r8, r28.f10581F);
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0250, code lost:
    
        r28.f10576A += r2;
        r28.f10577B -= r2;
        r8 = r18;
        r15 = r21;
        r4 = r22;
        r13 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0247, code lost:
    
        r22 = r4;
        r23 = r13;
        r2 = r11.a(r0, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0277, code lost:
    
        if (r3.f10575l != false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0279, code lost:
    
        r0 = r3.f10567d.f10691g[r3.f10569f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0291, code lost:
    
        if (r3.a() == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0293, code lost:
    
        r0 = r0 | 1073741824;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0296, code lost:
    
        r24 = r0;
        r0 = r3.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x029c, code lost:
    
        if (r0 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x029e, code lost:
    
        r27 = r0.f10665c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x02a5, code lost:
    
        r11.b(r9, r24, r28.f10608z, 0, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x02b6, code lost:
    
        if (r12.isEmpty() != false) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x02b8, code lost:
    
        r0 = (k2.C0885h) r12.removeFirst();
        r28.f10603u -= r0.f10563c;
        r2 = r0.f10562b;
        r4 = r0.f10561a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x02c9, code lost:
    
        if (r2 == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x02cb, code lost:
    
        r4 = r4 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x02cc, code lost:
    
        r2 = r28.f10580E;
        r6 = r2.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x02d0, code lost:
    
        if (r7 >= r6) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x02d2, code lost:
    
        r2[r7].b(r4, 1, r0.f10563c, r28.f10603u, null);
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x02ec, code lost:
    
        if (r3.b() != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x02ee, code lost:
    
        r28.f10607y = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x02f1, code lost:
    
        r28.f10597o = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x02f5, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x02a3, code lost:
    
        r27 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0288, code lost:
    
        if (r7.f10677j[r3.f10569f] == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x028a, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x028c, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0263, code lost:
    
        r2 = r28.f10576A;
        r4 = r28.f10608z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0267, code lost:
    
        if (r2 >= r4) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0269, code lost:
    
        r28.f10576A += r11.a(r0, r4 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0171, code lost:
    
        r9 = r7.f10676i[r3.f10569f];
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x02f6, code lost:
    
        r2 = r5.size();
        r3 = null;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x02fc, code lost:
    
        if (r4 >= r2) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x02fe, code lost:
    
        r6 = ((k2.C0886i) r5.valueAt(r4)).f10565b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0308, code lost:
    
        if (r6.f10682o == false) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x030a, code lost:
    
        r9 = r6.f10670c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x030e, code lost:
    
        if (r9 >= r7) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0310, code lost:
    
        r3 = (k2.C0886i) r5.valueAt(r4);
        r7 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0317, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x031a, code lost:
    
        if (r3 != null) goto L364;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0321, code lost:
    
        r2 = (int) (r7 - ((Q1.C0439k) r0).f6622q);
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0328, code lost:
    
        if (r2 < 0) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x032a, code lost:
    
        r4 = (Q1.C0439k) r0;
        r4.f(r2);
        r2 = r3.f10565b;
        r3 = r2.f10681n;
        r4.a(r3.f16706a, 0, r3.f16708c, false);
        r3.G(0);
        r2.f10682o = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x034a, code lost:
    
        throw u1.N.a(null, "Offset to encryption data was negative.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x031c, code lost:
    
        r28.f10597o = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x034b, code lost:
    
        r2 = ((int) r28.f10599q) - r28.f10600r;
        r3 = r28.f10601s;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0353, code lost:
    
        if (r3 == null) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0355, code lost:
    
        ((Q1.C0439k) r0).a(r3.f16706a, 8, r2, false);
        r5 = r28.f10598p;
        r2 = new k2.C0879b(r5, r3);
        r9 = ((Q1.C0439k) r0).f6622q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0370, code lost:
    
        if (r4.isEmpty() != false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0372, code lost:
    
        ((k2.C0878a) r4.peek()).f10541q.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x037f, code lost:
    
        if (r5 != 1936286840) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0381, code lost:
    
        r3.G(8);
        r2 = C1.a.d(r3.g());
        r3.H(4);
        r4 = r3.w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0396, code lost:
    
        if (r2 != 0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0398, code lost:
    
        r6 = r3.w();
        r11 = r3.w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x03a0, code lost:
    
        r11 = r11 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x03ab, code lost:
    
        r2 = x1.y.f16720a;
        r8 = x1.y.L(r6, 1000000, r4, java.math.RoundingMode.FLOOR);
        r3.H(2);
        r2 = r3.A();
        r10 = new int[r2];
        r13 = new long[r2];
        r14 = new long[r2];
        r15 = new long[r2];
        r21 = r8;
        r18 = r11;
        r11 = r6;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x03d0, code lost:
    
        if (r6 >= r2) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x03d2, code lost:
    
        r7 = r3.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x03da, code lost:
    
        if ((r7 & Integer.MIN_VALUE) != 0) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x03dc, code lost:
    
        r23 = r3.w();
        r10[r6] = r7 & Integer.MAX_VALUE;
        r13[r6] = r18;
        r15[r6] = r21;
        r11 = r11 + r23;
        r21 = x1.y.L(r11, 1000000, r4, java.math.RoundingMode.FLOOR);
        r14[r6] = r21 - r15[r6];
        r3.H(4);
        r18 = r18 + r10[r6];
        r6 = r6 + 1;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0417, code lost:
    
        throw u1.N.a(null, "Unhandled indirect reference");
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0418, code lost:
    
        r2 = android.util.Pair.create(java.lang.Long.valueOf(r8), new Q1.C0437i(r10, r13, r14, r15));
        r28.f10606x = ((java.lang.Long) r2.first).longValue();
        r28.f10579D.K((Q1.C) r2.second);
        r28.f10582G = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03a2, code lost:
    
        r6 = r3.z();
        r11 = r3.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x043d, code lost:
    
        if (r5 != 1701671783) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0442, code lost:
    
        if (r28.f10580E.length != 0) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0446, code lost:
    
        r3.G(8);
        r2 = C1.a.d(r3.g());
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0458, code lost:
    
        if (r2 == 0) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x045b, code lost:
    
        if (r2 == 1) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x045d, code lost:
    
        f1.AbstractC0703a.q("Skipping unsupported emsg version: ", r2, "FragmentedMp4Extractor");
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0464, code lost:
    
        r6 = r3.w();
        r17 = r3.z();
        r2 = java.math.RoundingMode.FLOOR;
        r8 = x1.y.L(r17, 1000000, r6, r2);
        r6 = x1.y.L(r3.w(), 1000, r6, r2);
        r10 = r3.w();
        r2 = r3.p();
        r2.getClass();
        r13 = r3.p();
        r13.getClass();
        r15 = r13;
        r13 = r10;
        r10 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x04e0, code lost:
    
        r4 = new byte[r3.a()];
        r3.e(r4, 0, r3.a());
        r3 = r28.f10592j;
        r5 = (java.io.ByteArrayOutputStream) r3.f1834o;
        r5.reset();
        r3 = (java.io.DataOutputStream) r3.f1835p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x04ff, code lost:
    
        r3.writeBytes(r2);
        r3.writeByte(0);
        r3.writeBytes(r15);
        r3.writeByte(0);
        r3.writeLong(r6);
        r3.writeLong(r13);
        r3.write(r4);
        r3.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x051c, code lost:
    
        r0 = new x1.r(r5.toByteArray());
        r2 = r0.a();
        r3 = r28.f10580E;
        r4 = r3.length;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0527, code lost:
    
        if (r5 >= r4) goto L395;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0529, code lost:
    
        r6 = r3[r5];
        r0.G(0);
        r6.c(r0, r2, 0);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x053d, code lost:
    
        if (r8 != (-9223372036854775807L)) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x053f, code lost:
    
        r12.addLast(new k2.C0885h(r2, r10, true));
        r28.f10603u += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0551, code lost:
    
        if (r12.isEmpty() != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0553, code lost:
    
        r12.addLast(new k2.C0885h(r2, r8, false));
        r28.f10603u += r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0562, code lost:
    
        r0 = r28.f10580E;
        r3 = r0.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x0566, code lost:
    
        if (r6 >= r3) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0568, code lost:
    
        r0[r6].b(r8, 1, r2, 0, null);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x057a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0580, code lost:
    
        throw new java.lang.RuntimeException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x049d, code lost:
    
        r2 = r3.p();
        r2.getClass();
        r13 = r3.p();
        r13.getClass();
        r6 = r3.w();
        r17 = r3.w();
        r8 = java.math.RoundingMode.FLOOR;
        r9 = x1.y.L(r17, 1000000, r6, r8);
        r14 = r28.f10606x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x04c4, code lost:
    
        if (r14 == (-9223372036854775807L)) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x04c6, code lost:
    
        r14 = r14 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x04c9, code lost:
    
        r6 = x1.y.L(r3.w(), 1000, r6, r8);
        r10 = r9;
        r8 = r14;
        r15 = r13;
        r13 = r3.w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x04c8, code lost:
    
        r14 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0588, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0588, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0581, code lost:
    
        ((Q1.C0439k) r29).f(r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r29, Q1.s r30) {
        /*
            Method dump skipped, instructions count: 1947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.C0887j.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        int i5;
        int i6 = this.f10584b;
        if ((i6 & 32) == 0) {
            qVar = new C(qVar, this.f10583a);
        }
        this.f10579D = qVar;
        int i7 = 0;
        this.f10597o = 0;
        this.f10600r = 0;
        I[] iArr = new I[2];
        this.f10580E = iArr;
        int i8 = 100;
        if ((i6 & 4) != 0) {
            iArr[0] = qVar.z(100, 5);
            i5 = 1;
            i8 = 101;
        } else {
            i5 = 0;
        }
        I[] iArr2 = (I[]) y.H(i5, this.f10580E);
        this.f10580E = iArr2;
        for (I i9 : iArr2) {
            i9.d(I);
        }
        List list = this.f10585c;
        this.f10581F = new I[list.size()];
        while (i7 < this.f10581F.length) {
            I z4 = this.f10579D.z(i8, 3);
            z4.d((C1530q) list.get(i7));
            this.f10581F[i7] = z4;
            i7++;
            i8++;
        }
    }
}
