package I1;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class g extends C1.g {

    /* renamed from: x, reason: collision with root package name */
    public long f3144x;

    /* renamed from: y, reason: collision with root package name */
    public int f3145y;

    /* renamed from: z, reason: collision with root package name */
    public int f3146z;

    @Override // C1.g
    public final void e() {
        super.e();
        this.f3145y = 0;
    }

    public final boolean j(C1.g gVar) {
        ByteBuffer byteBuffer;
        x1.c.d(!gVar.c(1073741824));
        x1.c.d(!gVar.c(268435456));
        x1.c.d(!gVar.c(4));
        if (k()) {
            if (this.f3145y >= this.f3146z) {
                return false;
            }
            ByteBuffer byteBuffer2 = gVar.f1142r;
            if (byteBuffer2 != null && (byteBuffer = this.f1142r) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i5 = this.f3145y;
        this.f3145y = i5 + 1;
        if (i5 == 0) {
            this.f1144t = gVar.f1144t;
            if (gVar.c(1)) {
                this.f1129o = 1;
            }
        }
        ByteBuffer byteBuffer3 = gVar.f1142r;
        if (byteBuffer3 != null) {
            g(byteBuffer3.remaining());
            this.f1142r.put(byteBuffer3);
        }
        this.f3144x = gVar.f1144t;
        return true;
    }

    public final boolean k() {
        return this.f3145y > 0;
    }
}
