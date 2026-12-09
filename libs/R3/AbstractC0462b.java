package R3;

import Q3.F;
import java.util.Arrays;
import s3.InterfaceC1488d;

/* renamed from: R3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0462b {

    /* renamed from: n, reason: collision with root package name */
    public AbstractC0464d[] f6954n;

    /* renamed from: o, reason: collision with root package name */
    public int f6955o;

    /* renamed from: p, reason: collision with root package name */
    public int f6956p;

    /* renamed from: q, reason: collision with root package name */
    public D f6957q;

    public final AbstractC0464d c() {
        AbstractC0464d abstractC0464d;
        D d5;
        synchronized (this) {
            try {
                AbstractC0464d[] abstractC0464dArr = this.f6954n;
                if (abstractC0464dArr == null) {
                    abstractC0464dArr = h();
                    this.f6954n = abstractC0464dArr;
                } else if (this.f6955o >= abstractC0464dArr.length) {
                    Object[] copyOf = Arrays.copyOf(abstractC0464dArr, abstractC0464dArr.length * 2);
                    C3.l.e(copyOf, "copyOf(...)");
                    this.f6954n = (AbstractC0464d[]) copyOf;
                    abstractC0464dArr = (AbstractC0464d[]) copyOf;
                }
                int i5 = this.f6956p;
                do {
                    abstractC0464d = abstractC0464dArr[i5];
                    if (abstractC0464d == null) {
                        abstractC0464d = e();
                        abstractC0464dArr[i5] = abstractC0464d;
                    }
                    i5++;
                    if (i5 >= abstractC0464dArr.length) {
                        i5 = 0;
                    }
                } while (!abstractC0464d.a(this));
                this.f6956p = i5;
                this.f6955o++;
                d5 = this.f6957q;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d5 != null) {
            d5.x(1);
        }
        return abstractC0464d;
    }

    public abstract AbstractC0464d e();

    public abstract AbstractC0464d[] h();

    public final void i(AbstractC0464d abstractC0464d) {
        D d5;
        int i5;
        InterfaceC1488d[] b5;
        synchronized (this) {
            try {
                int i6 = this.f6955o - 1;
                this.f6955o = i6;
                d5 = this.f6957q;
                if (i6 == 0) {
                    this.f6956p = 0;
                }
                C3.l.d(abstractC0464d, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                b5 = abstractC0464d.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC1488d interfaceC1488d : b5) {
            if (interfaceC1488d != null) {
                interfaceC1488d.resumeWith(o3.z.f13166a);
            }
        }
        if (d5 != null) {
            d5.x(-1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [R3.D, Q3.F] */
    public final D j() {
        D d5;
        synchronized (this) {
            D d6 = this.f6957q;
            d5 = d6;
            if (d6 == null) {
                int i5 = this.f6955o;
                ?? f5 = new F(1, Integer.MAX_VALUE, P3.a.f6449o);
                f5.f(Integer.valueOf(i5));
                this.f6957q = f5;
                d5 = f5;
            }
        }
        return d5;
    }
}
