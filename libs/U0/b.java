package U0;

import m.AbstractC1008m;
import m.C0994H;
import n.AbstractC1140a;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f7244a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0994H f7245b = new C0994H(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f7246c;

    static {
        Object[] objArr = new Object[0];
        f7246c = objArr;
        synchronized (objArr) {
            f7245b.e((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f7245b.e((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f7245b.e((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f7245b.e((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f7245b.e((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f7245b.d(0) / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static a a(float f5) {
        float d5;
        a aVar;
        if (f5 < 1.03f) {
            return null;
        }
        int i5 = (int) (f5 * 100.0f);
        a aVar2 = (a) f7245b.c(i5);
        if (aVar2 != null) {
            return aVar2;
        }
        C0994H c0994h = f7245b;
        if (c0994h.f11545n) {
            AbstractC1008m.a(c0994h);
        }
        int a5 = AbstractC1140a.a(c0994h.f11546o, c0994h.f11548q, i5);
        if (a5 >= 0) {
            return (a) f7245b.g(a5);
        }
        int i6 = -(a5 + 1);
        int i7 = i6 - 1;
        if (i6 >= f7245b.f()) {
            c cVar = new c(new float[]{1.0f}, new float[]{f5});
            b(f5, cVar);
            return cVar;
        }
        float[] fArr = f7244a;
        if (i7 < 0) {
            aVar = new c(fArr, fArr);
            d5 = 1.0f;
        } else {
            d5 = f7245b.d(i7) / 100.0f;
            aVar = (a) f7245b.g(i7);
        }
        float d6 = f7245b.d(i6) / 100.0f;
        float max = (Math.max(0.0f, Math.min(1.0f, d5 == d6 ? 0.0f : (f5 - d5) / (d6 - d5))) * 1.0f) + 0.0f;
        a aVar3 = (a) f7245b.g(i6);
        float[] fArr2 = new float[9];
        for (int i8 = 0; i8 < 9; i8++) {
            float f6 = fArr[i8];
            float b5 = aVar.b(f6);
            fArr2[i8] = ((aVar3.b(f6) - b5) * max) + b5;
        }
        c cVar2 = new c(fArr, fArr2);
        b(f5, cVar2);
        return cVar2;
    }

    public static void b(float f5, c cVar) {
        synchronized (f7246c) {
            C0994H clone = f7245b.clone();
            clone.e((int) (f5 * 100.0f), cVar);
            f7245b = clone;
        }
    }
}
