package N2;

import java.io.IOException;
import r4.C1392h;
import r4.F;
import r4.o;

/* loaded from: classes.dex */
public final class h extends o {

    /* renamed from: o, reason: collision with root package name */
    public final B3.c f6012o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f6013p;

    public h(F f5, b bVar) {
        super(f5);
        this.f6012o = bVar;
    }

    @Override // r4.o, r4.F, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e5) {
            this.f6013p = true;
            this.f6012o.invoke(e5);
        }
    }

    @Override // r4.o, r4.F
    public final void e(C1392h c1392h, long j5) {
        if (this.f6013p) {
            c1392h.l(j5);
            return;
        }
        try {
            super.e(c1392h, j5);
        } catch (IOException e5) {
            this.f6013p = true;
            this.f6012o.invoke(e5);
        }
    }

    @Override // r4.o, r4.F, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e5) {
            this.f6013p = true;
            this.f6012o.invoke(e5);
        }
    }
}
