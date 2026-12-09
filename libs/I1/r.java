package I1;

import u1.C1530q;

/* loaded from: classes.dex */
public final class r extends Exception {

    /* renamed from: n, reason: collision with root package name */
    public final String f3162n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f3163o;

    /* renamed from: p, reason: collision with root package name */
    public final n f3164p;

    /* renamed from: q, reason: collision with root package name */
    public final String f3165q;

    public r(C1530q c1530q, y yVar, boolean z4, int i5) {
        this("Decoder init failed: [" + i5 + "], " + c1530q, yVar, c1530q.f15478n, z4, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i5 < 0 ? "neg_" : "") + Math.abs(i5));
    }

    public r(String str, Throwable th, String str2, boolean z4, n nVar, String str3) {
        super(str, th);
        this.f3162n = str2;
        this.f3163o = z4;
        this.f3164p = nVar;
        this.f3165q = str3;
    }
}
