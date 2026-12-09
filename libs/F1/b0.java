package F1;

import java.nio.ByteBuffer;
import v1.C1581b;

/* loaded from: classes.dex */
public final class b0 extends v1.e {

    /* renamed from: i, reason: collision with root package name */
    public static final int f2411i = Float.floatToIntBits(Float.NaN);

    public static void m(int i5, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i5 * 4.656612875245797E-10d));
        if (floatToIntBits == f2411i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // v1.d
    public final void f(ByteBuffer byteBuffer) {
        ByteBuffer l5;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i5 = limit - position;
        int i6 = this.f15733b.f15730c;
        if (i6 == 21) {
            l5 = l((i5 / 3) * 4);
            while (position < limit) {
                m(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), l5);
                position += 3;
            }
        } else if (i6 == 22) {
            l5 = l(i5);
            while (position < limit) {
                m((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), l5);
                position += 4;
            }
        } else if (i6 == 1342177280) {
            l5 = l((i5 / 3) * 4);
            while (position < limit) {
                m(((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), l5);
                position += 3;
            }
        } else {
            if (i6 != 1610612736) {
                throw new IllegalStateException();
            }
            l5 = l(i5);
            while (position < limit) {
                m((byteBuffer.get(position + 3) & 255) | ((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), l5);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        l5.flip();
    }

    @Override // v1.e
    public final C1581b h(C1581b c1581b) {
        int i5 = c1581b.f15730c;
        if (i5 == 21 || i5 == 1342177280 || i5 == 22 || i5 == 1610612736 || i5 == 4) {
            return i5 != 4 ? new C1581b(c1581b.f15728a, c1581b.f15729b, 4) : C1581b.f15727e;
        }
        throw new v1.c(c1581b);
    }
}
