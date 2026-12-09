package B1;

import android.util.SparseArray;
import e4.C;
import e4.C0690b;
import e4.D;
import e4.E;
import j3.C0853D;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l4.C0984a;
import x1.y;

/* loaded from: classes.dex */
public final class n implements o {

    /* renamed from: a, reason: collision with root package name */
    public boolean f406a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f407b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f408c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f409d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f410e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f411f;

    /* renamed from: g, reason: collision with root package name */
    public Object f412g;

    public n(i4.h hVar, i4.d dVar, j4.d dVar2) {
        C0690b c0690b = C0690b.f9358d;
        C3.l.f(hVar, "call");
        C3.l.f(dVar, "finder");
        this.f408c = hVar;
        this.f409d = c0690b;
        this.f410e = dVar;
        this.f411f = dVar2;
        this.f412g = dVar2.h();
    }

    public static int j(l lVar, int i5) {
        int hashCode = lVar.f397b.hashCode() + (lVar.f396a * 31);
        if (i5 >= 2) {
            return (hashCode * 31) + lVar.f400e.hashCode();
        }
        long a5 = p.a(lVar.f400e);
        return (hashCode * 31) + ((int) (a5 ^ (a5 >>> 32)));
    }

    public static l l(int i5, DataInputStream dataInputStream) {
        q a5;
        int readInt = dataInputStream.readInt();
        String readUTF = dataInputStream.readUTF();
        if (i5 < 2) {
            long readLong = dataInputStream.readLong();
            g gVar = new g();
            gVar.a(Long.valueOf(readLong), "exo_len");
            a5 = q.f413c.b(gVar);
        } else {
            a5 = B0.b.a(dataInputStream);
        }
        return new l(readInt, readUTF, a5);
    }

    @Override // B1.o
    public void a(l lVar) {
        this.f407b = true;
    }

    @Override // B1.o
    public boolean b() {
        C0853D c0853d = (C0853D) this.f411f;
        return ((File) c0853d.f10393n).exists() || ((File) c0853d.f10394o).exists();
    }

    @Override // B1.o
    public void c(HashMap hashMap) {
        if (this.f407b) {
            d(hashMap);
        }
    }

    @Override // B1.o
    public void d(HashMap hashMap) {
        Cipher cipher = (Cipher) this.f408c;
        C0853D c0853d = (C0853D) this.f411f;
        Closeable closeable = null;
        try {
            x1.a A4 = c0853d.A();
            r rVar = (r) this.f412g;
            if (rVar == null) {
                this.f412g = new BufferedOutputStream(A4);
            } else {
                rVar.b(A4);
            }
            r rVar2 = (r) this.f412g;
            DataOutputStream dataOutputStream = new DataOutputStream(rVar2);
            try {
                dataOutputStream.writeInt(2);
                boolean z4 = this.f406a;
                dataOutputStream.writeInt(z4 ? 1 : 0);
                if (z4) {
                    byte[] bArr = new byte[16];
                    SecureRandom secureRandom = (SecureRandom) this.f410e;
                    int i5 = y.f16720a;
                    secureRandom.nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        cipher.init(1, (SecretKeySpec) this.f409d, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(rVar2, cipher));
                    } catch (InvalidAlgorithmParameterException e5) {
                        e = e5;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e6) {
                        e = e6;
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(hashMap.size());
                int i6 = 0;
                for (l lVar : hashMap.values()) {
                    dataOutputStream.writeInt(lVar.f396a);
                    dataOutputStream.writeUTF(lVar.f397b);
                    B0.b.b(lVar.f400e, dataOutputStream);
                    i6 += j(lVar, 2);
                }
                dataOutputStream.writeInt(i6);
                dataOutputStream.close();
                ((File) c0853d.f10394o).delete();
                int i7 = y.f16720a;
                this.f407b = false;
            } catch (Throwable th) {
                th = th;
                closeable = dataOutputStream;
                y.g(closeable);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // B1.o
    public void e(long j5) {
    }

    @Override // B1.o
    public void f(l lVar, boolean z4) {
        this.f407b = true;
    }

    @Override // B1.o
    public void g(HashMap hashMap, SparseArray sparseArray) {
        BufferedInputStream bufferedInputStream;
        DataInputStream dataInputStream;
        x1.c.i(!this.f407b);
        C0853D c0853d = (C0853D) this.f411f;
        File file = (File) c0853d.f10393n;
        File file2 = (File) c0853d.f10393n;
        boolean exists = file.exists();
        File file3 = (File) c0853d.f10394o;
        if (exists || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        Cipher cipher = (Cipher) this.f408c;
                        if (cipher != null) {
                            byte[] bArr = new byte[16];
                            dataInputStream.readFully(bArr);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                            try {
                                SecretKeySpec secretKeySpec = (SecretKeySpec) this.f409d;
                                int i5 = y.f16720a;
                                cipher.init(2, secretKeySpec, ivParameterSpec);
                                dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                            } catch (InvalidAlgorithmParameterException e5) {
                                e = e5;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e6) {
                                e = e6;
                                throw new IllegalStateException(e);
                            }
                        }
                    } else if (this.f406a) {
                        this.f407b = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i6 = 0;
                    for (int i7 = 0; i7 < readInt2; i7++) {
                        l l5 = l(readInt, dataInputStream);
                        String str = l5.f397b;
                        hashMap.put(str, l5);
                        sparseArray.put(l5.f396a, str);
                        i6 += j(l5, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z4 = dataInputStream.read() == -1;
                    if (readInt3 == i6 && z4) {
                        y.g(dataInputStream);
                        return;
                    }
                }
                y.g(dataInputStream);
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    y.g(dataInputStream2);
                }
                hashMap.clear();
                sparseArray.clear();
                file2.delete();
                file3.delete();
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    y.g(dataInputStream2);
                }
                throw th;
            }
            hashMap.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    @Override // B1.o
    public void h() {
        C0853D c0853d = (C0853D) this.f411f;
        ((File) c0853d.f10393n).delete();
        ((File) c0853d.f10394o).delete();
    }

    public IOException i(boolean z4, boolean z5, IOException iOException) {
        if (iOException != null) {
            n(iOException);
        }
        C0690b c0690b = (C0690b) this.f409d;
        i4.h hVar = (i4.h) this.f408c;
        if (z5) {
            if (iOException != null) {
                c0690b.getClass();
                C3.l.f(hVar, "call");
            } else {
                c0690b.getClass();
                C3.l.f(hVar, "call");
            }
        }
        if (z4) {
            if (iOException != null) {
                c0690b.getClass();
                C3.l.f(hVar, "call");
            } else {
                c0690b.getClass();
                C3.l.f(hVar, "call");
            }
        }
        return hVar.i(this, z5, z4, iOException);
    }

    public E k(D d5) {
        j4.d dVar = (j4.d) this.f411f;
        try {
            String c5 = D.c(d5, "Content-Type");
            long b5 = dVar.b(d5);
            return new E(c5, b5, e3.f.n(new i4.c(this, dVar.e(d5), b5)), 1);
        } catch (IOException e5) {
            ((C0690b) this.f409d).getClass();
            C3.l.f((i4.h) this.f408c, "call");
            n(e5);
            throw e5;
        }
    }

    public C m(boolean z4) {
        try {
            C f5 = ((j4.d) this.f411f).f(z4);
            if (f5 != null) {
                f5.f9316m = this;
            }
            return f5;
        } catch (IOException e5) {
            ((C0690b) this.f409d).getClass();
            C3.l.f((i4.h) this.f408c, "call");
            n(e5);
            throw e5;
        }
    }

    public void n(IOException iOException) {
        this.f407b = true;
        ((i4.d) this.f410e).c(iOException);
        i4.j h5 = ((j4.d) this.f411f).h();
        i4.h hVar = (i4.h) this.f408c;
        synchronized (h5) {
            try {
                C3.l.f(hVar, "call");
                if (!(iOException instanceof l4.C)) {
                    if (!(h5.f10196g != null) || (iOException instanceof C0984a)) {
                        h5.f10199j = true;
                        if (h5.f10202m == 0) {
                            i4.j.d(hVar.f10177n, h5.f10191b, iOException);
                            h5.f10201l++;
                        }
                    }
                } else if (((l4.C) iOException).f11400n == 8) {
                    int i5 = h5.f10203n + 1;
                    h5.f10203n = i5;
                    if (i5 > 1) {
                        h5.f10199j = true;
                        h5.f10201l++;
                    }
                } else if (((l4.C) iOException).f11400n != 9 || !hVar.f10174C) {
                    h5.f10199j = true;
                    h5.f10201l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, j3.D] */
    public n(File file) {
        this.f406a = false;
        this.f408c = null;
        this.f409d = null;
        this.f410e = null;
        ?? obj = new Object();
        obj.f10393n = file;
        obj.f10394o = new File(file.getPath() + ".bak");
        this.f411f = obj;
    }
}
