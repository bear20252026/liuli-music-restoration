package s4;

import C3.l;
import K3.v;
import d.F;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import o3.j;
import o3.o;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1308p;
import p3.AbstractC1312t;
import p3.C1305m;
import r4.H;
import r4.m;
import r4.n;
import r4.t;
import r4.u;
import r4.y;

/* loaded from: classes.dex */
public final class e extends n {

    /* renamed from: e, reason: collision with root package name */
    public static final y f14710e;

    /* renamed from: b, reason: collision with root package name */
    public final ClassLoader f14711b;

    /* renamed from: c, reason: collision with root package name */
    public final n f14712c;

    /* renamed from: d, reason: collision with root package name */
    public final o f14713d;

    static {
        String str = y.f14190o;
        f14710e = F.v("/", false);
    }

    public e(ClassLoader classLoader) {
        u uVar = n.f14170a;
        l.f(uVar, "systemFileSystem");
        this.f14711b = classLoader;
        this.f14712c = uVar;
        this.f14713d = AbstractC1291E.u(new C1305m(7, this));
    }

    @Override // r4.n
    public final r4.F a(y yVar) {
        l.f(yVar, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // r4.n
    public final void b(y yVar, y yVar2) {
        l.f(yVar, "source");
        l.f(yVar2, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // r4.n
    public final void c(y yVar) {
        throw new IOException(this + " is read-only");
    }

    @Override // r4.n
    public final void d(y yVar) {
        l.f(yVar, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // r4.n
    public final List g(y yVar) {
        l.f(yVar, "dir");
        y yVar2 = f14710e;
        yVar2.getClass();
        String q5 = c.b(yVar2, yVar, true).c(yVar2).f14191n.q();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z4 = false;
        for (j jVar : (List) this.f14713d.getValue()) {
            n nVar = (n) jVar.f13145n;
            y yVar3 = (y) jVar.f13146o;
            try {
                List g5 = nVar.g(yVar3.d(q5));
                ArrayList arrayList = new ArrayList();
                for (Object obj : g5) {
                    if (F.n((y) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    y yVar4 = (y) it.next();
                    l.f(yVar4, "<this>");
                    arrayList2.add(yVar2.d(v.d0(K3.o.B0(yVar4.f14191n.q(), yVar3.f14191n.q()), '\\', '/')));
                }
                AbstractC1312t.e0(linkedHashSet, arrayList2);
                z4 = true;
            } catch (IOException unused) {
            }
        }
        if (z4) {
            return AbstractC1306n.F0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + yVar);
    }

    @Override // r4.n
    public final m i(y yVar) {
        l.f(yVar, "path");
        if (!F.n(yVar)) {
            return null;
        }
        y yVar2 = f14710e;
        yVar2.getClass();
        String q5 = c.b(yVar2, yVar, true).c(yVar2).f14191n.q();
        for (j jVar : (List) this.f14713d.getValue()) {
            m i5 = ((n) jVar.f13145n).i(((y) jVar.f13146o).d(q5));
            if (i5 != null) {
                return i5;
            }
        }
        return null;
    }

    @Override // r4.n
    public final t j(y yVar) {
        l.f(yVar, "file");
        if (!F.n(yVar)) {
            throw new FileNotFoundException("file not found: " + yVar);
        }
        y yVar2 = f14710e;
        yVar2.getClass();
        String q5 = c.b(yVar2, yVar, true).c(yVar2).f14191n.q();
        for (j jVar : (List) this.f14713d.getValue()) {
            try {
                return ((n) jVar.f13145n).j(((y) jVar.f13146o).d(q5));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + yVar);
    }

    @Override // r4.n
    public final r4.F k(y yVar) {
        l.f(yVar, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // r4.n
    public final H l(y yVar) {
        l.f(yVar, "file");
        if (!F.n(yVar)) {
            throw new FileNotFoundException("file not found: " + yVar);
        }
        y yVar2 = f14710e;
        yVar2.getClass();
        URL resource = this.f14711b.getResource(c.b(yVar2, yVar, false).c(yVar2).f14191n.q());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + yVar);
        }
        URLConnection openConnection = resource.openConnection();
        if (openConnection instanceof JarURLConnection) {
            ((JarURLConnection) openConnection).setUseCaches(false);
        }
        InputStream inputStream = openConnection.getInputStream();
        l.e(inputStream, "getInputStream(...)");
        return e3.f.D(inputStream);
    }
}
