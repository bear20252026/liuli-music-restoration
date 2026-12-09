package E2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Objects;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f2010a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2011b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2012c;

    /* renamed from: d, reason: collision with root package name */
    public final long f2013d;

    public k(int i5, int i6, long j5, long j6) {
        this.f2010a = i5;
        this.f2011b = i6;
        this.f2012c = j5;
        this.f2013d = j6;
    }

    public static k a(File file) {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            k kVar = new k(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return kVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void b(File file) {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f2010a);
            dataOutputStream.writeInt(this.f2011b);
            dataOutputStream.writeLong(this.f2012c);
            dataOutputStream.writeLong(this.f2013d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f2011b == kVar.f2011b && this.f2012c == kVar.f2012c && this.f2010a == kVar.f2010a && this.f2013d == kVar.f2013d;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f2011b), Long.valueOf(this.f2012c), Integer.valueOf(this.f2010a), Long.valueOf(this.f2013d));
    }
}
