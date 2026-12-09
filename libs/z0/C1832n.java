package z0;

import e0.AbstractC0661d;
import e0.C0659b;

/* renamed from: z0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1832n extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17584o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0659b f17585p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1832n(C0659b c0659b, int i5) {
        super(1);
        this.f17584o = i5;
        this.f17585p = c0659b;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f17584o) {
            case 0:
                Boolean C4 = AbstractC0661d.C((e0.s) obj, this.f17585p.f9198a);
                return Boolean.valueOf(C4 != null ? C4.booleanValue() : true);
            default:
                Boolean C5 = AbstractC0661d.C((e0.s) obj, this.f17585p.f9198a);
                return Boolean.valueOf(C5 != null ? C5.booleanValue() : true);
        }
    }
}
