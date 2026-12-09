package r4;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final C f14122a = new C(new byte[0], 0, 0, false);

    /* renamed from: b, reason: collision with root package name */
    public static final int f14123b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f14124c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f14123b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i5 = 0; i5 < highestOneBit; i5++) {
            atomicReferenceArr[i5] = new AtomicReference();
        }
        f14124c = atomicReferenceArr;
    }

    public static final void a(C c5) {
        C3.l.f(c5, "segment");
        if (c5.f14120f != null || c5.f14121g != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (c5.f14118d) {
            return;
        }
        AtomicReference atomicReference = f14124c[(int) (Thread.currentThread().getId() & (f14123b - 1))];
        C c6 = f14122a;
        C c7 = (C) atomicReference.getAndSet(c6);
        if (c7 == c6) {
            return;
        }
        int i5 = c7 != null ? c7.f14117c : 0;
        if (i5 >= 65536) {
            atomicReference.set(c7);
            return;
        }
        c5.f14120f = c7;
        c5.f14116b = 0;
        c5.f14117c = i5 + 8192;
        atomicReference.set(c5);
    }

    public static final C b() {
        AtomicReference atomicReference = f14124c[(int) (Thread.currentThread().getId() & (f14123b - 1))];
        C c5 = f14122a;
        C c6 = (C) atomicReference.getAndSet(c5);
        if (c6 == c5) {
            return new C();
        }
        if (c6 == null) {
            atomicReference.set(null);
            return new C();
        }
        atomicReference.set(c6.f14120f);
        c6.f14120f = null;
        c6.f14117c = 0;
        return c6;
    }
}
