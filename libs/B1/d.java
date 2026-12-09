package B1;

import j3.C0866m;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import x1.y;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final b f346a;

    /* renamed from: b, reason: collision with root package name */
    public final long f347b;

    /* renamed from: c, reason: collision with root package name */
    public final int f348c;

    /* renamed from: d, reason: collision with root package name */
    public A1.o f349d;

    /* renamed from: e, reason: collision with root package name */
    public long f350e;

    /* renamed from: f, reason: collision with root package name */
    public File f351f;

    /* renamed from: g, reason: collision with root package name */
    public OutputStream f352g;

    /* renamed from: h, reason: collision with root package name */
    public long f353h;

    /* renamed from: i, reason: collision with root package name */
    public long f354i;

    /* renamed from: j, reason: collision with root package name */
    public r f355j;

    public d(b bVar) {
        bVar.getClass();
        this.f346a = bVar;
        this.f347b = 5242880L;
        this.f348c = 20480;
    }

    public final void a() {
        OutputStream outputStream = this.f352g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            y.g(this.f352g);
            this.f352g = null;
            File file = this.f351f;
            this.f351f = null;
            long j5 = this.f353h;
            u uVar = (u) this.f346a;
            synchronized (uVar) {
                if (file.exists()) {
                    if (j5 == 0) {
                        file.delete();
                        return;
                    }
                    v b5 = v.b(file, j5, -9223372036854775807L, uVar.f422c);
                    b5.getClass();
                    l h5 = uVar.f422c.h(b5.f381n);
                    h5.getClass();
                    x1.c.i(h5.c(b5.f382o, b5.f383p));
                    long a5 = p.a(h5.f400e);
                    if (a5 != -1) {
                        x1.c.i(b5.f382o + b5.f383p <= a5);
                    }
                    if (uVar.f423d != null) {
                        try {
                            uVar.f423d.e(b5.f383p, b5.f386s, file.getName());
                        } catch (IOException e5) {
                            throw new IOException(e5);
                        }
                    }
                    uVar.b(b5);
                    try {
                        uVar.f422c.o();
                        uVar.notifyAll();
                    } catch (IOException e6) {
                        throw new IOException(e6);
                    }
                }
            }
        } catch (Throwable th) {
            y.g(this.f352g);
            this.f352g = null;
            File file2 = this.f351f;
            this.f351f = null;
            file2.delete();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [B1.r, java.io.BufferedOutputStream] */
    public final void b(A1.o oVar) {
        File c5;
        long j5 = oVar.f89g;
        long min = j5 == -1 ? -1L : Math.min(j5 - this.f354i, this.f350e);
        b bVar = this.f346a;
        String str = oVar.f90h;
        int i5 = y.f16720a;
        long j6 = oVar.f88f + this.f354i;
        u uVar = (u) bVar;
        synchronized (uVar) {
            try {
                uVar.d();
                l h5 = uVar.f422c.h(str);
                h5.getClass();
                x1.c.i(h5.c(j6, min));
                if (!uVar.f420a.exists()) {
                    u.e(uVar.f420a);
                    uVar.m();
                }
                C0866m c0866m = uVar.f421b;
                c0866m.getClass();
                C3.l.f(str, "key");
                if (min != -1) {
                    c0866m.a(uVar, min);
                }
                File file = new File(uVar.f420a, Integer.toString(uVar.f425f.nextInt(10)));
                if (!file.exists()) {
                    u.e(file);
                }
                c5 = v.c(file, h5.f396a, j6, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f351f = c5;
        FileOutputStream fileOutputStream = new FileOutputStream(this.f351f);
        if (this.f348c > 0) {
            r rVar = this.f355j;
            if (rVar == null) {
                this.f355j = new BufferedOutputStream(fileOutputStream, this.f348c);
            } else {
                rVar.b(fileOutputStream);
            }
            this.f352g = this.f355j;
        } else {
            this.f352g = fileOutputStream;
        }
        this.f353h = 0L;
    }
}
