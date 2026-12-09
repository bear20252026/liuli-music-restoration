package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public final class o extends h4.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f11449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11450f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f11451g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, p pVar, int i5, long j5) {
        super(str, true);
        this.f11449e = pVar;
        this.f11450f = i5;
        this.f11451g = j5;
    }

    @Override // h4.a
    public final long a() {
        p pVar = this.f11449e;
        try {
            pVar.f11462L.o(this.f11451g, this.f11450f);
            return -1L;
        } catch (IOException e5) {
            pVar.c(e5);
            return -1L;
        }
    }
}
