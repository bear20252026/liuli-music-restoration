package j0;

import g0.C0743u;
import i0.InterfaceC0811d;
import o3.z;

/* renamed from: j0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0838a extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C0838a f10220p = new C0838a(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0838a f10221q = new C0838a(1, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f10222o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0838a(int i5, int i6) {
        super(i5);
        this.f10222o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f10222o) {
            case 0:
                return z.f13166a;
            default:
                InterfaceC0811d.c0((InterfaceC0811d) obj, C0743u.f9686f, 0L, 0L, 0.0f, 126);
                return z.f13166a;
        }
    }
}
