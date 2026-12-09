package k2;

import Q1.B;
import Q1.C;
import Q1.D;
import Q1.G;
import Q1.J;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import f2.C0706a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import x1.y;

/* loaded from: classes.dex */
public final class m implements Q1.o, C {

    /* renamed from: A, reason: collision with root package name */
    public C0706a f10617A;

    /* renamed from: a, reason: collision with root package name */
    public final n2.k f10618a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10619b;

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f10620c;

    /* renamed from: d, reason: collision with root package name */
    public final x1.r f10621d;

    /* renamed from: e, reason: collision with root package name */
    public final x1.r f10622e;

    /* renamed from: f, reason: collision with root package name */
    public final x1.r f10623f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayDeque f10624g;

    /* renamed from: h, reason: collision with root package name */
    public final o f10625h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f10626i;

    /* renamed from: j, reason: collision with root package name */
    public f0 f10627j;

    /* renamed from: k, reason: collision with root package name */
    public int f10628k;

    /* renamed from: l, reason: collision with root package name */
    public int f10629l;

    /* renamed from: m, reason: collision with root package name */
    public long f10630m;

    /* renamed from: n, reason: collision with root package name */
    public int f10631n;

    /* renamed from: o, reason: collision with root package name */
    public x1.r f10632o;

    /* renamed from: p, reason: collision with root package name */
    public int f10633p;

    /* renamed from: q, reason: collision with root package name */
    public int f10634q;

    /* renamed from: r, reason: collision with root package name */
    public int f10635r;

    /* renamed from: s, reason: collision with root package name */
    public int f10636s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10637t;

    /* renamed from: u, reason: collision with root package name */
    public Q1.q f10638u;

    /* renamed from: v, reason: collision with root package name */
    public C0889l[] f10639v;

    /* renamed from: w, reason: collision with root package name */
    public long[][] f10640w;

    /* renamed from: x, reason: collision with root package name */
    public int f10641x;

    /* renamed from: y, reason: collision with root package name */
    public long f10642y;

    /* renamed from: z, reason: collision with root package name */
    public int f10643z;

    public m(int i5, n2.k kVar) {
        this.f10618a = kVar;
        this.f10619b = i5;
        C0580I c0580i = AbstractC0582K.f8806o;
        this.f10627j = f0.f8859r;
        this.f10628k = (i5 & 4) != 0 ? 3 : 0;
        this.f10625h = new o();
        this.f10626i = new ArrayList();
        this.f10623f = new x1.r(16);
        this.f10624g = new ArrayDeque();
        this.f10620c = new x1.r(y1.g.f17262a);
        this.f10621d = new x1.r(4);
        this.f10622e = new x1.r();
        this.f10633p = -1;
        this.f10638u = Q1.q.f6636i;
        this.f10639v = new C0889l[0];
    }

    @Override // Q1.o
    public final void a() {
    }

    @Override // Q1.o
    public final void d(long j5, long j6) {
        this.f10624g.clear();
        this.f10631n = 0;
        this.f10633p = -1;
        this.f10634q = 0;
        this.f10635r = 0;
        this.f10636s = 0;
        if (j5 == 0) {
            if (this.f10628k != 3) {
                this.f10628k = 0;
                this.f10631n = 0;
                return;
            } else {
                o oVar = this.f10625h;
                oVar.f10648a.clear();
                oVar.f10649b = 0;
                this.f10626i.clear();
                return;
            }
        }
        for (C0889l c0889l : this.f10639v) {
            t tVar = c0889l.f10613b;
            int e5 = y.e(tVar.f10690f, j6, false);
            while (true) {
                if (e5 < 0) {
                    e5 = -1;
                    break;
                } else if ((tVar.f10691g[e5] & 1) != 0) {
                    break;
                } else {
                    e5--;
                }
            }
            if (e5 == -1) {
                e5 = tVar.a(j6);
            }
            c0889l.f10616e = e5;
            J j7 = c0889l.f10615d;
            if (j7 != null) {
                j7.f6536b = false;
                j7.f6537c = 0;
            }
        }
    }

    @Override // Q1.o
    public final boolean e(Q1.p pVar) {
        f0 f0Var;
        G j5 = p.j(pVar, false, (this.f10619b & 2) != 0);
        if (j5 != null) {
            f0Var = AbstractC0582K.p(j5);
        } else {
            C0580I c0580i = AbstractC0582K.f8806o;
            f0Var = f0.f8859r;
        }
        this.f10627j = f0Var;
        return j5 == null;
    }

    @Override // Q1.o
    public final List f() {
        return this.f10627j;
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:259:0x0480, code lost:
    
        r3 = r10;
        r5 = r38.f10631n;
        r6 = r38.f10623f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0488, code lost:
    
        if (r5 != 0) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0493, code lost:
    
        if (r39.a(r6.f16706a, 0, 8, r3) != false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x04db, code lost:
    
        r38.f10631n = 8;
        r6.G(0);
        r38.f10630m = r6.w();
        r38.f10629l = r6.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x04f4, code lost:
    
        r9 = r38.f10630m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x04fa, code lost:
    
        if (r9 != 1) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x04fc, code lost:
    
        r39.readFully(r6.f16706a, 8, 8);
        r38.f10631n += 8;
        r38.f10630m = r6.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0536, code lost:
    
        r9 = r38.f10630m;
        r11 = r38.f10631n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x053d, code lost:
    
        if (r9 < r11) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x053f, code lost:
    
        r9 = r38.f10629l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x054a, code lost:
    
        if (r9 == 1836019574) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x054f, code lost:
    
        if (r9 == 1953653099) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0554, code lost:
    
        if (r9 == 1835297121) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0559, code lost:
    
        if (r9 == 1835626086) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x055e, code lost:
    
        if (r9 == 1937007212) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0563, code lost:
    
        if (r9 == 1701082227) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0565, code lost:
    
        if (r9 != 1835365473) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x056d, code lost:
    
        if (r9 == 1835296868) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0572, code lost:
    
        if (r9 == 1836476516) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0574, code lost:
    
        if (r9 == 1751411826) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0579, code lost:
    
        if (r9 == 1937011556) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x057e, code lost:
    
        if (r9 == 1937011827) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0583, code lost:
    
        if (r9 == 1937011571) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0588, code lost:
    
        if (r9 == 1668576371) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x058d, code lost:
    
        if (r9 == 1701606260) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0592, code lost:
    
        if (r9 == 1937011555) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0597, code lost:
    
        if (r9 == 1937011578) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x059c, code lost:
    
        if (r9 == 1937013298) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x05a1, code lost:
    
        if (r9 == 1937007471) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x05a6, code lost:
    
        if (r9 == 1668232756) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x05ab, code lost:
    
        if (r9 == 1953196132) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x05b0, code lost:
    
        if (r9 == 1718909296) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x05b5, code lost:
    
        if (r9 == 1969517665) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x05ba, code lost:
    
        if (r9 == 1801812339) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x05bf, code lost:
    
        if (r9 != 1768715124) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x05c4, code lost:
    
        r6 = r39.o();
        r9 = r38.f10631n;
        r30 = r6 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x05d2, code lost:
    
        if (r38.f10629l != 1836086884) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x05d4, code lost:
    
        r38.f10617A = new f2.C0706a(0, r30, -9223372036854775807L, r30 + r9, r38.f10630m - r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x05ea, code lost:
    
        r38.f10632o = null;
        r38.f10628k = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x05f0, code lost:
    
        r3 = 8;
        r4 = 0;
        r5 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x05f6, code lost:
    
        if (r11 != 8) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x05f8, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x05fb, code lost:
    
        x1.c.i(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0605, code lost:
    
        if (r38.f10630m > 2147483647L) goto L334;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0607, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x060a, code lost:
    
        x1.c.i(r7);
        r7 = new x1.r((int) r38.f10630m);
        java.lang.System.arraycopy(r6.f16706a, 0, r7.f16706a, 0, 8);
        r38.f10632o = r7;
        r38.f10628k = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0609, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x05fa, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0625, code lost:
    
        r15 = r39.o();
        r3 = r38.f10630m;
        r5 = r38.f10631n;
        r8 = (r15 + r3) - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0633, code lost:
    
        if (r3 == r5) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0637, code lost:
    
        if (r38.f10629l != 1835365473) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0639, code lost:
    
        r3 = 8;
        r14.D(8);
        r39.l(r14.f16706a, 0, 8);
        r4 = k2.AbstractC0883f.f10556a;
        r4 = r14.f16707b;
        r5 = 4;
        r14.H(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0650, code lost:
    
        if (r14.g() == 1751411826) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0652, code lost:
    
        r4 = r4 + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0653, code lost:
    
        r14.G(r4);
        r39.f(r14.f16707b);
        r39.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0662, code lost:
    
        r12.push(new k2.C0878a(r8, r38.f10629l));
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0673, code lost:
    
        if (r38.f10630m != r38.f10631n) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0675, code lost:
    
        n(r8);
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x067a, code lost:
    
        r4 = 0;
        r38.f10628k = 0;
        r38.f10631n = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x065f, code lost:
    
        r3 = 8;
        r5 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x068c, code lost:
    
        throw u1.N.b("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0513, code lost:
    
        if (r9 != 0) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0515, code lost:
    
        r9 = r39.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x051b, code lost:
    
        if (r9 != (-1)) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x051d, code lost:
    
        r11 = (k2.C0878a) r12.peek();
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0523, code lost:
    
        if (r11 == null) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0525, code lost:
    
        r9 = r11.f10540p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0529, code lost:
    
        if (r9 == (-1)) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x052b, code lost:
    
        r38.f10630m = (r9 - r39.o()) + r38.f10631n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0498, code lost:
    
        if (r38.f10643z != 2) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x049d, code lost:
    
        if ((r38.f10619b & 2) == 0) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x049f, code lost:
    
        r0 = r38.f10638u.z(0, 4);
        r2 = r38.f10617A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x04a8, code lost:
    
        if (r2 != null) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x04aa, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x04b6, code lost:
    
        r2 = new u1.C1529p();
        r2.f15403j = r13;
        r0.d(new u1.C1530q(r2));
        r38.f10638u.k();
        r38.f10638u.K(new Q1.t(-9223372036854775807L));
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x04d9, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x04ac, code lost:
    
        r13 = new u1.L(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:?, code lost:
    
        return -1;
     */
    @Override // Q1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(Q1.p r39, Q1.s r40) {
        /*
            Method dump skipped, instructions count: 1714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.m.i(Q1.p, Q1.s):int");
    }

    @Override // Q1.C
    public final B j(long j5) {
        long j6;
        long j7;
        long j8;
        long j9;
        boolean z4;
        int[] iArr;
        long j10;
        int a5;
        m mVar = this;
        long j11 = j5;
        C0889l[] c0889lArr = mVar.f10639v;
        int length = c0889lArr.length;
        D d5 = D.f6521c;
        if (length == 0) {
            return new B(d5, d5);
        }
        int i5 = mVar.f10641x;
        boolean z5 = false;
        if (i5 != -1) {
            t tVar = c0889lArr[i5].f10613b;
            int e5 = y.e(tVar.f10690f, j11, false);
            while (true) {
                if (e5 < 0) {
                    e5 = -1;
                    break;
                }
                if ((tVar.f10691g[e5] & 1) != 0) {
                    break;
                }
                e5--;
            }
            if (e5 == -1) {
                e5 = tVar.a(j11);
            }
            if (e5 == -1) {
                return new B(d5, d5);
            }
            long[] jArr = tVar.f10690f;
            long j12 = jArr[e5];
            long[] jArr2 = tVar.f10687c;
            j6 = jArr2[e5];
            if (j12 >= j11 || e5 >= tVar.f10686b - 1 || (a5 = tVar.a(j11)) == -1 || a5 == e5) {
                j10 = -9223372036854775807L;
                j8 = -1;
            } else {
                j10 = jArr[a5];
                j8 = jArr2[a5];
            }
            j7 = j10;
            j11 = j12;
        } else {
            j6 = Long.MAX_VALUE;
            j7 = -9223372036854775807L;
            j8 = -1;
        }
        int i6 = 0;
        long j13 = j6;
        while (true) {
            C0889l[] c0889lArr2 = mVar.f10639v;
            if (i6 >= c0889lArr2.length) {
                break;
            }
            if (i6 != mVar.f10641x) {
                t tVar2 = c0889lArr2[i6].f10613b;
                int e6 = y.e(tVar2.f10690f, j11, z5);
                while (true) {
                    iArr = tVar2.f10691g;
                    if (e6 < 0) {
                        e6 = -1;
                        break;
                    }
                    if ((iArr[e6] & 1) != 0) {
                        break;
                    }
                    e6--;
                }
                if (e6 == -1) {
                    e6 = tVar2.a(j11);
                }
                long[] jArr3 = tVar2.f10687c;
                if (e6 == -1) {
                    j9 = j11;
                } else {
                    j9 = j11;
                    j13 = Math.min(jArr3[e6], j13);
                }
                if (j7 != -9223372036854775807L) {
                    z4 = false;
                    int e7 = y.e(tVar2.f10690f, j7, false);
                    while (true) {
                        if (e7 < 0) {
                            e7 = -1;
                            break;
                        }
                        if ((iArr[e7] & 1) != 0) {
                            break;
                        }
                        e7--;
                    }
                    if (e7 == -1) {
                        e7 = tVar2.a(j7);
                    }
                    if (e7 != -1) {
                        j8 = Math.min(jArr3[e7], j8);
                    }
                } else {
                    z4 = false;
                }
            } else {
                j9 = j11;
                z4 = z5;
            }
            i6++;
            mVar = this;
            z5 = z4;
            j11 = j9;
        }
        D d6 = new D(j11, j13);
        return j7 == -9223372036854775807L ? new B(d6, d6) : new B(d6, new D(j7, j8));
    }

    @Override // Q1.C
    public final long l() {
        return this.f10642y;
    }

    @Override // Q1.o
    public final void m(Q1.q qVar) {
        if ((this.f10619b & 16) == 0) {
            qVar = new B2.C(qVar, this.f10618a);
        }
        this.f10638u = qVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e3, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ea, code lost:
    
        if (r3 != 1851878757) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ec, code lost:
    
        r2 = r12.q(r21 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f6, code lost:
    
        if (r3 != 1684108385) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01f8, code lost:
    
        r7 = r21;
        r4 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fc, code lost:
    
        r12.H(r21 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0205, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0207, code lost:
    
        if (r0 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0209, code lost:
    
        if (r2 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x020c, code lost:
    
        if (r4 != (-1)) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0224, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0225, code lost:
    
        r12.G(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x020f, code lost:
    
        r12.G(r4);
        r12.H(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0221, code lost:
    
        r2 = new e2.C0686l(r0, r2, r12.q(r7 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x022a, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02a8, code lost:
    
        x1.c.l("MetadataUtil", "Skipped unknown metadata entry: " + C1.a.b(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02bb, code lost:
    
        r12.G(r13);
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00cd, code lost:
    
        r0 = e2.AbstractC0684j.a(k2.p.e(r12) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x00d7, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x00d9, code lost:
    
        r2 = new e2.o("TCON", null, c3.AbstractC0582K.p(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00e4, code lost:
    
        x1.c.x("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x00ea, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0100, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02e3, code lost:
    
        r12.G(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02e6, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x00c3, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x022f, code lost:
    
        r0 = 16777215 & r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0236, code lost:
    
        if (r0 != 6516084) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0238, code lost:
    
        r2 = k2.p.b(r4, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0240, code lost:
    
        if (r0 == 7233901) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0245, code lost:
    
        if (r0 != 7631467) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x024c, code lost:
    
        if (r0 == 6516589) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0251, code lost:
    
        if (r0 != 7828084) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0258, code lost:
    
        if (r0 != 6578553) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x025a, code lost:
    
        r2 = k2.p.i(r4, "TDRC", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0264, code lost:
    
        if (r0 != 4280916) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0266, code lost:
    
        r2 = k2.p.i(r4, "TPE1", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0270, code lost:
    
        if (r0 != 7630703) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0272, code lost:
    
        r2 = k2.p.i(r4, "TSSE", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x027c, code lost:
    
        if (r0 != 6384738) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x027e, code lost:
    
        r2 = k2.p.i(r4, "TALB", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0288, code lost:
    
        if (r0 != 7108978) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x028a, code lost:
    
        r2 = k2.p.i(r4, "USLT", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0294, code lost:
    
        if (r0 != 6776174) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0296, code lost:
    
        r2 = k2.p.i(r4, "TCON", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x029e, code lost:
    
        if (r0 != 6779504) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02a0, code lost:
    
        r2 = k2.p.i(r4, "TIT1", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02c0, code lost:
    
        r2 = k2.p.i(r4, "TCOM", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02c8, code lost:
    
        r2 = k2.p.i(r4, "TIT2", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02e7, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02ee, code lost:
    
        if (r6.isEmpty() == false) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02f1, code lost:
    
        r0 = new u1.L(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        r12.G(r7);
        r7 = r7 + r14;
        r12.H(r3);
        r6 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a1, code lost:
    
        r13 = r12.f16707b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a3, code lost:
    
        if (r13 >= r7) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a5, code lost:
    
        r13 = r12.g() + r13;
        r4 = r12.g();
        r3 = (r4 >> 24) & 255;
        r27 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
    
        if (r3 == 169) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c1, code lost:
    
        if (r3 != 253) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cb, code lost:
    
        if (r4 != 1735291493) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f7, code lost:
    
        if (r4 != 1684632427) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f9, code lost:
    
        r2 = k2.p.d(r4, "TPOS", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00eb, code lost:
    
        r12.G(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ee, code lost:
    
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x02d0, code lost:
    
        if (r2 == null) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x02d2, code lost:
    
        r6.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x02d5, code lost:
    
        r7 = r27;
        r8 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (r4 != 1953655662) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0108, code lost:
    
        r2 = k2.p.d(r4, "TRCK", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0112, code lost:
    
        if (r4 != 1953329263) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0114, code lost:
    
        r0 = k2.p.f(r4, "TBPM", r12, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011c, code lost:
    
        r12.G(r13);
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0124, code lost:
    
        if (r4 != 1668311404) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0126, code lost:
    
        r0 = k2.p.f(r4, "TCMP", r12, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0131, code lost:
    
        if (r4 != 1668249202) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0133, code lost:
    
        r2 = k2.p.c(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013b, code lost:
    
        if (r4 != 1631670868) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
    
        r2 = k2.p.i(r4, "TPE2", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0147, code lost:
    
        if (r4 != 1936682605) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0149, code lost:
    
        r2 = k2.p.i(r4, "TSOT", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0153, code lost:
    
        if (r4 != 1936679276) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0155, code lost:
    
        r2 = k2.p.i(r4, "TSOA", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015f, code lost:
    
        if (r4 != 1936679282) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0161, code lost:
    
        r2 = k2.p.i(r4, "TSOP", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016b, code lost:
    
        if (r4 != 1936679265) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016d, code lost:
    
        r2 = k2.p.i(r4, "TSO2", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0178, code lost:
    
        if (r4 != 1936679791) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017a, code lost:
    
        r2 = k2.p.i(r4, "TSOC", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0185, code lost:
    
        if (r4 != 1920233063) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0187, code lost:
    
        r0 = k2.p.f(r4, "ITUNESADVISORY", r12, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0192, code lost:
    
        if (r4 != 1885823344) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0194, code lost:
    
        r0 = k2.p.f(r4, "ITUNESGAPLESS", r12, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a1, code lost:
    
        if (r4 != 1936683886) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a3, code lost:
    
        r2 = k2.p.i(r4, "TVSHOWSORT", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ae, code lost:
    
        if (r4 != 1953919848) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b0, code lost:
    
        r2 = k2.p.i(r4, "TVSHOW", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01bb, code lost:
    
        if (r4 != 757935405) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01bd, code lost:
    
        r0 = null;
        r2 = null;
        r4 = -1;
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01c1, code lost:
    
        r14 = r12.f16707b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c3, code lost:
    
        if (r14 >= r13) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01c5, code lost:
    
        r21 = r12.g();
        r3 = r12.g();
        r12.H(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d6, code lost:
    
        if (r3 != 1835360622) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d8, code lost:
    
        r0 = r12.q(r21 - 12);
        r29 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0201, code lost:
    
        r8 = r29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x06c8 A[LOOP:13: B:366:0x06c5->B:368:0x06c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x053a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(long r33) {
        /*
            Method dump skipped, instructions count: 1894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.m.n(long):void");
    }
}
