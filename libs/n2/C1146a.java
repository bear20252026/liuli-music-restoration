package n2;

import c3.AbstractC0582K;
import java.util.List;

/* renamed from: n2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1146a {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0582K f12718a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12719b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12720c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12721d;

    public C1146a(List list, long j5, long j6) {
        this.f12718a = AbstractC0582K.k(list);
        this.f12719b = j5;
        this.f12720c = j6;
        long j7 = -9223372036854775807L;
        if (j5 != -9223372036854775807L && j6 != -9223372036854775807L) {
            j7 = j5 + j6;
        }
        this.f12721d = j7;
    }
}
