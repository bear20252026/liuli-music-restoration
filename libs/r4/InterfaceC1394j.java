package r4;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: r4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1394j extends H, ReadableByteChannel {
    long D();

    String E(long j5);

    void J(long j5);

    int L(x xVar);

    long N();

    long O(A a5);

    String P(Charset charset);

    InputStream R();

    C1395k k(long j5);

    void l(long j5);

    boolean n(long j5);

    String r();

    byte readByte();

    int readInt();

    short readShort();

    byte[] s();

    int t();

    C1392h u();

    boolean v();
}
