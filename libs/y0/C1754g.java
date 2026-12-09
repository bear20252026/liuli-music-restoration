package y0;

import e0.InterfaceC0667j;

/* renamed from: y0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1754g implements InterfaceC0667j {

    /* renamed from: a, reason: collision with root package name */
    public static final C1754g f17155a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f17156b;

    @Override // e0.InterfaceC0667j
    public final boolean a() {
        Boolean bool = f17156b;
        if (bool != null) {
            return bool.booleanValue();
        }
        e3.d.Z("canFocus is read before it is written");
        throw null;
    }

    @Override // e0.InterfaceC0667j
    public final void b(boolean z4) {
        f17156b = Boolean.valueOf(z4);
    }
}
