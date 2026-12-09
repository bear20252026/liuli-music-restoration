package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0520o {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0520o f8577n;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0520o f8578o;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0520o f8579p;

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC0520o f8580q;

    /* renamed from: r, reason: collision with root package name */
    public static final EnumC0520o f8581r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ EnumC0520o[] f8582s;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, androidx.lifecycle.o] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, androidx.lifecycle.o] */
    static {
        ?? r02 = new Enum("DESTROYED", 0);
        f8577n = r02;
        ?? r12 = new Enum("INITIALIZED", 1);
        f8578o = r12;
        ?? r22 = new Enum("CREATED", 2);
        f8579p = r22;
        ?? r32 = new Enum("STARTED", 3);
        f8580q = r32;
        ?? r42 = new Enum("RESUMED", 4);
        f8581r = r42;
        f8582s = new EnumC0520o[]{r02, r12, r22, r32, r42};
    }

    public static EnumC0520o valueOf(String str) {
        return (EnumC0520o) Enum.valueOf(EnumC0520o.class, str);
    }

    public static EnumC0520o[] values() {
        return (EnumC0520o[]) f8582s.clone();
    }
}
