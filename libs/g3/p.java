package g3;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p implements Executor {

    /* renamed from: n, reason: collision with root package name */
    public static final p f9775n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ p[] f9776o;

    /* JADX WARN: Type inference failed for: r0v0, types: [g3.p, java.lang.Enum] */
    static {
        ?? r02 = new Enum("INSTANCE", 0);
        f9775n = r02;
        f9776o = new p[]{r02};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f9776o.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
