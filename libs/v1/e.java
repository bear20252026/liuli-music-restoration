package v1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class e implements d {

    /* renamed from: b, reason: collision with root package name */
    public C1581b f15733b;

    /* renamed from: c, reason: collision with root package name */
    public C1581b f15734c;

    /* renamed from: d, reason: collision with root package name */
    public C1581b f15735d;

    /* renamed from: e, reason: collision with root package name */
    public C1581b f15736e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f15737f;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f15738g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15739h;

    public e() {
        ByteBuffer byteBuffer = d.f15732a;
        this.f15737f = byteBuffer;
        this.f15738g = byteBuffer;
        C1581b c1581b = C1581b.f15727e;
        this.f15735d = c1581b;
        this.f15736e = c1581b;
        this.f15733b = c1581b;
        this.f15734c = c1581b;
    }

    @Override // v1.d
    public final void a() {
        flush();
        this.f15737f = d.f15732a;
        C1581b c1581b = C1581b.f15727e;
        this.f15735d = c1581b;
        this.f15736e = c1581b;
        this.f15733b = c1581b;
        this.f15734c = c1581b;
        k();
    }

    @Override // v1.d
    public boolean b() {
        return this.f15736e != C1581b.f15727e;
    }

    @Override // v1.d
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.f15738g;
        this.f15738g = d.f15732a;
        return byteBuffer;
    }

    @Override // v1.d
    public final void d() {
        this.f15739h = true;
        j();
    }

    @Override // v1.d
    public boolean e() {
        return this.f15739h && this.f15738g == d.f15732a;
    }

    @Override // v1.d
    public final void flush() {
        this.f15738g = d.f15732a;
        this.f15739h = false;
        this.f15733b = this.f15735d;
        this.f15734c = this.f15736e;
        i();
    }

    @Override // v1.d
    public final C1581b g(C1581b c1581b) {
        this.f15735d = c1581b;
        this.f15736e = h(c1581b);
        return b() ? this.f15736e : C1581b.f15727e;
    }

    public abstract C1581b h(C1581b c1581b);

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    public final ByteBuffer l(int i5) {
        if (this.f15737f.capacity() < i5) {
            this.f15737f = ByteBuffer.allocateDirect(i5).order(ByteOrder.nativeOrder());
        } else {
            this.f15737f.clear();
        }
        ByteBuffer byteBuffer = this.f15737f;
        this.f15738g = byteBuffer;
        return byteBuffer;
    }
}
