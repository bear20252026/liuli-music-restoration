package l;

import java.util.HashMap;

/* renamed from: l.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0937a extends C0942f {

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f10999r = new HashMap();

    @Override // l.C0942f
    public final C0939c a(Object obj) {
        return (C0939c) this.f10999r.get(obj);
    }

    @Override // l.C0942f
    public final Object c(Object obj) {
        Object c5 = super.c(obj);
        this.f10999r.remove(obj);
        return c5;
    }
}
