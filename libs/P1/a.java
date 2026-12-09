package P1;

import C1.g;
import D1.AbstractC0120e;
import D1.K;
import E.v;
import java.nio.ByteBuffer;
import u1.C1530q;
import x1.r;
import x1.y;

/* loaded from: classes.dex */
public final class a extends AbstractC0120e {

    /* renamed from: E, reason: collision with root package name */
    public final g f6412E;

    /* renamed from: F, reason: collision with root package name */
    public final r f6413F;

    /* renamed from: G, reason: collision with root package name */
    public long f6414G;
    public K H;
    public long I;

    public a() {
        super(6);
        this.f6412E = new g(1);
        this.f6413F = new r();
    }

    @Override // D1.AbstractC0120e
    public final void A(long j5, long j6) {
        float[] fArr;
        while (!n() && this.I < 100000 + j5) {
            g gVar = this.f6412E;
            gVar.e();
            v vVar = this.f1542p;
            vVar.o();
            if (z(vVar, gVar, 0) != -4 || gVar.c(4)) {
                return;
            }
            long j7 = gVar.f1144t;
            this.I = j7;
            boolean z4 = j7 < this.f1551y;
            if (this.H != null && !z4) {
                gVar.i();
                ByteBuffer byteBuffer = gVar.f1142r;
                int i5 = y.f16720a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    r rVar = this.f6413F;
                    rVar.E(array, limit);
                    rVar.G(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i6 = 0; i6 < 3; i6++) {
                        fArr2[i6] = Float.intBitsToFloat(rVar.i());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.H.b(this.I - this.f6414G, fArr);
                }
            }
        }
    }

    @Override // D1.AbstractC0120e
    public final int E(C1530q c1530q) {
        return "application/x-camera-motion".equals(c1530q.f15478n) ? AbstractC0120e.b(4, 0, 0, 0) : AbstractC0120e.b(0, 0, 0, 0);
    }

    @Override // D1.AbstractC0120e, D1.p0
    public final void a(int i5, Object obj) {
        if (i5 == 8) {
            this.H = (K) obj;
        }
    }

    @Override // D1.AbstractC0120e
    public final String m() {
        return "CameraMotionRenderer";
    }

    @Override // D1.AbstractC0120e
    public final boolean o() {
        return n();
    }

    @Override // D1.AbstractC0120e
    public final boolean q() {
        return true;
    }

    @Override // D1.AbstractC0120e
    public final void r() {
        K k5 = this.H;
        if (k5 != null) {
            k5.c();
        }
    }

    @Override // D1.AbstractC0120e
    public final void t(long j5, boolean z4) {
        this.I = Long.MIN_VALUE;
        K k5 = this.H;
        if (k5 != null) {
            k5.c();
        }
    }

    @Override // D1.AbstractC0120e
    public final void y(C1530q[] c1530qArr, long j5, long j6) {
        this.f6414G = j6;
    }
}
