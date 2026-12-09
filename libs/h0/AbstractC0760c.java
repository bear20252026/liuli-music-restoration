package h0;

import f1.AbstractC0703a;

/* renamed from: h0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0760c {

    /* renamed from: a, reason: collision with root package name */
    public final String f9797a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9798b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9799c;

    public AbstractC0760c(String str, long j5, int i5) {
        this.f9797a = str;
        this.f9798b = j5;
        this.f9799c = i5;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i5 < -1 || i5 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i5);

    public abstract float b(int i5);

    public boolean c() {
        return false;
    }

    public abstract long d(float f5, float f6, float f7);

    public abstract float e(float f5, float f6, float f7);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC0760c abstractC0760c = (AbstractC0760c) obj;
        if (this.f9799c == abstractC0760c.f9799c && C3.l.a(this.f9797a, abstractC0760c.f9797a)) {
            return AbstractC0759b.a(this.f9798b, abstractC0760c.f9798b);
        }
        return false;
    }

    public abstract long f(float f5, float f6, float f7, float f8, AbstractC0760c abstractC0760c);

    public int hashCode() {
        int hashCode = this.f9797a.hashCode() * 31;
        int i5 = AbstractC0759b.f9796e;
        return AbstractC0703a.b(hashCode, 31, this.f9798b) + this.f9799c;
    }

    public final String toString() {
        return this.f9797a + " (id=" + this.f9799c + ", model=" + ((Object) AbstractC0759b.b(this.f9798b)) + ')';
    }
}
