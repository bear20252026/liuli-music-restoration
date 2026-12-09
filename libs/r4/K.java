package r4;

import e1.AbstractC0672c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class K extends n {

    /* renamed from: e, reason: collision with root package name */
    public static final y f14132e;

    /* renamed from: b, reason: collision with root package name */
    public final y f14133b;

    /* renamed from: c, reason: collision with root package name */
    public final n f14134c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f14135d;

    static {
        String str = y.f14190o;
        f14132e = d.F.v("/", false);
    }

    public K(y yVar, n nVar, LinkedHashMap linkedHashMap) {
        C3.l.f(nVar, "fileSystem");
        this.f14133b = yVar;
        this.f14134c = nVar;
        this.f14135d = linkedHashMap;
    }

    @Override // r4.n
    public final F a(y yVar) {
        C3.l.f(yVar, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // r4.n
    public final void b(y yVar, y yVar2) {
        C3.l.f(yVar, "source");
        C3.l.f(yVar2, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // r4.n
    public final void c(y yVar) {
        throw new IOException("zip file systems are read-only");
    }

    @Override // r4.n
    public final void d(y yVar) {
        C3.l.f(yVar, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // r4.n
    public final List g(y yVar) {
        C3.l.f(yVar, "dir");
        y yVar2 = f14132e;
        yVar2.getClass();
        s4.f fVar = (s4.f) this.f14135d.get(s4.c.b(yVar2, yVar, true));
        if (fVar != null) {
            return AbstractC1306n.F0(fVar.f14730q);
        }
        throw new IOException("not a directory: " + yVar);
    }

    @Override // r4.n
    public final m i(y yVar) {
        Long valueOf;
        Long l5;
        Long l6;
        Long valueOf2;
        Throwable th;
        Throwable th2;
        s4.f fVar;
        C3.l.f(yVar, "path");
        y yVar2 = f14132e;
        yVar2.getClass();
        s4.f fVar2 = (s4.f) this.f14135d.get(s4.c.b(yVar2, yVar, true));
        if (fVar2 == null) {
            return null;
        }
        long j5 = fVar2.f14721h;
        if (j5 != -1) {
            t j6 = this.f14134c.j(this.f14133b);
            try {
                B n5 = e3.f.n(j6.c(j5));
                try {
                    fVar = s4.b.f(n5, fVar2);
                    C3.l.c(fVar);
                    try {
                        n5.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        n5.close();
                    } catch (Throwable th5) {
                        AbstractC0672c.k(th4, th5);
                    }
                    th2 = th4;
                    fVar = null;
                }
            } catch (Throwable th6) {
                th = th6;
                if (j6 != null) {
                    try {
                        j6.close();
                    } catch (Throwable th7) {
                        AbstractC0672c.k(th, th7);
                    }
                }
                fVar2 = null;
            }
            if (th2 != null) {
                throw th2;
            }
            try {
                j6.close();
                th = null;
            } catch (Throwable th8) {
                th = th8;
            }
            th = th;
            fVar2 = fVar;
            if (th != null) {
                throw th;
            }
        }
        boolean z4 = fVar2.f14715b;
        boolean z5 = !z4;
        Long valueOf3 = z4 ? null : Long.valueOf(fVar2.f14719f);
        Long l7 = fVar2.f14726m;
        if (l7 != null) {
            valueOf = Long.valueOf((l7.longValue() / 10000) - 11644473600000L);
        } else {
            valueOf = fVar2.f14729p != null ? Long.valueOf(r2.intValue() * 1000) : null;
        }
        Long l8 = fVar2.f14724k;
        if (l8 != null) {
            l5 = Long.valueOf((l8.longValue() / 10000) - 11644473600000L);
        } else {
            if (fVar2.f14727n != null) {
                l5 = Long.valueOf(r3.intValue() * 1000);
            } else {
                int i5 = fVar2.f14723j;
                if (i5 == -1 || i5 == -1) {
                    l5 = null;
                } else {
                    int i6 = fVar2.f14722i;
                    int i7 = (i6 >> 5) & 15;
                    GregorianCalendar gregorianCalendar = new GregorianCalendar();
                    gregorianCalendar.set(14, 0);
                    gregorianCalendar.set(((i6 >> 9) & 127) + 1980, i7 - 1, i6 & 31, (i5 >> 11) & 31, (i5 >> 5) & 63, (i5 & 31) << 1);
                    l5 = Long.valueOf(gregorianCalendar.getTime().getTime());
                }
            }
        }
        Long l9 = fVar2.f14725l;
        if (l9 != null) {
            valueOf2 = Long.valueOf((l9.longValue() / 10000) - 11644473600000L);
        } else {
            if (fVar2.f14728o == null) {
                l6 = null;
                return new m(z5, z4, null, valueOf3, valueOf, l5, l6);
            }
            valueOf2 = Long.valueOf(r0.intValue() * 1000);
        }
        l6 = valueOf2;
        return new m(z5, z4, null, valueOf3, valueOf, l5, l6);
    }

    @Override // r4.n
    public final t j(y yVar) {
        C3.l.f(yVar, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // r4.n
    public final F k(y yVar) {
        C3.l.f(yVar, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // r4.n
    public final H l(y yVar) {
        Throwable th;
        B b5;
        C3.l.f(yVar, "file");
        y yVar2 = f14132e;
        yVar2.getClass();
        s4.f fVar = (s4.f) this.f14135d.get(s4.c.b(yVar2, yVar, true));
        if (fVar == null) {
            throw new FileNotFoundException("no such file: " + yVar);
        }
        t j5 = this.f14134c.j(this.f14133b);
        try {
            b5 = e3.f.n(j5.c(fVar.f14721h));
            try {
                j5.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (j5 != null) {
                try {
                    j5.close();
                } catch (Throwable th4) {
                    AbstractC0672c.k(th3, th4);
                }
            }
            th = th3;
            b5 = null;
        }
        if (th != null) {
            throw th;
        }
        C3.l.f(b5, "<this>");
        s4.b.f(b5, null);
        int i5 = fVar.f14720g;
        long j6 = fVar.f14719f;
        if (i5 == 0) {
            return new s4.d(b5, j6, true);
        }
        return new s4.d(new s(e3.f.n(new s4.d(b5, fVar.f14718e, true)), new Inflater(true)), j6, false);
    }
}
