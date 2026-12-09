package H1;

import C1.i;
import G.C0188q;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import n2.AbstractC1155j;
import n2.C1148c;
import n2.C1151f;
import n2.C1154i;
import n2.InterfaceC1149d;
import n2.InterfaceC1150e;
import n2.m;

/* loaded from: classes.dex */
public final class b implements InterfaceC1150e, C1.d {

    /* renamed from: a, reason: collision with root package name */
    public final i f2982a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2983b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f2984c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f2985d;

    /* renamed from: e, reason: collision with root package name */
    public final C1.g[] f2986e;

    /* renamed from: f, reason: collision with root package name */
    public final C1.h[] f2987f;

    /* renamed from: g, reason: collision with root package name */
    public int f2988g;

    /* renamed from: h, reason: collision with root package name */
    public int f2989h;

    /* renamed from: i, reason: collision with root package name */
    public C1.g f2990i;

    /* renamed from: j, reason: collision with root package name */
    public C1.e f2991j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2992k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2993l;

    /* renamed from: m, reason: collision with root package name */
    public long f2994m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2995n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f2996o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(m mVar) {
        this(new C1154i[2], new AbstractC1155j[2]);
        this.f2995n = 1;
        int i5 = this.f2988g;
        C1.g[] gVarArr = this.f2986e;
        x1.c.i(i5 == gVarArr.length);
        for (C1.g gVar : gVarArr) {
            gVar.g(1024);
        }
        this.f2996o = mVar;
    }

    @Override // C1.d
    public final void a() {
        synchronized (this.f2983b) {
            this.f2993l = true;
            this.f2983b.notify();
        }
        try {
            this.f2982a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // C1.d
    public final void c(long j5) {
        boolean z4;
        synchronized (this.f2983b) {
            try {
                if (this.f2988g != this.f2986e.length && !this.f2992k) {
                    z4 = false;
                    x1.c.i(z4);
                    this.f2994m = j5;
                }
                z4 = true;
                x1.c.i(z4);
                this.f2994m = j5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // n2.InterfaceC1150e
    public void d(long j5) {
    }

    @Override // C1.d
    public final Object f() {
        C1.g gVar;
        synchronized (this.f2983b) {
            try {
                C1.e eVar = this.f2991j;
                if (eVar != null) {
                    throw eVar;
                }
                x1.c.i(this.f2990i == null);
                int i5 = this.f2988g;
                if (i5 == 0) {
                    gVar = null;
                } else {
                    C1.g[] gVarArr = this.f2986e;
                    int i6 = i5 - 1;
                    this.f2988g = i6;
                    gVar = gVarArr[i6];
                }
                this.f2990i = gVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @Override // C1.d
    public final void flush() {
        synchronized (this.f2983b) {
            try {
                this.f2992k = true;
                C1.g gVar = this.f2990i;
                if (gVar != null) {
                    gVar.e();
                    int i5 = this.f2988g;
                    this.f2988g = i5 + 1;
                    this.f2986e[i5] = gVar;
                    this.f2990i = null;
                }
                while (!this.f2984c.isEmpty()) {
                    C1.g gVar2 = (C1.g) this.f2984c.removeFirst();
                    gVar2.e();
                    int i6 = this.f2988g;
                    this.f2988g = i6 + 1;
                    this.f2986e[i6] = gVar2;
                }
                while (!this.f2985d.isEmpty()) {
                    ((C1.h) this.f2985d.removeFirst()).f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C1.g g() {
        switch (this.f2995n) {
            case 0:
                return new C1.g(1);
            default:
                return new C1.g(1);
        }
    }

    public final C1.h h() {
        switch (this.f2995n) {
            case 0:
                return new a(this);
            default:
                return new C1148c(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [C1.e, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v2, types: [C1.e, java.lang.Exception] */
    public final C1.e i(Throwable th) {
        switch (this.f2995n) {
            case 0:
                return new Exception("Unexpected decode error", th);
            default:
                return new Exception("Unexpected decode error", th);
        }
    }

    public final C1.e j(C1.g gVar, C1.h hVar, boolean z4) {
        switch (this.f2995n) {
            case 0:
                a aVar = (a) hVar;
                try {
                    ByteBuffer byteBuffer = gVar.f1142r;
                    byteBuffer.getClass();
                    x1.c.i(byteBuffer.hasArray());
                    x1.c.d(byteBuffer.arrayOffset() == 0);
                    C0188q c0188q = (C0188q) this.f2996o;
                    byte[] array = byteBuffer.array();
                    int remaining = byteBuffer.remaining();
                    c0188q.getClass();
                    aVar.f2980r = C0188q.k(array, remaining);
                    aVar.f1148p = gVar.f1144t;
                    return null;
                } catch (d e5) {
                    return e5;
                }
            default:
                C1154i c1154i = (C1154i) gVar;
                AbstractC1155j abstractC1155j = (AbstractC1155j) hVar;
                try {
                    ByteBuffer byteBuffer2 = c1154i.f1142r;
                    byteBuffer2.getClass();
                    byte[] array2 = byteBuffer2.array();
                    int limit = byteBuffer2.limit();
                    m mVar = (m) this.f2996o;
                    if (z4) {
                        mVar.a();
                    }
                    InterfaceC1149d h5 = mVar.h(array2, 0, limit);
                    long j5 = c1154i.f1144t;
                    long j6 = c1154i.f12740x;
                    abstractC1155j.f1148p = j5;
                    abstractC1155j.f12741r = h5;
                    if (j6 != Long.MAX_VALUE) {
                        j5 = j6;
                    }
                    abstractC1155j.f12742s = j5;
                    abstractC1155j.f1149q = false;
                    return null;
                } catch (C1151f e6) {
                    return e6;
                }
        }
    }

    public final boolean k() {
        boolean z4;
        C1.e i5;
        synchronized (this.f2983b) {
            while (!this.f2993l) {
                try {
                    if (!this.f2984c.isEmpty() && this.f2989h > 0) {
                        break;
                    }
                    this.f2983b.wait();
                } finally {
                }
            }
            if (this.f2993l) {
                return false;
            }
            C1.g gVar = (C1.g) this.f2984c.removeFirst();
            C1.h[] hVarArr = this.f2987f;
            int i6 = this.f2989h - 1;
            this.f2989h = i6;
            C1.h hVar = hVarArr[i6];
            boolean z5 = this.f2992k;
            this.f2992k = false;
            if (gVar.c(4)) {
                hVar.a(4);
            } else {
                hVar.f1148p = gVar.f1144t;
                if (gVar.c(134217728)) {
                    hVar.a(134217728);
                }
                long j5 = gVar.f1144t;
                synchronized (this.f2983b) {
                    long j6 = this.f2994m;
                    if (j6 != -9223372036854775807L && j5 < j6) {
                        z4 = false;
                    }
                    z4 = true;
                }
                if (!z4) {
                    hVar.f1149q = true;
                }
                try {
                    i5 = j(gVar, hVar, z5);
                } catch (OutOfMemoryError e5) {
                    i5 = i(e5);
                } catch (RuntimeException e6) {
                    i5 = i(e6);
                }
                if (i5 != null) {
                    synchronized (this.f2983b) {
                        this.f2991j = i5;
                    }
                    return false;
                }
            }
            synchronized (this.f2983b) {
                try {
                    if (this.f2992k) {
                        hVar.f();
                    } else if (hVar.f1149q) {
                        hVar.f();
                    } else {
                        this.f2985d.addLast(hVar);
                    }
                    gVar.e();
                    int i7 = this.f2988g;
                    this.f2988g = i7 + 1;
                    this.f2986e[i7] = gVar;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // C1.d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final C1.h e() {
        synchronized (this.f2983b) {
            try {
                C1.e eVar = this.f2991j;
                if (eVar != null) {
                    throw eVar;
                }
                if (this.f2985d.isEmpty()) {
                    return null;
                }
                return (C1.h) this.f2985d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // C1.d
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void b(C1.g gVar) {
        synchronized (this.f2983b) {
            try {
                C1.e eVar = this.f2991j;
                if (eVar != null) {
                    throw eVar;
                }
                x1.c.d(gVar == this.f2990i);
                this.f2984c.addLast(gVar);
                if (!this.f2984c.isEmpty() && this.f2989h > 0) {
                    this.f2983b.notify();
                }
                this.f2990i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(C1.h hVar) {
        synchronized (this.f2983b) {
            hVar.e();
            int i5 = this.f2989h;
            this.f2989h = i5 + 1;
            this.f2987f[i5] = hVar;
            if (!this.f2984c.isEmpty() && this.f2989h > 0) {
                this.f2983b.notify();
            }
        }
    }

    public b(C1.g[] gVarArr, C1.h[] hVarArr) {
        this.f2983b = new Object();
        this.f2994m = -9223372036854775807L;
        this.f2984c = new ArrayDeque();
        this.f2985d = new ArrayDeque();
        this.f2986e = gVarArr;
        this.f2988g = gVarArr.length;
        for (int i5 = 0; i5 < this.f2988g; i5++) {
            this.f2986e[i5] = g();
        }
        this.f2987f = hVarArr;
        this.f2989h = hVarArr.length;
        for (int i6 = 0; i6 < this.f2989h; i6++) {
            this.f2987f[i6] = h();
        }
        i iVar = new i(this);
        this.f2982a = iVar;
        iVar.start();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(C0188q c0188q) {
        this(new C1.g[1], new a[1]);
        this.f2995n = 0;
        this.f2996o = c0188q;
    }
}
