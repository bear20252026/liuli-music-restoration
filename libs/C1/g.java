package C1;

import java.nio.ByteBuffer;
import u1.C1530q;
import u1.H;

/* loaded from: classes.dex */
public class g extends a {

    /* renamed from: p, reason: collision with root package name */
    public C1530q f1140p;

    /* renamed from: r, reason: collision with root package name */
    public ByteBuffer f1142r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1143s;

    /* renamed from: t, reason: collision with root package name */
    public long f1144t;

    /* renamed from: u, reason: collision with root package name */
    public ByteBuffer f1145u;

    /* renamed from: v, reason: collision with root package name */
    public final int f1146v;

    /* renamed from: q, reason: collision with root package name */
    public final c f1141q = new c();

    /* renamed from: w, reason: collision with root package name */
    public final int f1147w = 0;

    static {
        H.a("media3.decoder");
    }

    public g(int i5) {
        this.f1146v = i5;
    }

    public void e() {
        this.f1129o = 0;
        ByteBuffer byteBuffer = this.f1142r;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f1145u;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f1143s = false;
    }

    public final ByteBuffer f(int i5) {
        int i6 = this.f1146v;
        if (i6 == 1) {
            return ByteBuffer.allocate(i5);
        }
        if (i6 == 2) {
            return ByteBuffer.allocateDirect(i5);
        }
        ByteBuffer byteBuffer = this.f1142r;
        throw new IllegalStateException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i5 + ")");
    }

    public final void g(int i5) {
        int i6 = i5 + this.f1147w;
        ByteBuffer byteBuffer = this.f1142r;
        if (byteBuffer == null) {
            this.f1142r = f(i6);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i7 = i6 + position;
        if (capacity >= i7) {
            this.f1142r = byteBuffer;
            return;
        }
        ByteBuffer f5 = f(i7);
        f5.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            f5.put(byteBuffer);
        }
        this.f1142r = f5;
    }

    public final void i() {
        ByteBuffer byteBuffer = this.f1142r;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f1145u;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
