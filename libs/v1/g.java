package v1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class g implements d {

    /* renamed from: b, reason: collision with root package name */
    public int f15762b;

    /* renamed from: c, reason: collision with root package name */
    public float f15763c;

    /* renamed from: d, reason: collision with root package name */
    public float f15764d;

    /* renamed from: e, reason: collision with root package name */
    public C1581b f15765e;

    /* renamed from: f, reason: collision with root package name */
    public C1581b f15766f;

    /* renamed from: g, reason: collision with root package name */
    public C1581b f15767g;

    /* renamed from: h, reason: collision with root package name */
    public C1581b f15768h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f15769i;

    /* renamed from: j, reason: collision with root package name */
    public f f15770j;

    /* renamed from: k, reason: collision with root package name */
    public ByteBuffer f15771k;

    /* renamed from: l, reason: collision with root package name */
    public ShortBuffer f15772l;

    /* renamed from: m, reason: collision with root package name */
    public ByteBuffer f15773m;

    /* renamed from: n, reason: collision with root package name */
    public long f15774n;

    /* renamed from: o, reason: collision with root package name */
    public long f15775o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f15776p;

    @Override // v1.d
    public final void a() {
        this.f15763c = 1.0f;
        this.f15764d = 1.0f;
        C1581b c1581b = C1581b.f15727e;
        this.f15765e = c1581b;
        this.f15766f = c1581b;
        this.f15767g = c1581b;
        this.f15768h = c1581b;
        ByteBuffer byteBuffer = d.f15732a;
        this.f15771k = byteBuffer;
        this.f15772l = byteBuffer.asShortBuffer();
        this.f15773m = byteBuffer;
        this.f15762b = -1;
        this.f15769i = false;
        this.f15770j = null;
        this.f15774n = 0L;
        this.f15775o = 0L;
        this.f15776p = false;
    }

    @Override // v1.d
    public final boolean b() {
        return this.f15766f.f15728a != -1 && (Math.abs(this.f15763c - 1.0f) >= 1.0E-4f || Math.abs(this.f15764d - 1.0f) >= 1.0E-4f || this.f15766f.f15728a != this.f15765e.f15728a);
    }

    @Override // v1.d
    public final ByteBuffer c() {
        f fVar = this.f15770j;
        if (fVar != null) {
            int i5 = fVar.f15752m;
            int i6 = fVar.f15741b;
            int i7 = i5 * i6 * 2;
            if (i7 > 0) {
                if (this.f15771k.capacity() < i7) {
                    ByteBuffer order = ByteBuffer.allocateDirect(i7).order(ByteOrder.nativeOrder());
                    this.f15771k = order;
                    this.f15772l = order.asShortBuffer();
                } else {
                    this.f15771k.clear();
                    this.f15772l.clear();
                }
                ShortBuffer shortBuffer = this.f15772l;
                int min = Math.min(shortBuffer.remaining() / i6, fVar.f15752m);
                int i8 = min * i6;
                shortBuffer.put(fVar.f15751l, 0, i8);
                int i9 = fVar.f15752m - min;
                fVar.f15752m = i9;
                short[] sArr = fVar.f15751l;
                System.arraycopy(sArr, i8, sArr, 0, i9 * i6);
                this.f15775o += i7;
                this.f15771k.limit(i7);
                this.f15773m = this.f15771k;
            }
        }
        ByteBuffer byteBuffer = this.f15773m;
        this.f15773m = d.f15732a;
        return byteBuffer;
    }

    @Override // v1.d
    public final void d() {
        f fVar = this.f15770j;
        if (fVar != null) {
            int i5 = fVar.f15750k;
            float f5 = fVar.f15742c;
            float f6 = fVar.f15743d;
            int i6 = fVar.f15752m + ((int) ((((i5 / (f5 / f6)) + fVar.f15754o) / (fVar.f15744e * f6)) + 0.5f));
            short[] sArr = fVar.f15749j;
            int i7 = fVar.f15747h * 2;
            fVar.f15749j = fVar.c(sArr, i5, i7 + i5);
            int i8 = 0;
            while (true) {
                int i9 = fVar.f15741b;
                if (i8 >= i7 * i9) {
                    break;
                }
                fVar.f15749j[(i9 * i5) + i8] = 0;
                i8++;
            }
            fVar.f15750k = i7 + fVar.f15750k;
            fVar.f();
            if (fVar.f15752m > i6) {
                fVar.f15752m = i6;
            }
            fVar.f15750k = 0;
            fVar.f15757r = 0;
            fVar.f15754o = 0;
        }
        this.f15776p = true;
    }

    @Override // v1.d
    public final boolean e() {
        f fVar;
        return this.f15776p && ((fVar = this.f15770j) == null || (fVar.f15752m * fVar.f15741b) * 2 == 0);
    }

    @Override // v1.d
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            f fVar = this.f15770j;
            fVar.getClass();
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f15774n += remaining;
            int remaining2 = asShortBuffer.remaining();
            int i5 = fVar.f15741b;
            int i6 = remaining2 / i5;
            short[] c5 = fVar.c(fVar.f15749j, fVar.f15750k, i6);
            fVar.f15749j = c5;
            asShortBuffer.get(c5, fVar.f15750k * i5, ((i6 * i5) * 2) / 2);
            fVar.f15750k += i6;
            fVar.f();
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // v1.d
    public final void flush() {
        if (b()) {
            C1581b c1581b = this.f15765e;
            this.f15767g = c1581b;
            C1581b c1581b2 = this.f15766f;
            this.f15768h = c1581b2;
            if (this.f15769i) {
                int i5 = c1581b.f15728a;
                this.f15770j = new f(this.f15763c, this.f15764d, i5, c1581b.f15729b, c1581b2.f15728a);
            } else {
                f fVar = this.f15770j;
                if (fVar != null) {
                    fVar.f15750k = 0;
                    fVar.f15752m = 0;
                    fVar.f15754o = 0;
                    fVar.f15755p = 0;
                    fVar.f15756q = 0;
                    fVar.f15757r = 0;
                    fVar.f15758s = 0;
                    fVar.f15759t = 0;
                    fVar.f15760u = 0;
                    fVar.f15761v = 0;
                }
            }
        }
        this.f15773m = d.f15732a;
        this.f15774n = 0L;
        this.f15775o = 0L;
        this.f15776p = false;
    }

    @Override // v1.d
    public final C1581b g(C1581b c1581b) {
        if (c1581b.f15730c != 2) {
            throw new c(c1581b);
        }
        int i5 = this.f15762b;
        if (i5 == -1) {
            i5 = c1581b.f15728a;
        }
        this.f15765e = c1581b;
        C1581b c1581b2 = new C1581b(i5, c1581b.f15729b, 2);
        this.f15766f = c1581b2;
        this.f15769i = true;
        return c1581b2;
    }
}
