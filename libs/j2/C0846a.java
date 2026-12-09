package j2;

import Q1.C0438j;

/* renamed from: j2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0846a extends C0438j implements f {

    /* renamed from: h, reason: collision with root package name */
    public final int f10342h;

    /* renamed from: i, reason: collision with root package name */
    public final long f10343i;

    public C0846a(long j5, long j6, int i5, int i6, boolean z4) {
        super(j5, j6, i5, i6, z4);
        this.f10342h = i5;
        this.f10343i = j5 == -1 ? -1L : j5;
    }

    @Override // j2.f
    public final long c() {
        return this.f10343i;
    }

    @Override // j2.f
    public final long h(long j5) {
        return (Math.max(0L, j5 - this.f6613b) * 8000000) / this.f6616e;
    }

    @Override // j2.f
    public final int k() {
        return this.f10342h;
    }
}
