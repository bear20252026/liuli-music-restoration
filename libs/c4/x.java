package c4;

import v3.C1592b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: p, reason: collision with root package name */
    public static final x f8991p;

    /* renamed from: q, reason: collision with root package name */
    public static final x f8992q;

    /* renamed from: r, reason: collision with root package name */
    public static final x f8993r;

    /* renamed from: s, reason: collision with root package name */
    public static final x f8994s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ x[] f8995t;

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ C1592b f8996u;

    /* renamed from: n, reason: collision with root package name */
    public final char f8997n;

    /* renamed from: o, reason: collision with root package name */
    public final char f8998o;

    static {
        x xVar = new x("OBJ", 0, '{', '}');
        f8991p = xVar;
        x xVar2 = new x("LIST", 1, '[', ']');
        f8992q = xVar2;
        x xVar3 = new x("MAP", 2, '{', '}');
        f8993r = xVar3;
        x xVar4 = new x("POLY_OBJ", 3, '[', ']');
        f8994s = xVar4;
        x[] xVarArr = {xVar, xVar2, xVar3, xVar4};
        f8995t = xVarArr;
        f8996u = e3.f.s(xVarArr);
    }

    public x(String str, int i5, char c5, char c6) {
        this.f8997n = c5;
        this.f8998o = c6;
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f8995t.clone();
    }
}
