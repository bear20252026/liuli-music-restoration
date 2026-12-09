package c3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c3.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0588Q implements Iterator {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0588Q f8820n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ EnumC0588Q[] f8821o;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, c3.Q] */
    static {
        ?? r02 = new Enum("INSTANCE", 0);
        f8820n = r02;
        f8821o = new EnumC0588Q[]{r02};
    }

    public static EnumC0588Q valueOf(String str) {
        return (EnumC0588Q) Enum.valueOf(EnumC0588Q.class, str);
    }

    public static EnumC0588Q[] values() {
        return (EnumC0588Q[]) f8821o.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}
