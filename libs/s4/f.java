package s4;

import C3.l;
import java.util.ArrayList;
import r4.y;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final y f14714a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14715b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14716c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14717d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14718e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14719f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14720g;

    /* renamed from: h, reason: collision with root package name */
    public final long f14721h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14722i;

    /* renamed from: j, reason: collision with root package name */
    public final int f14723j;

    /* renamed from: k, reason: collision with root package name */
    public final Long f14724k;

    /* renamed from: l, reason: collision with root package name */
    public final Long f14725l;

    /* renamed from: m, reason: collision with root package name */
    public final Long f14726m;

    /* renamed from: n, reason: collision with root package name */
    public final Integer f14727n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f14728o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f14729p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f14730q;

    public f(y yVar, boolean z4, String str, long j5, long j6, long j7, int i5, long j8, int i6, int i7, Long l5, Long l6, Long l7, Integer num, Integer num2, Integer num3) {
        l.f(yVar, "canonicalPath");
        l.f(str, "comment");
        this.f14714a = yVar;
        this.f14715b = z4;
        this.f14716c = str;
        this.f14717d = j5;
        this.f14718e = j6;
        this.f14719f = j7;
        this.f14720g = i5;
        this.f14721h = j8;
        this.f14722i = i6;
        this.f14723j = i7;
        this.f14724k = l5;
        this.f14725l = l6;
        this.f14726m = l7;
        this.f14727n = num;
        this.f14728o = num2;
        this.f14729p = num3;
        this.f14730q = new ArrayList();
    }

    public /* synthetic */ f(y yVar, boolean z4, String str, long j5, long j6, long j7, int i5, long j8, int i6, int i7, Long l5, Long l6, Long l7, int i8) {
        this(yVar, z4, (i8 & 4) != 0 ? "" : str, (i8 & 8) != 0 ? -1L : j5, (i8 & 16) != 0 ? -1L : j6, (i8 & 32) != 0 ? -1L : j7, (i8 & 64) != 0 ? -1 : i5, (i8 & 128) != 0 ? -1L : j8, (i8 & 256) != 0 ? -1 : i6, (i8 & 512) != 0 ? -1 : i7, (i8 & 1024) != 0 ? null : l5, (i8 & 2048) != 0 ? null : l6, (i8 & 4096) != 0 ? null : l7, null, null, null);
    }
}
