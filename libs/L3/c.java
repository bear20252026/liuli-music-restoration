package L3;

import e3.f;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: o, reason: collision with root package name */
    public static final c f4997o;

    /* renamed from: p, reason: collision with root package name */
    public static final c f4998p;

    /* renamed from: q, reason: collision with root package name */
    public static final c f4999q;

    /* renamed from: r, reason: collision with root package name */
    public static final c f5000r;

    /* renamed from: s, reason: collision with root package name */
    public static final c f5001s;

    /* renamed from: t, reason: collision with root package name */
    public static final c f5002t;

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ c[] f5003u;

    /* renamed from: n, reason: collision with root package name */
    public final TimeUnit f5004n;

    static {
        c cVar = new c("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f4997o = cVar;
        c cVar2 = new c("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        c cVar3 = new c("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f4998p = cVar3;
        c cVar4 = new c("SECONDS", 3, TimeUnit.SECONDS);
        f4999q = cVar4;
        c cVar5 = new c("MINUTES", 4, TimeUnit.MINUTES);
        f5000r = cVar5;
        c cVar6 = new c("HOURS", 5, TimeUnit.HOURS);
        f5001s = cVar6;
        c cVar7 = new c("DAYS", 6, TimeUnit.DAYS);
        f5002t = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f5003u = cVarArr;
        f.s(cVarArr);
    }

    public c(String str, int i5, TimeUnit timeUnit) {
        this.f5004n = timeUnit;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f5003u.clone();
    }
}
