package p2;

import Q1.K;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import c3.AbstractC0582K;
import c3.C0580I;
import c3.f0;
import java.util.ArrayList;
import java.util.List;
import k2.C0882e;
import n2.C1146a;
import n2.l;
import n2.m;
import w1.C1658b;
import x1.r;
import x1.y;

/* renamed from: p2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1286h implements m {

    /* renamed from: u, reason: collision with root package name */
    public static final byte[] f13603u = {0, 7, 8, 15};

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f13604v = {0, 119, -120, -1};

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f13605w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: n, reason: collision with root package name */
    public final Paint f13606n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f13607o;

    /* renamed from: p, reason: collision with root package name */
    public final Canvas f13608p;

    /* renamed from: q, reason: collision with root package name */
    public final C1280b f13609q;

    /* renamed from: r, reason: collision with root package name */
    public final C1279a f13610r;

    /* renamed from: s, reason: collision with root package name */
    public final C1285g f13611s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f13612t;

    public C1286h(List list) {
        r rVar = new r((byte[]) list.get(0));
        int A4 = rVar.A();
        int A5 = rVar.A();
        Paint paint = new Paint();
        this.f13606n = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f13607o = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f13608p = new Canvas();
        this.f13609q = new C1280b(719, 575, 0, 719, 0, 575);
        this.f13610r = new C1279a(0, new int[]{0, -1, -16777216, -8421505}, c(), d());
        this.f13611s = new C1285g(A4, A5);
    }

    public static byte[] b(int i5, int i6, K k5) {
        byte[] bArr = new byte[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            bArr[i7] = (byte) k5.i(i6);
        }
        return bArr;
    }

    public static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i5 = 1; i5 < 16; i5++) {
            if (i5 < 8) {
                iArr[i5] = e(255, (i5 & 1) != 0 ? 255 : 0, (i5 & 2) != 0 ? 255 : 0, (i5 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i5] = e(255, (i5 & 1) != 0 ? 127 : 0, (i5 & 2) != 0 ? 127 : 0, (i5 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i5 = 0; i5 < 256; i5++) {
            if (i5 < 8) {
                iArr[i5] = e(63, (i5 & 1) != 0 ? 255 : 0, (i5 & 2) != 0 ? 255 : 0, (i5 & 4) == 0 ? 0 : 255);
            } else {
                int i6 = i5 & 136;
                if (i6 == 0) {
                    iArr[i5] = e(255, ((i5 & 1) != 0 ? 85 : 0) + ((i5 & 16) != 0 ? 170 : 0), ((i5 & 2) != 0 ? 85 : 0) + ((i5 & 32) != 0 ? 170 : 0), ((i5 & 4) == 0 ? 0 : 85) + ((i5 & 64) == 0 ? 0 : 170));
                } else if (i6 == 8) {
                    iArr[i5] = e(127, ((i5 & 1) != 0 ? 85 : 0) + ((i5 & 16) != 0 ? 170 : 0), ((i5 & 2) != 0 ? 85 : 0) + ((i5 & 32) != 0 ? 170 : 0), ((i5 & 4) == 0 ? 0 : 85) + ((i5 & 64) == 0 ? 0 : 170));
                } else if (i6 == 128) {
                    iArr[i5] = e(255, ((i5 & 1) != 0 ? 43 : 0) + 127 + ((i5 & 16) != 0 ? 85 : 0), ((i5 & 2) != 0 ? 43 : 0) + 127 + ((i5 & 32) != 0 ? 85 : 0), ((i5 & 4) == 0 ? 0 : 43) + 127 + ((i5 & 64) == 0 ? 0 : 85));
                } else if (i6 == 136) {
                    iArr[i5] = e(255, ((i5 & 1) != 0 ? 43 : 0) + ((i5 & 16) != 0 ? 85 : 0), ((i5 & 2) != 0 ? 43 : 0) + ((i5 & 32) != 0 ? 85 : 0), ((i5 & 4) == 0 ? 0 : 43) + ((i5 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int e(int i5, int i6, int i7, int i8) {
        return (i5 << 24) | (i6 << 16) | (i7 << 8) | i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0229 A[LOOP:3: B:87:0x0178->B:98:0x0229, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0224 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void f(byte[] r23, int[] r24, int r25, int r26, int r27, android.graphics.Paint r28, android.graphics.Canvas r29) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p2.C1286h.f(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    public static C1279a g(K k5, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 8;
        int i12 = k5.i(8);
        k5.t(8);
        int i13 = 2;
        int i14 = i5 - 2;
        int i15 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] c5 = c();
        int[] d5 = d();
        while (i14 > 0) {
            int i16 = k5.i(i11);
            int i17 = k5.i(i11);
            int[] iArr2 = (i17 & 128) != 0 ? iArr : (i17 & 64) != 0 ? c5 : d5;
            if ((i17 & 1) != 0) {
                i9 = k5.i(i11);
                i10 = k5.i(i11);
                i6 = k5.i(i11);
                i8 = k5.i(i11);
                i7 = i14 - 6;
            } else {
                int i18 = k5.i(6) << i13;
                int i19 = k5.i(4) << 4;
                i6 = k5.i(4) << 4;
                i7 = i14 - 4;
                i8 = k5.i(i13) << 6;
                i9 = i18;
                i10 = i19;
            }
            if (i9 == 0) {
                i10 = i15;
                i6 = i10;
                i8 = 255;
            }
            double d6 = i9;
            double d7 = i10 - 128;
            double d8 = i6 - 128;
            iArr2[i16] = e((byte) (255 - (i8 & 255)), y.i((int) ((1.402d * d7) + d6), 0, 255), y.i((int) ((d6 - (0.34414d * d8)) - (d7 * 0.71414d)), 0, 255), y.i((int) ((d8 * 1.772d) + d6), 0, 255));
            i14 = i7;
            i15 = 0;
            i12 = i12;
            d5 = d5;
            i11 = 8;
            i13 = 2;
        }
        return new C1279a(i12, iArr, c5, d5);
    }

    public static C1281c i(K k5) {
        byte[] bArr;
        int i5 = k5.i(16);
        k5.t(4);
        int i6 = k5.i(2);
        boolean h5 = k5.h();
        k5.t(1);
        byte[] bArr2 = y.f16725f;
        if (i6 == 1) {
            k5.t(k5.i(8) * 16);
        } else if (i6 == 0) {
            int i7 = k5.i(16);
            int i8 = k5.i(16);
            if (i7 > 0) {
                bArr2 = new byte[i7];
                k5.l(bArr2, i7);
            }
            if (i8 > 0) {
                bArr = new byte[i8];
                k5.l(bArr, i8);
                return new C1281c(i5, h5, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C1281c(i5, h5, bArr2, bArr);
    }

    @Override // n2.m
    public final void a() {
        C1285g c1285g = this.f13611s;
        c1285g.f13596c.clear();
        c1285g.f13597d.clear();
        c1285g.f13598e.clear();
        c1285g.f13599f.clear();
        c1285g.f13600g.clear();
        c1285g.f13601h = null;
        c1285g.f13602i = null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0053. Please report as an issue. */
    @Override // n2.m
    public final void k(byte[] bArr, int i5, int i6, l lVar, x1.e eVar) {
        C1285g c1285g;
        C1146a c1146a;
        int i7;
        char c5;
        int i8;
        C1280b c1280b;
        ArrayList arrayList;
        int i9;
        C1285g c1285g2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        C1283e c1283e;
        C1283e c1283e2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 8;
        K k5 = new K(bArr, i5 + i6);
        k5.q(i5);
        while (true) {
            int b5 = k5.b();
            c1285g = this.f13611s;
            if (b5 >= 48 && k5.i(i19) == 15) {
                int i20 = k5.i(i19);
                int i21 = 16;
                int i22 = k5.i(16);
                int i23 = k5.i(16);
                int f5 = k5.f() + i23;
                if (i23 * 8 > k5.b()) {
                    x1.c.x("DvbParser", "Data field length exceeds limit");
                    k5.t(k5.b());
                } else {
                    switch (i20) {
                        case 16:
                            if (i22 == c1285g.f13594a) {
                                C0882e c0882e = c1285g.f13602i;
                                k5.i(i19);
                                int i24 = k5.i(4);
                                int i25 = k5.i(2);
                                k5.t(2);
                                int i26 = i23 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i26 > 0) {
                                    int i27 = k5.i(i19);
                                    k5.t(i19);
                                    i26 -= 6;
                                    sparseArray.put(i27, new C1282d(k5.i(16), k5.i(16)));
                                    i19 = 8;
                                }
                                C0882e c0882e2 = new C0882e(i24, i25, sparseArray);
                                if (i25 == 0) {
                                    if (c0882e != null && c0882e.f10553n != i24) {
                                        c1285g.f13602i = c0882e2;
                                        break;
                                    }
                                } else {
                                    c1285g.f13602i = c0882e2;
                                    c1285g.f13596c.clear();
                                    c1285g.f13597d.clear();
                                    c1285g.f13598e.clear();
                                    break;
                                }
                            }
                            break;
                        case 17:
                            C0882e c0882e3 = c1285g.f13602i;
                            if (i22 == c1285g.f13594a && c0882e3 != null) {
                                int i28 = k5.i(i19);
                                k5.t(4);
                                boolean h5 = k5.h();
                                k5.t(3);
                                int i29 = k5.i(16);
                                int i30 = k5.i(16);
                                k5.i(3);
                                int i31 = k5.i(3);
                                k5.t(2);
                                int i32 = k5.i(i19);
                                int i33 = k5.i(i19);
                                int i34 = k5.i(4);
                                int i35 = k5.i(2);
                                k5.t(2);
                                int i36 = i23 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i36 > 0) {
                                    int i37 = k5.i(i21);
                                    int i38 = k5.i(2);
                                    k5.i(2);
                                    int i39 = k5.i(12);
                                    k5.t(4);
                                    int i40 = k5.i(12);
                                    int i41 = i36 - 6;
                                    if (i38 == 1 || i38 == 2) {
                                        k5.i(i19);
                                        k5.i(i19);
                                        i36 -= 8;
                                    } else {
                                        i36 = i41;
                                    }
                                    sparseArray2.put(i37, new C1284f(i39, i40));
                                    i21 = 16;
                                }
                                C1283e c1283e3 = new C1283e(i28, h5, i29, i30, i31, i32, i33, i34, i35, sparseArray2);
                                SparseArray sparseArray3 = c1285g.f13596c;
                                if (c0882e3.f10554o == 0 && (c1283e2 = (C1283e) sparseArray3.get(i28)) != null) {
                                    int i42 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = c1283e2.f13591j;
                                        if (i42 < sparseArray4.size()) {
                                            c1283e3.f13591j.put(sparseArray4.keyAt(i42), (C1284f) sparseArray4.valueAt(i42));
                                            i42++;
                                        }
                                    }
                                }
                                sparseArray3.put(c1283e3.f13582a, c1283e3);
                                break;
                            }
                            break;
                        case 18:
                            if (i22 != c1285g.f13594a) {
                                if (i22 == c1285g.f13595b) {
                                    C1279a g5 = g(k5, i23);
                                    c1285g.f13599f.put(g5.f13566a, g5);
                                    break;
                                }
                            } else {
                                C1279a g6 = g(k5, i23);
                                c1285g.f13597d.put(g6.f13566a, g6);
                                break;
                            }
                            break;
                        case 19:
                            if (i22 != c1285g.f13594a) {
                                if (i22 == c1285g.f13595b) {
                                    C1281c i43 = i(k5);
                                    c1285g.f13600g.put(i43.f13576a, i43);
                                    break;
                                }
                            } else {
                                C1281c i44 = i(k5);
                                c1285g.f13598e.put(i44.f13576a, i44);
                                break;
                            }
                            break;
                        case 20:
                            if (i22 == c1285g.f13594a) {
                                k5.t(4);
                                boolean h6 = k5.h();
                                k5.t(3);
                                int i45 = k5.i(16);
                                int i46 = k5.i(16);
                                if (h6) {
                                    int i47 = k5.i(16);
                                    int i48 = k5.i(16);
                                    int i49 = k5.i(16);
                                    i15 = i48;
                                    i16 = k5.i(16);
                                    i18 = i49;
                                    i17 = i47;
                                } else {
                                    i15 = i45;
                                    i16 = i46;
                                    i17 = 0;
                                    i18 = 0;
                                }
                                c1285g.f13601h = new C1280b(i45, i46, i17, i15, i18, i16);
                                break;
                            }
                            break;
                    }
                    k5.u(f5 - k5.f());
                }
                i19 = 8;
            }
        }
        C0882e c0882e4 = c1285g.f13602i;
        if (c0882e4 == null) {
            C0580I c0580i = AbstractC0582K.f8806o;
            c1146a = new C1146a(f0.f8859r, -9223372036854775807L, -9223372036854775807L);
        } else {
            C1280b c1280b2 = c1285g.f13601h;
            if (c1280b2 == null) {
                c1280b2 = this.f13609q;
            }
            Bitmap bitmap = this.f13612t;
            Canvas canvas = this.f13608p;
            if (bitmap == null || c1280b2.f13570a + 1 != bitmap.getWidth() || c1280b2.f13571b + 1 != this.f13612t.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(c1280b2.f13570a + 1, c1280b2.f13571b + 1, Bitmap.Config.ARGB_8888);
                this.f13612t = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            int i50 = 0;
            while (true) {
                SparseArray sparseArray5 = (SparseArray) c0882e4.f10555p;
                if (i50 < sparseArray5.size()) {
                    canvas.save();
                    C1282d c1282d = (C1282d) sparseArray5.valueAt(i50);
                    C1283e c1283e4 = (C1283e) c1285g.f13596c.get(sparseArray5.keyAt(i50));
                    int i51 = c1282d.f13580a + c1280b2.f13572c;
                    int i52 = c1282d.f13581b + c1280b2.f13574e;
                    int min = Math.min(c1283e4.f13584c + i51, c1280b2.f13573d);
                    int i53 = c1283e4.f13585d;
                    int i54 = i52 + i53;
                    canvas.clipRect(i51, i52, min, Math.min(i54, c1280b2.f13575f));
                    SparseArray sparseArray6 = c1285g.f13597d;
                    int i55 = c1283e4.f13587f;
                    C1279a c1279a = (C1279a) sparseArray6.get(i55);
                    if (c1279a == null && (c1279a = (C1279a) c1285g.f13599f.get(i55)) == null) {
                        c1279a = this.f13610r;
                    }
                    int i56 = 0;
                    while (true) {
                        SparseArray sparseArray7 = c1283e4.f13591j;
                        if (i56 < sparseArray7.size()) {
                            int keyAt = sparseArray7.keyAt(i56);
                            C1284f c1284f = (C1284f) sparseArray7.valueAt(i56);
                            C0882e c0882e5 = c0882e4;
                            C1281c c1281c = (C1281c) c1285g.f13598e.get(keyAt);
                            if (c1281c == null) {
                                c1281c = (C1281c) c1285g.f13600g.get(keyAt);
                            }
                            if (c1281c != null) {
                                Paint paint = c1281c.f13577b ? null : this.f13606n;
                                c1285g2 = c1285g;
                                int i57 = c1284f.f13592a + i51;
                                int i58 = c1284f.f13593b + i52;
                                i9 = i50;
                                int i59 = c1283e4.f13586e;
                                int i60 = i56;
                                int[] iArr = i59 == 3 ? c1279a.f13569d : i59 == 2 ? c1279a.f13568c : c1279a.f13567b;
                                i10 = i60;
                                arrayList = arrayList2;
                                c1280b = c1280b2;
                                i12 = i53;
                                i11 = i54;
                                i14 = i51;
                                i13 = i52;
                                c1283e = c1283e4;
                                Paint paint2 = paint;
                                f(c1281c.f13578c, iArr, i59, i57, i58, paint2, canvas);
                                f(c1281c.f13579d, iArr, i59, i57, i58 + 1, paint2, canvas);
                            } else {
                                c1280b = c1280b2;
                                arrayList = arrayList2;
                                i9 = i50;
                                c1285g2 = c1285g;
                                i10 = i56;
                                i11 = i54;
                                i12 = i53;
                                i13 = i52;
                                i14 = i51;
                                c1283e = c1283e4;
                            }
                            i56 = i10 + 1;
                            c1283e4 = c1283e;
                            i51 = i14;
                            c0882e4 = c0882e5;
                            c1285g = c1285g2;
                            i50 = i9;
                            c1280b2 = c1280b;
                            i53 = i12;
                            i54 = i11;
                            i52 = i13;
                            arrayList2 = arrayList;
                        } else {
                            C0882e c0882e6 = c0882e4;
                            C1280b c1280b3 = c1280b2;
                            ArrayList arrayList3 = arrayList2;
                            int i61 = i50;
                            C1285g c1285g3 = c1285g;
                            int i62 = i54;
                            int i63 = i53;
                            int i64 = i52;
                            int i65 = i51;
                            C1283e c1283e5 = c1283e4;
                            boolean z4 = c1283e5.f13583b;
                            int i66 = c1283e5.f13584c;
                            if (z4) {
                                int i67 = c1283e5.f13586e;
                                if (i67 == 3) {
                                    i8 = c1279a.f13569d[c1283e5.f13588g];
                                    c5 = 2;
                                } else {
                                    c5 = 2;
                                    i8 = i67 == 2 ? c1279a.f13568c[c1283e5.f13589h] : c1279a.f13567b[c1283e5.f13590i];
                                }
                                Paint paint3 = this.f13607o;
                                paint3.setColor(i8);
                                i7 = i64;
                                canvas.drawRect(i65, i7, i65 + i66, i62, paint3);
                            } else {
                                i7 = i64;
                                c5 = 2;
                            }
                            Bitmap createBitmap2 = Bitmap.createBitmap(this.f13612t, i65, i7, i66, i63);
                            float f6 = c1280b3.f13570a;
                            float f7 = c1280b3.f13571b;
                            arrayList3.add(new C1658b(null, null, null, createBitmap2, i7 / f7, 0, 0, i65 / f6, 0, Integer.MIN_VALUE, -3.4028235E38f, i66 / f6, i63 / f7, false, -16777216, Integer.MIN_VALUE, 0.0f));
                            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas.restore();
                            c1285g = c1285g3;
                            i50 = i61 + 1;
                            c0882e4 = c0882e6;
                            arrayList2 = arrayList3;
                            c1280b2 = c1280b3;
                        }
                    }
                } else {
                    c1146a = new C1146a(arrayList2, -9223372036854775807L, -9223372036854775807L);
                }
            }
        }
        eVar.b(c1146a);
    }

    @Override // n2.m
    public final int m() {
        return 2;
    }
}
