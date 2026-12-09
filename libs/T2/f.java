package T2;

import C3.l;
import E.v;
import V2.n;
import d.F;
import java.io.IOException;
import java.util.ArrayList;
import k2.C0882e;
import l4.C0985b;
import l4.s;
import l4.z;
import n.AbstractC1140a;
import p3.AbstractC1304l;
import r4.B;
import r4.C1395k;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7230a;

    /* renamed from: b, reason: collision with root package name */
    public int f7231b;

    /* renamed from: c, reason: collision with root package name */
    public int f7232c;

    /* renamed from: d, reason: collision with root package name */
    public int f7233d;

    /* renamed from: e, reason: collision with root package name */
    public int f7234e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f7235f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f7236g;

    /* renamed from: h, reason: collision with root package name */
    public Object f7237h;

    public f(int i5, v vVar) {
        this.f7230a = 0;
        this.f7237h = vVar;
        this.f7230a = 0;
        this.f7231b = i5;
        if (i5 > 0) {
            this.f7235f = new n(1);
            this.f7236g = new F(13);
        } else {
            AbstractC1140a.c("maxSize <= 0");
            throw null;
        }
    }

    public void a(Object obj, Object obj2, Object obj3) {
        e eVar = (e) obj2;
        ((i) ((v) this.f7237h).f1834o).l((b) obj, eVar.f7227a, eVar.f7228b, eVar.f7229c);
    }

    public int b(int i5) {
        int i6;
        int i7 = 0;
        if (i5 > 0) {
            int length = ((C0985b[]) this.f7237h).length;
            while (true) {
                length--;
                i6 = this.f7232c;
                if (length < i6 || i5 <= 0) {
                    break;
                }
                C0985b c0985b = ((C0985b[]) this.f7237h)[length];
                l.c(c0985b);
                int i8 = c0985b.f11409c;
                i5 -= i8;
                this.f7234e -= i8;
                this.f7233d--;
                i7++;
            }
            C0985b[] c0985bArr = (C0985b[]) this.f7237h;
            System.arraycopy(c0985bArr, i6 + 1, c0985bArr, i6 + 1 + i7, this.f7233d);
            this.f7232c += i7;
        }
        return i7;
    }

    public Object c(Object obj) {
        l.f(obj, "key");
        synchronized (((F) this.f7236g)) {
            n nVar = (n) this.f7235f;
            nVar.getClass();
            Object obj2 = nVar.f7483a.get(obj);
            if (obj2 != null) {
                this.f7233d++;
                return obj2;
            }
            this.f7234e++;
            return null;
        }
    }

    public C1395k d(int i5) {
        if (i5 >= 0) {
            C0985b[] c0985bArr = l4.d.f11419a;
            if (i5 <= c0985bArr.length - 1) {
                return c0985bArr[i5].f11407a;
            }
        }
        int length = this.f7232c + 1 + (i5 - l4.d.f11419a.length);
        if (length >= 0) {
            C0985b[] c0985bArr2 = (C0985b[]) this.f7237h;
            if (length < c0985bArr2.length) {
                C0985b c0985b = c0985bArr2[length];
                l.c(c0985b);
                return c0985b.f11407a;
            }
        }
        throw new IOException("Header index too large " + (i5 + 1));
    }

    public void e(C0985b c0985b) {
        ((ArrayList) this.f7235f).add(c0985b);
        int i5 = this.f7231b;
        int i6 = c0985b.f11409c;
        if (i6 > i5) {
            AbstractC1304l.O(0, r7.length, null, (C0985b[]) this.f7237h);
            this.f7232c = ((C0985b[]) this.f7237h).length - 1;
            this.f7233d = 0;
            this.f7234e = 0;
            return;
        }
        b((this.f7234e + i6) - i5);
        int i7 = this.f7233d + 1;
        C0985b[] c0985bArr = (C0985b[]) this.f7237h;
        if (i7 > c0985bArr.length) {
            C0985b[] c0985bArr2 = new C0985b[c0985bArr.length * 2];
            System.arraycopy(c0985bArr, 0, c0985bArr2, c0985bArr.length, c0985bArr.length);
            this.f7232c = ((C0985b[]) this.f7237h).length - 1;
            this.f7237h = c0985bArr2;
        }
        int i8 = this.f7232c;
        this.f7232c = i8 - 1;
        ((C0985b[]) this.f7237h)[i8] = c0985b;
        this.f7233d++;
        this.f7234e += i6;
    }

    public void f(Object obj, Object obj2) {
        Object put;
        l.f(obj, "key");
        synchronized (((F) this.f7236g)) {
            this.f7232c += i(obj, obj2);
            n nVar = (n) this.f7235f;
            nVar.getClass();
            put = nVar.f7483a.put(obj, obj2);
            if (put != null) {
                this.f7232c -= i(obj, put);
            }
        }
        if (put != null) {
            a(obj, put, obj2);
        }
        k(this.f7231b);
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [r4.h, java.lang.Object] */
    public C1395k g() {
        int i5;
        B b5 = (B) this.f7236g;
        byte readByte = b5.readByte();
        byte[] bArr = f4.b.f9556a;
        int i6 = readByte & 255;
        int i7 = 0;
        boolean z4 = (readByte & 128) == 128;
        long h5 = h(i6, 127);
        if (!z4) {
            return b5.k(h5);
        }
        ?? obj = new Object();
        int[] iArr = z.f11529a;
        l.f(b5, "source");
        C0882e c0882e = z.f11531c;
        C0882e c0882e2 = c0882e;
        int i8 = 0;
        for (long j5 = 0; j5 < h5; j5++) {
            byte readByte2 = b5.readByte();
            byte[] bArr2 = f4.b.f9556a;
            i7 = (i7 << 8) | (readByte2 & 255);
            i8 += 8;
            while (i8 >= 8) {
                C0882e[] c0882eArr = (C0882e[]) c0882e2.f10555p;
                l.c(c0882eArr);
                c0882e2 = c0882eArr[(i7 >>> (i8 - 8)) & 255];
                l.c(c0882e2);
                if (((C0882e[]) c0882e2.f10555p) == null) {
                    obj.Q(c0882e2.f10553n);
                    i8 -= c0882e2.f10554o;
                    c0882e2 = c0882e;
                } else {
                    i8 -= 8;
                }
            }
        }
        while (i8 > 0) {
            C0882e[] c0882eArr2 = (C0882e[]) c0882e2.f10555p;
            l.c(c0882eArr2);
            C0882e c0882e3 = c0882eArr2[(i7 << (8 - i8)) & 255];
            l.c(c0882e3);
            if (((C0882e[]) c0882e3.f10555p) != null || (i5 = c0882e3.f10554o) > i8) {
                break;
            }
            obj.Q(c0882e3.f10553n);
            i8 -= i5;
            c0882e2 = c0882e;
        }
        return obj.k(obj.f14154o);
    }

    public int h(int i5, int i6) {
        int i7 = i5 & i6;
        if (i7 < i6) {
            return i7;
        }
        int i8 = 0;
        while (true) {
            byte readByte = ((B) this.f7236g).readByte();
            byte[] bArr = f4.b.f9556a;
            int i9 = readByte & 255;
            if ((readByte & 128) == 0) {
                return i6 + (i9 << i8);
            }
            i6 += (readByte & Byte.MAX_VALUE) << i8;
            i8 += 7;
        }
    }

    public int i(Object obj, Object obj2) {
        int j5 = j(obj, obj2);
        if (j5 >= 0) {
            return j5;
        }
        String str = "Negative size: " + obj + '=' + obj2;
        l.f(str, "message");
        throw new IllegalStateException(str);
    }

    public int j(Object obj, Object obj2) {
        return ((e) obj2).f7229c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x009f, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0005, B:6:0x000a, B:8:0x0016, B:13:0x0023, B:15:0x0027, B:17:0x0034, B:19:0x004a, B:22:0x0068, B:24:0x006e, B:31:0x0054, B:32:0x0059, B:35:0x0064, B:42:0x0098, B:43:0x009f), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e A[Catch: all -> 0x001b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0005, B:6:0x000a, B:8:0x0016, B:13:0x0023, B:15:0x0027, B:17:0x0034, B:19:0x004a, B:22:0x0068, B:24:0x006e, B:31:0x0054, B:32:0x0059, B:35:0x0064, B:42:0x0098, B:43:0x009f), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098 A[EDGE_INSN: B:41:0x0098->B:42:0x0098 BREAK  A[LOOP:0: B:1:0x0000->B:26:0x0091], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(int r7) {
        /*
            r6 = this;
        L0:
            java.lang.Object r0 = r6.f7236g
            d.F r0 = (d.F) r0
            monitor-enter(r0)
            int r1 = r6.f7232c     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            if (r1 < 0) goto L20
            java.lang.Object r1 = r6.f7235f     // Catch: java.lang.Throwable -> L1b
            V2.n r1 = (V2.n) r1     // Catch: java.lang.Throwable -> L1b
            java.util.LinkedHashMap r1 = r1.f7483a     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L1e
            int r1 = r6.f7232c     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L20
            goto L1e
        L1b:
            r7 = move-exception
            goto La0
        L1e:
            r1 = 1
            goto L21
        L20:
            r1 = r2
        L21:
            if (r1 == 0) goto L98
            int r1 = r6.f7232c     // Catch: java.lang.Throwable -> L1b
            if (r1 <= r7) goto L96
            java.lang.Object r1 = r6.f7235f     // Catch: java.lang.Throwable -> L1b
            V2.n r1 = (V2.n) r1     // Catch: java.lang.Throwable -> L1b
            java.util.LinkedHashMap r1 = r1.f7483a     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L34
            goto L96
        L34:
            java.lang.Object r1 = r6.f7235f     // Catch: java.lang.Throwable -> L1b
            V2.n r1 = (V2.n) r1     // Catch: java.lang.Throwable -> L1b
            java.util.LinkedHashMap r1 = r1.f7483a     // Catch: java.lang.Throwable -> L1b
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r3 = "map.entries"
            C3.l.e(r1, r3)     // Catch: java.lang.Throwable -> L1b
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L1b
            boolean r3 = r1 instanceof java.util.List     // Catch: java.lang.Throwable -> L1b
            r4 = 0
            if (r3 == 0) goto L59
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L1b
            boolean r3 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r3 == 0) goto L54
        L52:
            r1 = r4
            goto L68
        L54:
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L1b
            goto L68
        L59:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1b
            if (r2 != 0) goto L64
            goto L52
        L64:
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L1b
        L68:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L6e
            monitor-exit(r0)
            return
        L6e:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r3 = r6.f7235f     // Catch: java.lang.Throwable -> L1b
            V2.n r3 = (V2.n) r3     // Catch: java.lang.Throwable -> L1b
            r3.getClass()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r5 = "key"
            C3.l.f(r2, r5)     // Catch: java.lang.Throwable -> L1b
            java.util.LinkedHashMap r3 = r3.f7483a     // Catch: java.lang.Throwable -> L1b
            r3.remove(r2)     // Catch: java.lang.Throwable -> L1b
            int r3 = r6.f7232c     // Catch: java.lang.Throwable -> L1b
            int r5 = r6.i(r2, r1)     // Catch: java.lang.Throwable -> L1b
            int r3 = r3 - r5
            r6.f7232c = r3     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            r6.a(r2, r1, r4)
            goto L0
        L96:
            monitor-exit(r0)
            return
        L98:
            java.lang.String r7 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1b
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L1b
            throw r1     // Catch: java.lang.Throwable -> L1b
        La0:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.f.k(int):void");
    }

    public String toString() {
        String str;
        switch (this.f7230a) {
            case 0:
                synchronized (((F) this.f7236g)) {
                    try {
                        int i5 = this.f7233d;
                        int i6 = this.f7234e + i5;
                        str = "LruCache[maxSize=" + this.f7231b + ",hits=" + this.f7233d + ",misses=" + this.f7234e + ",hitRate=" + (i6 != 0 ? (i5 * 100) / i6 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public f(s sVar) {
        this.f7230a = 1;
        this.f7231b = 4096;
        this.f7235f = new ArrayList();
        this.f7236g = e3.f.n(sVar);
        this.f7237h = new C0985b[8];
        this.f7232c = 7;
    }
}
