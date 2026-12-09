package h0;

import G.C0188q;

/* renamed from: h0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0761d {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f9800a;

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f9801b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0774q f9802c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0774q f9803d;

    /* renamed from: e, reason: collision with root package name */
    public static final C0774q f9804e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0774q f9805f;

    /* renamed from: g, reason: collision with root package name */
    public static final C0774q f9806g;

    /* renamed from: h, reason: collision with root package name */
    public static final C0774q f9807h;

    /* renamed from: i, reason: collision with root package name */
    public static final C0774q f9808i;

    /* renamed from: j, reason: collision with root package name */
    public static final C0774q f9809j;

    /* renamed from: k, reason: collision with root package name */
    public static final C0774q f9810k;

    /* renamed from: l, reason: collision with root package name */
    public static final C0774q f9811l;

    /* renamed from: m, reason: collision with root package name */
    public static final C0774q f9812m;

    /* renamed from: n, reason: collision with root package name */
    public static final C0774q f9813n;

    /* renamed from: o, reason: collision with root package name */
    public static final C0774q f9814o;

    /* renamed from: p, reason: collision with root package name */
    public static final C0774q f9815p;

    /* renamed from: q, reason: collision with root package name */
    public static final C0768k f9816q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0768k f9817r;

    /* renamed from: s, reason: collision with root package name */
    public static final C0774q f9818s;

    /* renamed from: t, reason: collision with root package name */
    public static final C0769l f9819t;

    /* renamed from: u, reason: collision with root package name */
    public static final AbstractC0760c[] f9820u;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19, types: [h0.l, h0.c] */
    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f9800a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f9801b = fArr2;
        C0775r c0775r = new C0775r(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C0775r c0775r2 = new C0775r(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C0776s c0776s = AbstractC0767j.f9832d;
        C0774q c0774q = new C0774q("sRGB IEC61966-2.1", fArr, c0776s, c0775r, 0);
        f9802c = c0774q;
        C0774q c0774q2 = new C0774q("sRGB IEC61966-2.1 (Linear)", fArr, c0776s, 1.0d, 0.0f, 1.0f, 1);
        f9803d = c0774q2;
        C0774q c0774q3 = new C0774q("scRGB-nl IEC 61966-2-2:2003", fArr, c0776s, null, new C0188q(20), new C0188q(21), -0.799f, 2.399f, c0775r, 2);
        f9804e = c0774q3;
        C0774q c0774q4 = new C0774q("scRGB IEC 61966-2-2:2003", fArr, c0776s, 1.0d, -0.5f, 7.499f, 3);
        f9805f = c0774q4;
        C0774q c0774q5 = new C0774q("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c0776s, new C0775r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        f9806g = c0774q5;
        C0774q c0774q6 = new C0774q("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c0776s, new C0775r(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        f9807h = c0774q6;
        C0774q c0774q7 = new C0774q("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C0776s(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f9808i = c0774q7;
        C0774q c0774q8 = new C0774q("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c0776s, c0775r, 7);
        f9809j = c0774q8;
        C0774q c0774q9 = new C0774q("NTSC (1953)", fArr2, AbstractC0767j.f9829a, new C0775r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        f9810k = c0774q9;
        C0774q c0774q10 = new C0774q("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c0776s, new C0775r(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        f9811l = c0774q10;
        C0774q c0774q11 = new C0774q("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c0776s, 2.2d, 0.0f, 1.0f, 10);
        f9812m = c0774q11;
        C0774q c0774q12 = new C0774q("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC0767j.f9830b, new C0775r(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        f9813n = c0774q12;
        C0776s c0776s2 = AbstractC0767j.f9831c;
        C0774q c0774q13 = new C0774q("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c0776s2, 1.0d, -65504.0f, 65504.0f, 12);
        f9814o = c0774q13;
        C0774q c0774q14 = new C0774q("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c0776s2, 1.0d, -65504.0f, 65504.0f, 13);
        f9815p = c0774q14;
        C0768k c0768k = new C0768k(14, 1, AbstractC0759b.f9793b, "Generic XYZ");
        f9816q = c0768k;
        long j5 = AbstractC0759b.f9794c;
        C0768k c0768k2 = new C0768k(15, 0, j5, "Generic L*a*b*");
        f9817r = c0768k2;
        C0774q c0774q15 = new C0774q("None", fArr, c0776s, c0775r2, 16);
        f9818s = c0774q15;
        ?? abstractC0760c = new AbstractC0760c("Oklab", j5, 17);
        f9819t = abstractC0760c;
        f9820u = new AbstractC0760c[]{c0774q, c0774q2, c0774q3, c0774q4, c0774q5, c0774q6, c0774q7, c0774q8, c0774q9, c0774q10, c0774q11, c0774q12, c0774q13, c0774q14, c0768k, c0768k2, c0774q15, abstractC0760c};
    }
}
