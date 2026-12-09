package i2;

import Q1.C0439k;
import h1.C0792h;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f10003a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f10004b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final e f10005c = new e();

    /* renamed from: d, reason: collision with root package name */
    public C0792h f10006d;

    /* renamed from: e, reason: collision with root package name */
    public int f10007e;

    /* renamed from: f, reason: collision with root package name */
    public int f10008f;

    /* renamed from: g, reason: collision with root package name */
    public long f10009g;

    public final long a(C0439k c0439k, int i5) {
        c0439k.a(this.f10003a, 0, i5, false);
        long j5 = 0;
        for (int i6 = 0; i6 < i5; i6++) {
            j5 = (j5 << 8) | (r0[i6] & 255);
        }
        return j5;
    }
}
