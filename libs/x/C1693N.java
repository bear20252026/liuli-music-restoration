package x;

import java.util.Map;

/* renamed from: x.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1693N extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16557o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ W.i f16558p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1693N(W.i iVar, int i5) {
        super(1);
        this.f16557o = i5;
        this.f16558p = iVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f16557o) {
            case 0:
                W.i iVar = this.f16558p;
                return Boolean.valueOf(iVar != null ? iVar.b(obj) : true);
            default:
                return new C1695P(this.f16558p, (Map) obj);
        }
    }
}
