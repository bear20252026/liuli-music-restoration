package B1;

import android.database.SQLException;
import android.os.ConditionVariable;
import c3.AbstractC0586O;
import c3.u0;
import j3.C0866m;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.TreeSet;
import z1.InterfaceC1858a;

/* loaded from: classes.dex */
public final class u implements b {

    /* renamed from: k, reason: collision with root package name */
    public static final HashSet f419k = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final File f420a;

    /* renamed from: b, reason: collision with root package name */
    public final C0866m f421b;

    /* renamed from: c, reason: collision with root package name */
    public final B0.b f422c;

    /* renamed from: d, reason: collision with root package name */
    public final g f423d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f424e;

    /* renamed from: f, reason: collision with root package name */
    public final Random f425f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f426g;

    /* renamed from: h, reason: collision with root package name */
    public long f427h;

    /* renamed from: i, reason: collision with root package name */
    public long f428i;

    /* renamed from: j, reason: collision with root package name */
    public a f429j;

    public u(File file, C0866m c0866m, z1.b bVar) {
        boolean add;
        B0.b bVar2 = new B0.b(bVar, file);
        g gVar = new g(bVar);
        synchronized (u.class) {
            add = f419k.add(file.getAbsoluteFile());
        }
        if (!add) {
            throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
        }
        this.f420a = file;
        this.f421b = c0866m;
        this.f422c = bVar2;
        this.f423d = gVar;
        this.f424e = new HashMap();
        this.f425f = new Random();
        this.f426g = true;
        this.f427h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new t(this, conditionVariable).start();
        conditionVariable.block();
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.IOException, B1.a] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.IOException, B1.a] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.IOException, B1.a] */
    public static void a(u uVar) {
        long j5;
        B0.b bVar = uVar.f422c;
        File file = uVar.f420a;
        if (!file.exists()) {
            try {
                e(file);
            } catch (a e5) {
                uVar.f429j = e5;
                return;
            }
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            String str = "Failed to list cache directory files: " + file;
            x1.c.n("SimpleCache", str);
            uVar.f429j = new IOException(str);
            return;
        }
        int length = listFiles.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                j5 = -1;
                break;
            }
            File file2 = listFiles[i5];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j5 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    x1.c.n("SimpleCache", "Malformed UID file: " + file2);
                    file2.delete();
                }
            }
            i5++;
        }
        uVar.f427h = j5;
        if (j5 == -1) {
            try {
                uVar.f427h = f(file);
            } catch (IOException e6) {
                String str2 = "Failed to create cache UID: " + file;
                x1.c.o("SimpleCache", str2, e6);
                uVar.f429j = new IOException(str2, e6);
                return;
            }
        }
        try {
            bVar.j(uVar.f427h);
            g gVar = uVar.f423d;
            if (gVar != null) {
                gVar.c(uVar.f427h);
                HashMap b5 = gVar.b();
                uVar.i(file, true, listFiles, b5);
                gVar.d(b5.keySet());
            } else {
                uVar.i(file, true, listFiles, null);
            }
            u0 it = AbstractC0586O.k(((HashMap) bVar.f340a).keySet()).iterator();
            while (it.hasNext()) {
                bVar.l((String) it.next());
            }
            try {
                bVar.o();
            } catch (IOException e7) {
                x1.c.o("SimpleCache", "Storing index file failed", e7);
            }
        } catch (IOException e8) {
            String str3 = "Failed to initialize cache indices: " + file;
            x1.c.o("SimpleCache", str3, e8);
            uVar.f429j = new IOException(str3, e8);
        }
    }

    public static void e(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        x1.c.n("SimpleCache", str);
        throw new IOException(str);
    }

    public static long f(File file) {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        File file2 = new File(file, s.h(Long.toString(abs, 16), ".uid"));
        if (file2.createNewFile()) {
            return abs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    public final void b(v vVar) {
        B0.b bVar = this.f422c;
        String str = vVar.f381n;
        bVar.i(str).f398c.add(vVar);
        this.f428i += vVar.f383p;
        ArrayList arrayList = (ArrayList) this.f424e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C0866m) arrayList.get(size)).b(this, vVar);
            }
        }
        this.f421b.b(this, vVar);
    }

    public final synchronized void c(String str, g gVar) {
        d();
        B0.b bVar = this.f422c;
        l i5 = bVar.i(str);
        i5.f400e = i5.f400e.b(gVar);
        if (!r4.equals(r1)) {
            ((o) bVar.f344e).a(i5);
        }
        try {
            this.f422c.o();
        } catch (IOException e5) {
            throw new IOException(e5);
        }
    }

    public final synchronized void d() {
        a aVar = this.f429j;
        if (aVar != null) {
            throw aVar;
        }
    }

    public final synchronized long g(long j5, long j6, String str) {
        l h5;
        if (j6 == -1) {
            j6 = Long.MAX_VALUE;
        }
        h5 = this.f422c.h(str);
        return h5 != null ? h5.a(j5, j6) : -j6;
    }

    public final synchronized q h(String str) {
        l h5;
        h5 = this.f422c.h(str);
        return h5 != null ? h5.f400e : q.f413c;
    }

    public final void i(File file, boolean z4, File[] fileArr, HashMap hashMap) {
        long j5;
        long j6;
        if (fileArr == null || fileArr.length == 0) {
            if (z4) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z4 && name.indexOf(46) == -1) {
                i(file2, false, file2.listFiles(), hashMap);
            } else if (!z4 || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                f fVar = hashMap != null ? (f) hashMap.remove(name) : null;
                if (fVar != null) {
                    j6 = fVar.f375a;
                    j5 = fVar.f376b;
                } else {
                    j5 = -9223372036854775807L;
                    j6 = -1;
                }
                v b5 = v.b(file2, j6, j5, this.f422c);
                if (b5 != null) {
                    b(b5);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void j(v vVar) {
        l h5 = this.f422c.h(vVar.f381n);
        h5.getClass();
        long j5 = vVar.f382o;
        int i5 = 0;
        while (true) {
            ArrayList arrayList = h5.f399d;
            if (i5 >= arrayList.size()) {
                throw new IllegalStateException();
            }
            if (((k) arrayList.get(i5)).f394a == j5) {
                arrayList.remove(i5);
                this.f422c.l(h5.f397b);
                notifyAll();
            } else {
                i5++;
            }
        }
    }

    public final synchronized void k(String str) {
        TreeSet treeSet;
        synchronized (this) {
            try {
                l h5 = this.f422c.h(str);
                if (h5 != null && !h5.f398c.isEmpty()) {
                    treeSet = new TreeSet((Collection) h5.f398c);
                }
                treeSet = new TreeSet();
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            l((i) it.next());
        }
    }

    public final void l(i iVar) {
        String str = iVar.f381n;
        B0.b bVar = this.f422c;
        l h5 = bVar.h(str);
        if (h5 == null || !h5.f398c.remove(iVar)) {
            return;
        }
        File file = iVar.f385r;
        if (file != null) {
            file.delete();
        }
        this.f428i -= iVar.f383p;
        g gVar = this.f423d;
        if (gVar != null) {
            file.getClass();
            String name = file.getName();
            try {
                ((String) gVar.f379b).getClass();
                try {
                    ((InterfaceC1858a) gVar.f378a).getWritableDatabase().delete((String) gVar.f379b, "name = ?", new String[]{name});
                } catch (SQLException e5) {
                    throw new IOException(e5);
                }
            } catch (IOException unused) {
                s.r("Failed to remove file index entry for: ", name, "SimpleCache");
            }
        }
        bVar.l(h5.f397b);
        ArrayList arrayList = (ArrayList) this.f424e.get(iVar.f381n);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C0866m) arrayList.get(size)).c(this, iVar);
            }
        }
        this.f421b.c(this, iVar);
    }

    public final void m() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.f422c.f340a).values()).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((l) it.next()).f398c.iterator();
            while (it2.hasNext()) {
                i iVar = (i) it2.next();
                File file = iVar.f385r;
                file.getClass();
                if (file.length() != iVar.f383p) {
                    arrayList.add(iVar);
                }
            }
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            l((i) arrayList.get(i5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [B1.i] */
    public final synchronized v n(long j5, long j6, String str) {
        v b5;
        v vVar;
        d();
        l h5 = this.f422c.h(str);
        if (h5 == null) {
            vVar = new i(str, j5, j6, -9223372036854775807L, null);
        } else {
            while (true) {
                b5 = h5.b(j5, j6);
                if (!b5.f384q) {
                    break;
                }
                File file = b5.f385r;
                file.getClass();
                if (file.length() == b5.f383p) {
                    break;
                }
                m();
            }
            vVar = b5;
        }
        if (vVar.f384q) {
            return o(str, vVar);
        }
        l i5 = this.f422c.i(str);
        long j7 = vVar.f383p;
        int i6 = 0;
        while (true) {
            ArrayList arrayList = i5.f399d;
            if (i6 >= arrayList.size()) {
                arrayList.add(new k(j5, j7));
                return vVar;
            }
            k kVar = (k) arrayList.get(i6);
            long j8 = kVar.f394a;
            if (j8 > j5) {
                if (j7 == -1 || j5 + j7 > j8) {
                    break;
                }
                i6++;
            } else {
                long j9 = kVar.f395b;
                if (j9 == -1 || j8 + j9 > j5) {
                    break;
                }
                i6++;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009d  */
    /* JADX WARN: Type inference failed for: r2v3, types: [B1.i, B1.v, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final B1.v o(java.lang.String r20, B1.v r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r21
            boolean r2 = r0.f426g
            if (r2 != 0) goto L9
            return r1
        L9:
            java.io.File r2 = r1.f385r
            r2.getClass()
            java.lang.String r8 = r2.getName()
            long r4 = r1.f383p
            long r15 = java.lang.System.currentTimeMillis()
            r18 = 1
            B1.g r3 = r0.f423d
            if (r3 == 0) goto L2c
            r6 = r15
            r3.e(r4, r6, r8)     // Catch: java.io.IOException -> L23
            goto L2a
        L23:
            java.lang.String r3 = "SimpleCache"
            java.lang.String r4 = "Failed to update index with new touch timestamp."
            x1.c.x(r3, r4)
        L2a:
            r3 = 0
            goto L2e
        L2c:
            r3 = r18
        L2e:
            B0.b r4 = r0.f422c
            r5 = r20
            B1.l r4 = r4.h(r5)
            r4.getClass()
            java.util.TreeSet r5 = r4.f398c
            boolean r6 = r5.remove(r1)
            x1.c.i(r6)
            r2.getClass()
            if (r3 == 0) goto L7b
            java.io.File r9 = r2.getParentFile()
            r9.getClass()
            long r11 = r1.f382o
            int r10 = r4.f396a
            r13 = r15
            java.io.File r3 = B1.v.c(r9, r10, r11, r13)
            boolean r4 = r2.renameTo(r3)
            if (r4 == 0) goto L60
            r17 = r3
            goto L7d
        L60:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to rename "
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r6 = " to "
            r4.append(r6)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "CachedContent"
            x1.c.x(r4, r3)
        L7b:
            r17 = r2
        L7d:
            boolean r2 = r1.f384q
            x1.c.i(r2)
            B1.v r2 = new B1.v
            java.lang.String r10 = r1.f381n
            long r11 = r1.f382o
            long r13 = r1.f383p
            r9 = r2
            r9.<init>(r10, r11, r13, r15, r17)
            r5.add(r2)
            java.util.HashMap r3 = r0.f424e
            java.lang.String r4 = r1.f381n
            java.lang.Object r3 = r3.get(r4)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            if (r3 == 0) goto Lb7
            int r4 = r3.size()
            int r4 = r4 + (-1)
        La3:
            if (r4 < 0) goto Lb7
            java.lang.Object r5 = r3.get(r4)
            j3.m r5 = (j3.C0866m) r5
            r5.getClass()
            r5.c(r0, r1)
            r5.b(r0, r2)
            int r4 = r4 + (-1)
            goto La3
        Lb7:
            j3.m r3 = r0.f421b
            r3.getClass()
            r3.c(r0, r1)
            r3.b(r0, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: B1.u.o(java.lang.String, B1.v):B1.v");
    }
}
