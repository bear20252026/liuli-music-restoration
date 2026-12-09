package androidx.lifecycle;

import v.AbstractC1557c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0519n {
    private static final /* synthetic */ EnumC0519n[] $VALUES;
    public static final C0517l Companion;
    public static final EnumC0519n ON_ANY;
    public static final EnumC0519n ON_CREATE;
    public static final EnumC0519n ON_DESTROY;
    public static final EnumC0519n ON_PAUSE;
    public static final EnumC0519n ON_RESUME;
    public static final EnumC0519n ON_START;
    public static final EnumC0519n ON_STOP;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, androidx.lifecycle.n] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, androidx.lifecycle.l] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, androidx.lifecycle.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, androidx.lifecycle.n] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, androidx.lifecycle.n] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, androidx.lifecycle.n] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, androidx.lifecycle.n] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, androidx.lifecycle.n] */
    static {
        ?? r02 = new Enum("ON_CREATE", 0);
        ON_CREATE = r02;
        ?? r12 = new Enum("ON_START", 1);
        ON_START = r12;
        ?? r22 = new Enum("ON_RESUME", 2);
        ON_RESUME = r22;
        ?? r32 = new Enum("ON_PAUSE", 3);
        ON_PAUSE = r32;
        ?? r42 = new Enum("ON_STOP", 4);
        ON_STOP = r42;
        ?? r5 = new Enum("ON_DESTROY", 5);
        ON_DESTROY = r5;
        ?? r6 = new Enum("ON_ANY", 6);
        ON_ANY = r6;
        $VALUES = new EnumC0519n[]{r02, r12, r22, r32, r42, r5, r6};
        Companion = new Object();
    }

    public static EnumC0519n valueOf(String str) {
        return (EnumC0519n) Enum.valueOf(EnumC0519n.class, str);
    }

    public static EnumC0519n[] values() {
        return (EnumC0519n[]) $VALUES.clone();
    }

    public final EnumC0520o a() {
        switch (AbstractC0518m.f8576a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0520o.f8579p;
            case 3:
            case 4:
                return EnumC0520o.f8580q;
            case AbstractC1557c.f15657f /* 5 */:
                return EnumC0520o.f8581r;
            case AbstractC1557c.f15655d /* 6 */:
                return EnumC0520o.f8577n;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
