package e0;

import o3.z;

/* renamed from: e0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0665h extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C0665h f9209p = new C0665h(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0665h f9210q = new C0665h(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0665h f9211r = new C0665h(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C0665h f9212s = new C0665h(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C0665h f9213t = new C0665h(1, 4);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9214o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0665h(int i5, int i6) {
        super(i5);
        this.f9214o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f9214o) {
            case 0:
                ((InterfaceC0667j) obj).b(false);
                return z.f13166a;
            case 1:
                int i5 = ((C0659b) obj).f9198a;
                return o.f9230b;
            case 2:
                int i6 = ((C0659b) obj).f9198a;
                return o.f9230b;
            case 3:
                return Boolean.valueOf(AbstractC0661d.B((s) obj));
            default:
                return Boolean.valueOf(AbstractC0661d.B((s) obj));
        }
    }
}
