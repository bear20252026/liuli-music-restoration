package r4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class u extends n {
    @Override // r4.n
    public final F a(y yVar) {
        C3.l.f(yVar, "file");
        File e5 = yVar.e();
        Logger logger = w.f14187a;
        return new C1387c(new FileOutputStream(e5, true), 1, new Object());
    }

    @Override // r4.n
    public void b(y yVar, y yVar2) {
        C3.l.f(yVar, "source");
        C3.l.f(yVar2, "target");
        if (yVar.e().renameTo(yVar2.e())) {
            return;
        }
        throw new IOException("failed to move " + yVar + " to " + yVar2);
    }

    @Override // r4.n
    public final void c(y yVar) {
        if (yVar.e().mkdir()) {
            return;
        }
        m i5 = i(yVar);
        if (i5 == null || !i5.f14163b) {
            throw new IOException("failed to create directory: " + yVar);
        }
    }

    @Override // r4.n
    public final void d(y yVar) {
        C3.l.f(yVar, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File e5 = yVar.e();
        if (e5.delete() || !e5.exists()) {
            return;
        }
        throw new IOException("failed to delete " + yVar);
    }

    @Override // r4.n
    public final List g(y yVar) {
        C3.l.f(yVar, "dir");
        File e5 = yVar.e();
        String[] list = e5.list();
        if (list == null) {
            if (e5.exists()) {
                throw new IOException("failed to list " + yVar);
            }
            throw new FileNotFoundException("no such file: " + yVar);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            C3.l.c(str);
            arrayList.add(yVar.d(str));
        }
        if (arrayList.size() > 1) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    @Override // r4.n
    public m i(y yVar) {
        C3.l.f(yVar, "path");
        File e5 = yVar.e();
        boolean isFile = e5.isFile();
        boolean isDirectory = e5.isDirectory();
        long lastModified = e5.lastModified();
        long length = e5.length();
        if (isFile || isDirectory || lastModified != 0 || length != 0 || e5.exists()) {
            return new m(isFile, isDirectory, null, Long.valueOf(length), null, Long.valueOf(lastModified), null);
        }
        return null;
    }

    @Override // r4.n
    public final t j(y yVar) {
        C3.l.f(yVar, "file");
        return new t(new RandomAccessFile(yVar.e(), "r"));
    }

    @Override // r4.n
    public final F k(y yVar) {
        C3.l.f(yVar, "file");
        File e5 = yVar.e();
        Logger logger = w.f14187a;
        return new C1387c(new FileOutputStream(e5, false), 1, new Object());
    }

    @Override // r4.n
    public final H l(y yVar) {
        C3.l.f(yVar, "file");
        File e5 = yVar.e();
        Logger logger = w.f14187a;
        return new C1388d(new FileInputStream(e5), J.f14128d);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
