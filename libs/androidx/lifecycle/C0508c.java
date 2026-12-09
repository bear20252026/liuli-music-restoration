package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0508c {

    /* renamed from: a, reason: collision with root package name */
    public final int f8567a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f8568b;

    public C0508c(int i5, Method method) {
        this.f8567a = i5;
        this.f8568b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0508c)) {
            return false;
        }
        C0508c c0508c = (C0508c) obj;
        return this.f8567a == c0508c.f8567a && this.f8568b.getName().equals(c0508c.f8568b.getName());
    }

    public final int hashCode() {
        return this.f8568b.getName().hashCode() + (this.f8567a * 31);
    }
}
