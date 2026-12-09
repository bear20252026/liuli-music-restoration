package p;

/* renamed from: p.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1234C extends InterfaceC1260l {
    @Override // p.InterfaceC1260l
    default D0 a(B0 b02) {
        return new D2.a(this);
    }

    float b(long j5, float f5, float f6, float f7);

    float c(long j5, float f5, float f6, float f7);

    long d(float f5, float f6, float f7);

    default float e(float f5, float f6, float f7) {
        return c(d(f5, f6, f7), f5, f6, f7);
    }
}
