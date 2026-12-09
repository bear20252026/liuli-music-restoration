package l2;

import Q1.I;
import Q1.q;
import j3.C0853D;
import x1.r;

/* renamed from: l2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0953h {

    /* renamed from: b, reason: collision with root package name */
    public I f11055b;

    /* renamed from: c, reason: collision with root package name */
    public q f11056c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0951f f11057d;

    /* renamed from: e, reason: collision with root package name */
    public long f11058e;

    /* renamed from: f, reason: collision with root package name */
    public long f11059f;

    /* renamed from: g, reason: collision with root package name */
    public long f11060g;

    /* renamed from: h, reason: collision with root package name */
    public int f11061h;

    /* renamed from: i, reason: collision with root package name */
    public int f11062i;

    /* renamed from: k, reason: collision with root package name */
    public long f11064k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11065l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11066m;

    /* renamed from: a, reason: collision with root package name */
    public final A1.q f11054a = new A1.q(1);

    /* renamed from: j, reason: collision with root package name */
    public C0853D f11063j = new Object();

    public void a(long j5) {
        this.f11060g = j5;
    }

    public abstract long b(r rVar);

    public abstract boolean c(r rVar, long j5, C0853D c0853d);

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, j3.D] */
    public void d(boolean z4) {
        if (z4) {
            this.f11063j = new Object();
            this.f11059f = 0L;
            this.f11061h = 0;
        } else {
            this.f11061h = 1;
        }
        this.f11058e = -1L;
        this.f11060g = 0L;
    }
}
