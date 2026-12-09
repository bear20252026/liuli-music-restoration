package M2;

import e4.v;
import f1.AbstractC0703a;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import r4.InterfaceC1394j;

/* loaded from: classes.dex */
public abstract class n implements Closeable {
    public byte[] b() {
        long c5 = c();
        if (c5 > 2147483647L) {
            throw new IOException(AbstractC0703a.f(c5, "Cannot buffer entire body for content length: "));
        }
        InterfaceC1394j i5 = i();
        try {
            byte[] s5 = i5.s();
            e4.l.s(i5, null);
            int length = s5.length;
            if (c5 == -1 || c5 == length) {
                return s5;
            }
            throw new IOException("Content-Length (" + c5 + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public abstract long c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f4.b.d(i());
    }

    public abstract v f();

    public abstract E3.a g();

    public abstract InterfaceC1394j i();

    public String j() {
        Charset charset;
        InterfaceC1394j i5 = i();
        try {
            v f5 = f();
            if (f5 == null || (charset = f5.a(K3.a.f4666a)) == null) {
                charset = K3.a.f4666a;
            }
            String P4 = i5.P(f4.b.s(i5, charset));
            e4.l.s(i5, null);
            return P4;
        } finally {
        }
    }
}
