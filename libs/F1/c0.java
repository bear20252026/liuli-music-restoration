package F1;

import java.nio.ByteBuffer;
import v1.C1581b;

/* loaded from: classes.dex */
public final class c0 extends v1.e {

    /* renamed from: i, reason: collision with root package name */
    public int f2412i;

    /* renamed from: j, reason: collision with root package name */
    public int f2413j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2414k;

    /* renamed from: l, reason: collision with root package name */
    public int f2415l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f2416m;

    /* renamed from: n, reason: collision with root package name */
    public int f2417n;

    /* renamed from: o, reason: collision with root package name */
    public long f2418o;

    @Override // v1.e, v1.d
    public final ByteBuffer c() {
        int i5;
        if (super.e() && (i5 = this.f2417n) > 0) {
            l(i5).put(this.f2416m, 0, this.f2417n).flip();
            this.f2417n = 0;
        }
        return super.c();
    }

    @Override // v1.e, v1.d
    public final boolean e() {
        return super.e() && this.f2417n == 0;
    }

    @Override // v1.d
    public final void f(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i5 = limit - position;
        if (i5 == 0) {
            return;
        }
        int min = Math.min(i5, this.f2415l);
        this.f2418o += min / this.f15733b.f15731d;
        this.f2415l -= min;
        byteBuffer.position(position + min);
        if (this.f2415l > 0) {
            return;
        }
        int i6 = i5 - min;
        int length = (this.f2417n + i6) - this.f2416m.length;
        ByteBuffer l5 = l(length);
        int i7 = x1.y.i(length, 0, this.f2417n);
        l5.put(this.f2416m, 0, i7);
        int i8 = x1.y.i(length - i7, 0, i6);
        byteBuffer.limit(byteBuffer.position() + i8);
        l5.put(byteBuffer);
        byteBuffer.limit(limit);
        int i9 = i6 - i8;
        int i10 = this.f2417n - i7;
        this.f2417n = i10;
        byte[] bArr = this.f2416m;
        System.arraycopy(bArr, i7, bArr, 0, i10);
        byteBuffer.get(this.f2416m, this.f2417n, i9);
        this.f2417n += i9;
        l5.flip();
    }

    @Override // v1.e
    public final C1581b h(C1581b c1581b) {
        if (c1581b.f15730c != 2) {
            throw new v1.c(c1581b);
        }
        this.f2414k = true;
        return (this.f2412i == 0 && this.f2413j == 0) ? C1581b.f15727e : c1581b;
    }

    @Override // v1.e
    public final void i() {
        if (this.f2414k) {
            this.f2414k = false;
            int i5 = this.f2413j;
            int i6 = this.f15733b.f15731d;
            this.f2416m = new byte[i5 * i6];
            this.f2415l = this.f2412i * i6;
        }
        this.f2417n = 0;
    }

    @Override // v1.e
    public final void j() {
        if (this.f2414k) {
            if (this.f2417n > 0) {
                this.f2418o += r0 / this.f15733b.f15731d;
            }
            this.f2417n = 0;
        }
    }

    @Override // v1.e
    public final void k() {
        this.f2416m = x1.y.f16725f;
    }
}
