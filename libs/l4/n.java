package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class n extends h4.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f11447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f11448f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, p pVar, long j5) {
        super(str, true);
        this.f11447e = pVar;
        this.f11448f = j5;
    }

    @Override // h4.a
    public final long a() {
        p pVar;
        boolean z4;
        synchronized (this.f11447e) {
            pVar = this.f11447e;
            long j5 = pVar.f11453A;
            long j6 = pVar.f11477z;
            if (j5 < j6) {
                z4 = true;
            } else {
                pVar.f11477z = j6 + 1;
                z4 = false;
            }
        }
        if (z4) {
            pVar.b(2, 2, null);
            return -1L;
        }
        try {
            pVar.f11462L.i(1, 0, false);
        } catch (IOException e5) {
            pVar.b(2, 2, e5);
        }
        return this.f11448f;
    }
}
