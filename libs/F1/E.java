package F1;

import java.nio.ByteBuffer;
import v1.C1581b;

/* loaded from: classes.dex */
public final class E extends v1.e {

    /* renamed from: i, reason: collision with root package name */
    public int[] f2269i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f2270j;

    @Override // v1.d
    public final void f(ByteBuffer byteBuffer) {
        int[] iArr = this.f2270j;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer l5 = l(((limit - position) / this.f15733b.f15731d) * this.f15734c.f15731d);
        while (position < limit) {
            for (int i5 : iArr) {
                l5.putShort(byteBuffer.getShort((i5 * 2) + position));
            }
            position += this.f15733b.f15731d;
        }
        byteBuffer.position(limit);
        l5.flip();
    }

    @Override // v1.e
    public final C1581b h(C1581b c1581b) {
        int[] iArr = this.f2269i;
        if (iArr == null) {
            return C1581b.f15727e;
        }
        if (c1581b.f15730c != 2) {
            throw new v1.c(c1581b);
        }
        int length = iArr.length;
        int i5 = c1581b.f15729b;
        boolean z4 = i5 != length;
        int i6 = 0;
        while (i6 < iArr.length) {
            int i7 = iArr[i6];
            if (i7 >= i5) {
                throw new v1.c(c1581b);
            }
            z4 |= i7 != i6;
            i6++;
        }
        return z4 ? new C1581b(c1581b.f15728a, iArr.length, 2) : C1581b.f15727e;
    }

    @Override // v1.e
    public final void i() {
        this.f2270j = this.f2269i;
    }

    @Override // v1.e
    public final void k() {
        this.f2270j = null;
        this.f2269i = null;
    }
}
